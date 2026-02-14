package org.zen.devicevision.models

data class ScanResult(
    var userInstalledApps: Int,
    var systemInstalledApps: Int,
    var allInstalledApps: Int
)
