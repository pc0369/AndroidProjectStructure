📱 Android MVVM Clean Architecture Boilerplate

A ready-to-use Android project template following MVVM + Clean Architecture, with pre-configured Dependency Injection, Networking, and scalable package structure.

This project is designed to help you kickstart Android development with best practices and production-ready setup.

🚀 Features

✅ MVVM Architecture

✅ Clean Architecture (Domain, Data, Presentation layers)

✅ Dependency Injection using Hilt

✅ REST API integration using Retrofit

✅ Kotlin Coroutines + Flow

✅ Modular and scalable structure

✅ Error handling & resource wrapper

✅ Base classes for ViewModel, Activity, Fragment

✅ Ready-to-use network layer

🏗️ Project Structure
```
com.app

├── data
│   ├── remote         // API services, DTOs
│   ├── local          // Room DB (optional)
│   ├── repository     // Repository implementations

│
├── domain
│   ├── model          // Business models
│   ├── repository     // Repository interfaces
│   ├── usecase        // Use cases

│
├── presentation
│   ├── ui             // Activities, Fragments
│   ├── viewmodel      // ViewModels
│   ├── state          // UI states

│
├── di                 // Hilt DI modules
├── network            // Network config
├── utils              // Helpers, extensions
```

🧱 Architecture Overview

This project follows Clean Architecture principles:

Presentation Layer → UI + ViewModel
Domain Layer → Business logic (UseCases)
Data Layer → API, DB, Repositories

Flow:

UI → ViewModel → UseCase → Repository → Data Source (API/DB)

🔌 Dependency Injection

Using Hilt for managing dependencies.

Example Modules
NetworkModule → Provides Retrofit, OkHttp

RepositoryModule → Binds repositories

AppModule → Common dependencies
```
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    fun provideBaseUrl() = "https://api.example.com/"

    @Provides
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(provideBaseUrl())
            .build()
    }
}
```

🌐 Networking

Configured using:

Retrofit

OkHttp

Interceptors (Logging, Headers)

API Service Example
```
interface ApiService {
    @GET("users")
    suspend fun getUsers(): Response<List<UserDto>>
}
```

📦 Dependencies Used
```
// Hilt
implementation "com.google.dagger:hilt-android:2.x"
kapt "com.google.dagger:hilt-compiler:2.x"

// Retrofit
implementation "com.squareup.retrofit2:retrofit:2.x"
implementation "com.squareup.retrofit2:converter-gson:2.x"

// Coroutines
implementation "org.jetbrains.kotlinx:kotlinx-coroutines-core:1.x"
implementation "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.x"

// Lifecycle
implementation "androidx.lifecycle:lifecycle-viewmodel-ktx:2.x"
implementation "androidx.lifecycle:lifecycle-livedata-ktx:2.x"
```

🔄 Data Flow Example
```
ViewModel
   ↓
UseCase
   ↓
Repository
   ↓
RemoteDataSource (API) 
```

🧪 Best Practices

Use UseCases for business logic
Keep ViewModels UI-focused
Avoid direct API calls from UI
Use sealed classes for UI state
Follow single responsibility principle

▶️ Getting Started

Clone the repo
git clone https://github.com/yourusername/your-repo.git
Open in Android Studio
Sync Gradle
Run the app 🚀

📌 Customization

Replace base URL in NetworkModule
Add your API endpoints
Extend modules as needed
Add Room DB if required

🤝 Contributing

Feel free to fork and improve this template!

📄 License

This project is open-source and free to use.

```
Convert this into a multi-module architecture (recommended for big apps)
```
