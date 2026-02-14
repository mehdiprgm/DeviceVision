package org.zen.devicevision.screens

import org.zen.devicevision.models.Application
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object Routes {
    const val SPLASH_SCREEN = "splash_screen"
    const val HOME_SCREEN = "home_screen"
    const val SEARCH_SCREEN = "search_screen"

    const val DETAILS_SCREEN = "details_screen/{applicationJson}"

    // Helper function to create detail route with data
    fun createDetailsRoute(application: Application): String {
        val applicationJson = application.toJson()
        val encodedJson = URLEncoder.encode(applicationJson, StandardCharsets.UTF_8.toString())

        return "details_screen/$encodedJson"
    }
}