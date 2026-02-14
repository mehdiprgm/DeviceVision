package org.zen.devicevision.repository

import android.content.Context
import android.graphics.drawable.Drawable
import kotlinx.coroutines.flow.Flow
import org.zen.devicevision.models.Application

interface ApplicationRepository {

    suspend fun getAllApps(): List<Application>
    suspend fun getUserApps(): List<Application>
    suspend fun getSystemApps(): List<Application>

    suspend fun get(packageName: String): Application?
    fun getIcon(packageName: String) : Drawable?

    fun isInstalled(packageName: String) : Boolean
    fun uninstall(context: Context, packageName: String)

    fun observeApplicationChanges(): Flow<Unit>
}