package com.waterreminder.app.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.waterreminder.app.data.local.dao.UserDao
import com.waterreminder.app.data.local.entity.UserEntity
import com.waterreminder.app.data.remote.api.WaterApiService
import com.waterreminder.app.data.remote.dto.GoogleAuthRequest
import com.waterreminder.app.domain.model.User
import com.waterreminder.app.domain.repository.AuthRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_prefs")

@Singleton
class AuthRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val apiService: WaterApiService,
    private val userDao: UserDao
) : AuthRepository {

    private val ACCESS_TOKEN = stringPreferencesKey("access_token")
    private val USER_ID = stringPreferencesKey("user_id")

    override suspend fun signInWithGoogle(idToken: String): Result<User> {
        return try {
            val response = apiService.signInWithGoogle(GoogleAuthRequest(idToken))
            // Save token
            context.dataStore.edit { prefs ->
                prefs[ACCESS_TOKEN] = response.accessToken
                prefs[USER_ID] = response.user.userId
            }
            // Save user locally
            val userEntity = UserEntity(
                userId = response.user.userId,
                displayName = response.user.displayName,
                email = response.user.email,
                avatarUrl = response.user.avatarUrl,
                createdAt = response.user.createdAt,
                updatedAt = response.user.updatedAt
            )
            userDao.insert(userEntity)
            Result.success(userEntity.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signOut() {
        context.dataStore.edit { it.clear() }
        userDao.deleteAll()
    }

    override fun getCurrentUser(): User? = null  // Resolved via UserRepository flow

    override fun isLoggedIn(): Boolean = runCatching {
        kotlinx.coroutines.runBlocking {
            context.dataStore.data.map { it[ACCESS_TOKEN] }.first()?.isNotEmpty() == true
        }
    }.getOrDefault(false)

    suspend fun getAccessToken(): String? =
        context.dataStore.data.map { it[ACCESS_TOKEN] }.first()

    suspend fun getUserId(): String =
        context.dataStore.data.map { it[USER_ID] }.first() ?: "local"
}

fun UserEntity.toDomain() = User(
    userId = userId, displayName = displayName,
    email = email, avatarUrl = avatarUrl,
    createdAt = createdAt, updatedAt = updatedAt
)

