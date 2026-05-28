package com.waterreminder.app.domain.usecase

import com.waterreminder.app.domain.model.DailySummary
import com.waterreminder.app.domain.model.WaterLog
import com.waterreminder.app.domain.repository.WaterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddWaterLogUseCase @Inject constructor(
    private val waterRepository: WaterRepository
) {
    suspend operator fun invoke(amountMl: Int, source: String = "quick_add"): Result<WaterLog> {
        if (amountMl <= 0) return Result.failure(IllegalArgumentException("Amount must be > 0"))
        return waterRepository.addWaterLog(amountMl, source)
    }
}

class GetTodayTotalMlUseCase @Inject constructor(
    private val waterRepository: WaterRepository
) {
    operator fun invoke(): Flow<Int> = waterRepository.getTodayTotalMl()
}

class GetTodayLogsUseCase @Inject constructor(
    private val waterRepository: WaterRepository
) {
    operator fun invoke(): Flow<List<WaterLog>> = waterRepository.getTodayLogs()
}

class GetHistoryUseCase @Inject constructor(
    private val waterRepository: WaterRepository
) {
    operator fun invoke(): Flow<List<DailySummary>> = waterRepository.getHistoryFlow()
}

class SyncPendingLogsUseCase @Inject constructor(
    private val waterRepository: WaterRepository
) {
    suspend operator fun invoke(): Result<Unit> = waterRepository.syncPendingLogs()
}

