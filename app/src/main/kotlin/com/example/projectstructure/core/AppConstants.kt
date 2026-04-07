package com.example.projectstructure.core

import com.example.projectstructure.BuildConfig

object AppConstants {
    internal const val HOME_ROUTES: String = "home_route"
    internal const val MY_FAVOURITES_ROUTES: String = "my_favourites"
    internal const val IMAGE_ID: String = "image_iD"
    internal const val FAV_ID: String = "favourite_id"
    internal const val URL: String = "image_url"
    internal const val DATABASE_NAME: String = "demo.db"

    // Use val instead of const val for sensitive data. 0
    // R8 will obfuscate the call to BuildConfig more effectively this way.
    internal val BASE_URL: String = BuildConfig.baseUrl
    internal val SHARED_PREFERENCES: String = BuildConfig.prefName
    internal val PREF_PASSWORD: String = BuildConfig.prefPassword
}
