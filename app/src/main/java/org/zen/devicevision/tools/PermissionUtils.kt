package org.zen.devicevision.tools

import android.Manifest.permission.ACCESS_COARSE_LOCATION
import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.CALL_PHONE
import android.Manifest.permission.CAMERA
import android.Manifest.permission.READ_CONTACTS
import android.Manifest.permission.READ_EXTERNAL_STORAGE
import android.Manifest.permission.READ_PHONE_STATE
import android.Manifest.permission.READ_SMS
import android.Manifest.permission.RECORD_AUDIO
import android.Manifest.permission.SEND_SMS
import android.Manifest.permission.WRITE_CONTACTS
import android.Manifest.permission.WRITE_EXTERNAL_STORAGE
import org.zen.devicevision.models.RiskLevel

val dangerousPermissions = listOf(
    READ_SMS,
    SEND_SMS,
    RECORD_AUDIO,
    ACCESS_FINE_LOCATION,
    ACCESS_COARSE_LOCATION,
    READ_CONTACTS,
    WRITE_CONTACTS,
    CAMERA,
    READ_EXTERNAL_STORAGE,
    WRITE_EXTERNAL_STORAGE,
    READ_PHONE_STATE,
    CALL_PHONE
)

fun calculateRiskLevel(permissions: List<String>): RiskLevel {
    val dangerousCount = permissions.count { it in dangerousPermissions }

    return when (dangerousCount) {
        1 -> RiskLevel.Low
        in 2..3 -> RiskLevel.Medium
        in 3..5 -> RiskLevel.High
        else -> RiskLevel.Critical
    }
}