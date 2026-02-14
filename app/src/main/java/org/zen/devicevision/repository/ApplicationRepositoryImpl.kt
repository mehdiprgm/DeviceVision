package org.zen.devicevision.repository

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import org.zen.devicevision.models.Application
import org.zen.devicevision.reciever.PackageChangeReceiver
import org.zen.devicevision.tools.calculateRiskLevel

class ApplicationRepositoryImpl(private val context: Context) : ApplicationRepository {
    private val packageManager = context.packageManager

    override suspend fun getAllApps(): List<Application> {
        return withContext(Dispatchers.IO) {
            try {
                val packages = packageManager.getInstalledPackages(
                    PackageManager.GET_PERMISSIONS or PackageManager.GET_META_DATA
                )

                packages.mapNotNull { packageInfo ->
                    try {
                        val appInfo = packageManager.getApplicationInfo(
                            packageInfo.packageName, 0
                        )

                        val name = packageManager.getApplicationLabel(appInfo).toString()

                        val isSystemApp = (appInfo.flags and ApplicationInfo.FLAG_SYSTEM) != 0
                        val requestedPermissions =
                            packageInfo.requestedPermissions?.toList() ?: emptyList()

                        val riskLevel = calculateRiskLevel(requestedPermissions)

                        Application(
                            name = name,
                            packageName = packageInfo.packageName,
                            versionName = packageInfo.versionName ?: "Unknown",
                            versionCode = packageInfo.longVersionCode,
                            installDate = packageInfo.firstInstallTime,
                            lastUpdateDate = packageInfo.lastUpdateTime,
                            isSystemApp = isSystemApp,
                            requestedPermissions = requestedPermissions,
                            securityRiskLevel = riskLevel
                        )
                    } catch (e: Exception) {
                        null
                    }
                }
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    override suspend fun getUserApps(): List<Application> {
        return getAllApps().filter { !it.isSystemApp }
    }

    override suspend fun getSystemApps(): List<Application> {
        return getAllApps().filter { it.isSystemApp }
    }

    override suspend fun get(packageName: String): Application? {
        return getAllApps().find { it.packageName == packageName }
    }

    override fun observeApplicationChanges(): Flow<Unit> = callbackFlow {
        val receiver = PackageChangeReceiver()
        receiver.onPackageChanged = { trySend(Unit) }

        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_PACKAGE_ADDED)
            addAction(Intent.ACTION_PACKAGE_REMOVED)
            addAction(Intent.ACTION_PACKAGE_REPLACED)
            addDataScheme("package")
        }

        context.registerReceiver(receiver, filter)

        awaitClose {
            context.unregisterReceiver(receiver)
        }
    }.flowOn(Dispatchers.IO)

    override fun getIcon(packageName: String): Drawable? {
        return packageManager.getApplicationIcon(packageName)
    }

    override fun isInstalled(packageName: String): Boolean {
        return try {
            packageManager.getPackageInfo(packageName, 0)
            true
        } catch (e: PackageManager.NameNotFoundException) {
            false
        }
    }

    override fun uninstall(context: Context, packageName: String) {
        val intent = Intent(Intent.ACTION_DELETE, Uri.parse("package:$packageName"))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

        context.startActivity(intent)
    }
}