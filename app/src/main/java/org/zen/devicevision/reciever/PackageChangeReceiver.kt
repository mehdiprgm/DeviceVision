package org.zen.devicevision.reciever

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class PackageChangeReceiver : BroadcastReceiver() {
    var onPackageChanged: (() -> Unit)? = null

    override fun onReceive(context: Context?, intent: Intent?) {
        onPackageChanged?.invoke()
    }
}