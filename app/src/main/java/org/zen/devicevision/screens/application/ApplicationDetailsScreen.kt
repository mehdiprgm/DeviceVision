package org.zen.devicevision.screens.application

import android.Manifest.permission.ACCESS_COARSE_LOCATION
import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.CALL_PHONE
import android.Manifest.permission.CAMERA
import android.Manifest.permission.GET_PACKAGE_SIZE
import android.Manifest.permission.QUERY_ALL_PACKAGES
import android.Manifest.permission.READ_CONTACTS
import android.Manifest.permission.READ_EXTERNAL_STORAGE
import android.Manifest.permission.READ_PHONE_STATE
import android.Manifest.permission.READ_SMS
import android.Manifest.permission.RECORD_AUDIO
import android.Manifest.permission.SEND_SMS
import android.Manifest.permission.WRITE_CONTACTS
import android.Manifest.permission.WRITE_EXTERNAL_STORAGE
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.zen.devicevision.R
import org.zen.devicevision.components.AppTextStyle
import org.zen.devicevision.components.ImageButtonComponent
import org.zen.devicevision.components.TextComponent
import org.zen.devicevision.components.UninstallApplicationDialog
import org.zen.devicevision.models.Application
import org.zen.devicevision.tools.drawableToBitmapConverter
import org.zen.devicevision.tools.toDate
import org.zen.devicevision.viewmodels.ApplicationViewModel

@Composable
fun ApplicationDetailsScreen(
    viewModel: ApplicationViewModel,
    innerPadding: PaddingValues,
    application: Application?,
    onBackPressed: () -> Unit,
) {
    val drawable = viewModel.getIcon(application?.packageName ?: "")
    val context = LocalContext.current

    val bitmapPainter = remember(drawable) {
        drawableToBitmapConverter(drawable = drawable!!)
    }

    var isShowingUninstallDialog by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues = innerPadding)
            .verticalScroll(rememberScrollState())
            .padding(15.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            ImageButtonComponent(
                onClick = onBackPressed,
                painter = painterResource(id = R.drawable.ic_clear),
                contentDescription = "Back",
                backgroundColor = MaterialTheme.colorScheme.background
            )

            if (!application!!.isSystemApp) {
                ImageButtonComponent(
                    onClick = {
                        isShowingUninstallDialog = true
                    },
                    painter = painterResource(id = R.drawable.ic_trash),
                    contentDescription = "Uninstall",
                    backgroundColor = MaterialTheme.colorScheme.background
                )
            }
        }

        TextComponent(
            text = "Application details",
            modifier = Modifier.padding(top = 40.dp),
            appTextStyle = AppTextStyle.Huge,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier.padding(top = 40.dp), verticalAlignment = Alignment.CenterVertically
        ) {
            bitmapPainter?.let {
                Image(
                    modifier = Modifier.size(size = 60.dp),
                    painter = it,
                    contentDescription = "Application icon",
                )
            }

            Column(modifier = Modifier.padding(start = 15.dp)) {
                TextComponent(
                    text = "${application!!.name} ${
                        if (application.isSystemApp) "- System" else ""
                    }", fontWeight = FontWeight.Bold
                )
                TextComponent(
                    text = "Version: ${application.versionName}",
                    appTextStyle = AppTextStyle.Small,
                    modifier = Modifier.padding(top = 5.dp)
                )
            }
        }

        TextComponent(
            text = "Package name",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 40.dp)
        )

        TextComponent(
            text = application!!.packageName,
            modifier = Modifier.padding(top = 5.dp),
            appTextStyle = AppTextStyle.Small
        )

        TextComponent(
            text = "Birth date",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 15.dp)
        )

        TextComponent(
            text = application.installDate.toDate(),
            modifier = Modifier.padding(top = 5.dp),
            appTextStyle = AppTextStyle.Small
        )

        TextComponent(
            text = "Last update",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 15.dp)
        )

        TextComponent(
            text = application.lastUpdateDate.toDate(),
            modifier = Modifier.padding(top = 5.dp),
            appTextStyle = AppTextStyle.Small
        )

        TextComponent(
            text = "Risk level",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 15.dp)
        )

        TextComponent(
            text = application.securityRiskLevel.toString(),
            modifier = Modifier.padding(top = 5.dp),
            appTextStyle = AppTextStyle.Small
        )

        TextComponent(
            text = "Permissions",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 15.dp)
        )

        if (application.requestedPermissions.isNotEmpty()) {
            ListPermissions(permissions = application.requestedPermissions)
        } else {
            TextComponent(
                text = "No permission found",
                modifier = Modifier.padding(top = 5.dp),
                appTextStyle = AppTextStyle.Small
            )
        }

        UninstallApplicationDialog(show = isShowingUninstallDialog, onConfirm = {
            viewModel.unistallApp(context = context, packageName = application.packageName)
            isShowingUninstallDialog = false
        }, onDismiss = {
            isShowingUninstallDialog = false
        })
    }
}

@Composable
private fun ListPermissions(permissions: List<String>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .height(500.dp)
            .padding(top = 10.dp)
    ) {
        items(permissions.size) { index ->
            var permission = "Unkown permission"
            var permissionIcon = painterResource(id = R.drawable.ic_lock)

            when (permissions[index]) {
                QUERY_ALL_PACKAGES -> {
                    permissionIcon = painterResource(id = R.drawable.ic_package_search)
                    permission = "Applications"
                }

                GET_PACKAGE_SIZE -> {
                    permissionIcon = painterResource(id = R.drawable.ic_hard_drive)
                    permission = "Storage size"
                }

                READ_SMS, SEND_SMS -> {
                    permissionIcon = painterResource(id = R.drawable.ic_sms)
                    permission = "SMS"
                }

                RECORD_AUDIO -> {
                    permissionIcon = painterResource(id = R.drawable.ic_audio)
                    permission = "Record audio"
                }

                ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION -> {
                    permissionIcon = painterResource(id = R.drawable.ic_location)
                    permission = "Location"
                }

                READ_CONTACTS, WRITE_CONTACTS -> {
                    permissionIcon = painterResource(id = R.drawable.ic_call)
                    permission = "Contacts"
                }

                CAMERA -> {
                    permissionIcon = painterResource(id = R.drawable.ic_webcam)
                    permission = "Camera"
                }

                READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE -> {
                    permissionIcon = painterResource(id = R.drawable.ic_storage)
                    permission = "External storage"
                }

                READ_PHONE_STATE -> {
                    permissionIcon = painterResource(id = R.drawable.ic_phone_state)
                    permission = "Phone state"
                }

                CALL_PHONE -> {
                    permissionIcon = painterResource(id = R.drawable.ic_call)
                    permission = "Call"
                }

                else -> {
                    permissionIcon = painterResource(id = R.drawable.ic_lock)
                    permission = "Unkown permission"
                }
            }

            Row(
                modifier = Modifier
                    .padding(bottom = 10.dp, top = 10.dp)
                    .fillMaxWidth()
                    .clickable(onClick = {}), verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = permissionIcon,
                    contentDescription = null,
                    modifier = Modifier.size(size = 25.dp)
                )

                TextComponent(text = permission, modifier = Modifier.padding(start = 15.dp))
            }
        }
    }
}