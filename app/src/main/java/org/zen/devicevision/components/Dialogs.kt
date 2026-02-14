package org.zen.devicevision.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.zen.devicevision.R
import org.zen.devicevision.models.Application
import org.zen.devicevision.models.RiskLevel
import org.zen.devicevision.models.ScanResult
import org.zen.devicevision.tools.openUrl

@Composable
fun AboutUsDialog(show: Boolean, onDismiss: () -> Unit) {
    val context = LocalContext.current

    if (show) {
        AlertDialog(onDismissRequest = onDismiss, title = {
            TextComponent(
                text = "About us", fontWeight = FontWeight.Bold, appTextStyle = AppTextStyle.Large
            )
        }, text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                TextComponent(
                    text = """
                                    DeviceVision gives you complete visibility into your installed applications.
                                    
                                    Scan your device to analyze app details, apply advanced filters, export data and efficiently manage your app ecosystem.
                """.trimIndent()
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = {
                        openUrl(
                            context, "http://instagram.com/_u/mehdi.la.79"
                        )
                    }) {
                        Image(
                            painter = painterResource(R.drawable.ic_instagram),
                            contentDescription = "Instagram",
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    IconButton(onClick = {
                        openUrl(
                            context, "https://t.me/zenDEv2"
                        )
                    }) {
                        Image(
                            painter = painterResource(R.drawable.ic_telegram),
                            contentDescription = "Telegram",
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    IconButton(onClick = {
                        openUrl(
                            context, "mailto:mfcrisis2016@gmail.com"
                        )
                    }) {
                        Image(
                            painter = painterResource(R.drawable.ic_google),
                            contentDescription = "Google",
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    IconButton(onClick = {
                        openUrl(
                            context, "https://github.com/mehdiprgm"
                        )
                    }) {
                        Image(
                            painter = painterResource(R.drawable.ic_github),
                            contentDescription = "Github",
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            }
        }, confirmButton = {
            TextButtonComponent(onClick = onDismiss, text = "OK")
        })
    }
}

@Composable
fun ScanResultDialog(
    show: Boolean, onDismiss: () -> Unit, scanResult: ScanResult
) {
    if (show) {
        AlertDialog(onDismissRequest = onDismiss, title = {
            TextComponent(
                text = "Scan result",
                fontWeight = FontWeight.Bold,
                appTextStyle = AppTextStyle.Large
            )
        }, text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                TextComponent(
                    text = """
                    Total                ${scanResult.allInstalledApps}
                    
                    System           ${scanResult.systemInstalledApps}
                    User                ${scanResult.userInstalledApps}
                """.trimIndent()
                )
            }
        }, confirmButton = {
            TextButtonComponent(onClick = onDismiss, text = "OK")
        })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplicationDetailsDialog(
    show: Boolean,
    onDismiss: () -> Unit,
    showDetailsClick: (application: Application) -> Unit,
    application: Application
) {
    if (show) {
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = rememberModalBottomSheetState(),
            shape = RoundedCornerShape(size = 15.dp),
            modifier = Modifier.padding(all = 20.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(15.dp)
            ) {
                TextComponent(
                    text = "Application information",
                    appTextStyle = AppTextStyle.Large,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(height = 30.dp)
                )

                TextComponent(text = "Name", fontWeight = FontWeight.Bold)
                TextComponent(
                    text = application.name,
                    modifier = Modifier.padding(top = 5.dp),
                    appTextStyle = AppTextStyle.Small
                )

                TextComponent(
                    text = "Package",
                    modifier = Modifier.padding(top = 15.dp),
                    fontWeight = FontWeight.Bold
                )

                TextComponent(
                    text = application.packageName,
                    modifier = Modifier.padding(top = 5.dp),
                    appTextStyle = AppTextStyle.Small
                )

                TextComponent(
                    text = "Risk level",
                    modifier = Modifier.padding(top = 15.dp),
                    fontWeight = FontWeight.Bold
                )

                TextComponent(
                    text = application.securityRiskLevel.toString(),
                    modifier = Modifier.padding(top = 5.dp),
                    appTextStyle = AppTextStyle.Small
                )

                TextButtonComponent(
                    text = "Show details", onClick = {
                        onDismiss()
                        showDetailsClick(application)
                    }, modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp)
                )
            }
        }
    }
}

@Composable
fun UninstallApplicationDialog(
    show: Boolean, onConfirm: () -> Unit, onDismiss: () -> Unit
) {
    val defaultColors = ButtonDefaults.buttonColors(
        containerColor = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onBackground,
    )

    if (show) {
        AlertDialog(onDismissRequest = onDismiss, title = {
            TextComponent(text = "Uninstall application")
        }, text = {
            TextComponent(text = "Are you sure you want to unistall this application?")
        }, confirmButton = {
            TextButtonComponent(
                text = "Yes", onClick = onConfirm, buttonColors = defaultColors
            )
        }, dismissButton = {
            TextButtonComponent(
                text = "No", onClick = onDismiss, buttonColors = defaultColors
            )
        })
    }
}