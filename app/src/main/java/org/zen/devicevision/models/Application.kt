package org.zen.devicevision.models

import com.google.gson.Gson

data class Application(
    var name: String,
    var packageName: String,
    var versionName: String,
    var versionCode: Long,
    var installDate: Long,
    var lastUpdateDate: Long,
    var isSystemApp: Boolean,
    var requestedPermissions: List<String>,
    var securityRiskLevel: RiskLevel
) {
    fun toJson(): String = Gson().toJson(this)

    companion object {
        fun fromJson(json: String): Application? = try {
            Gson().fromJson(json, Application::class.java)
        } catch (e: Exception) {
            null
        }

        fun createInstance(): Application {
            return Application(
                name = "",
                packageName = "",
                versionName = "",
                versionCode = 0L,
                installDate = 0L,
                lastUpdateDate = 0L,
                isSystemApp = false,
                requestedPermissions = emptyList(),
                securityRiskLevel = RiskLevel.Low
            )
        }
    }
}