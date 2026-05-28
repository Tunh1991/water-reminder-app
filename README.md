# Water Reminder App 💧

Android app nhắc nhở uống nước hàng ngày với đồng bộ cloud qua Google Account.

## Kiến trúc

```
app/
├── data/
│   ├── local/          # Room Database (entities, DAOs)
│   ├── remote/         # Retrofit API service + DTOs
│   └── repository/     # Repository implementations
├── domain/
│   ├── model/          # Domain models
│   ├── repository/     # Repository interfaces
│   └── usecase/        # Use cases
├── presentation/
│   ├── splash/         # SplashFragment
│   ├── onboarding/     # OnboardingFragment + Google Sign-In
│   ├── home/           # HomeFragment + HomeViewModel
│   ├── addwater/       # AddWaterFragment + AddWaterViewModel
│   ├── history/        # HistoryFragment + HistoryViewModel + Adapter
│   └── settings/       # SettingsFragment + SettingsViewModel
├── di/                 # Hilt modules
└── worker/             # WorkManager (reminder) + BootReceiver
```

## Tech Stack

| Thành phần | Thư viện |
|---|---|
| Architecture | Clean Architecture + MVVM |
| DI | Hilt |
| Local DB | Room |
| Networking | Retrofit + OkHttp |
| Async | Coroutines + Flow |
| Auth | Google Sign-In + Backend JWT |
| Notification | WorkManager |
| Analytics | Firebase Analytics |
| Crash reporting | Firebase Crashlytics |
| Image loading | Coil |
| Preferences | DataStore |

## Setup

### 1. Firebase
- Tạo project trên [Firebase Console](https://console.firebase.google.com)
- Thêm Android app với package name `com.waterreminder.app`
- Tải `google-services.json` vào thư mục `app/`
- Bật Authentication → Google

### 2. Google Sign-In
- Vào Firebase Console → Authentication → Sign-in method → Google
- Copy **Web Client ID** vào `app/src/main/res/values/strings.xml`:
```xml
<string name="default_web_client_id">YOUR_WEB_CLIENT_ID_HERE</string>
```

### 3. Backend API
- Sửa base URL trong `di/AppModule.kt`:
```kotlin
.baseUrl("https://your-backend-api.com/api/v1/")
```

## Màn hình

| Screen | Mô tả |
|---|---|
| S01 Splash | Kiểm tra session → Home hoặc Login |
| S02 Onboarding/Login | Google Sign-In |
| S03 Home | Progress nước hôm nay + quick add buttons |
| S04 Add Water | Nhập ml tùy chỉnh với preset chips |
| S05 History | Lịch sử 7 ngày gần nhất |
| S06 Settings | Mục tiêu, reminder, logout |

## API Endpoints

| Method | Endpoint | Mô tả |
|---|---|---|
| POST | `/auth/google` | Đăng nhập Google |
| GET | `/users/me` | Lấy profile |
| PUT | `/users/settings` | Cập nhật cài đặt |
| POST | `/water-logs` | Tạo log nước |
| GET | `/water-logs?date=` | Lấy logs theo ngày |
| GET | `/water-history` | Lấy lịch sử |
| POST | `/water-logs/batch-sync` | Sync offline logs |

## Build

```bash
# Debug
./gradlew assembleDebug

# Release
./gradlew assembleRelease
```

## Checklist trước khi build

- [ ] Thêm `google-services.json` vào `app/`
- [ ] Cập nhật `default_web_client_id` trong `strings.xml`
- [ ] Cập nhật `baseUrl` backend trong `AppModule.kt`
- [ ] Tạo keystore và cấu hình signing config cho release

