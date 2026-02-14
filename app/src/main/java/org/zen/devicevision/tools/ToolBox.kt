package org.zen.devicevision.tools

import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.core.graphics.drawable.toBitmap
import androidx.core.net.toUri
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun openUrl(context: Context, url: String) {
    val intent = Intent(
        Intent.ACTION_VIEW, url.toUri()
    )

    context.startActivity(intent)
}

fun drawableToBitmapConverter(drawable: Drawable): BitmapPainter? {
    return drawable.let {
        try {
            BitmapPainter(it.toBitmap().asImageBitmap())
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}

fun Long.toDate() : String {
    val date = Date(this)
    val format = SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.getDefault())

    return format.format(date)
}