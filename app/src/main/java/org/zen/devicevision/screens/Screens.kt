package org.zen.devicevision.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.zen.devicevision.R
import org.zen.devicevision.components.AppTextStyle
import org.zen.devicevision.components.TextComponent
import org.zen.devicevision.models.Application
import org.zen.devicevision.models.RiskLevel
import org.zen.devicevision.tools.drawableToBitmapConverter
import org.zen.devicevision.viewmodels.ApplicationViewModel

@Composable
fun ListApplications(viewModel: ApplicationViewModel, apps: List<Application>, onItemClick: (application: Application) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(apps.size) { index ->
            val app = apps[index]
            val drawable = viewModel.getIcon(app.packageName)

            val bitmapPainter = remember(drawable) {
                drawableToBitmapConverter(drawable = drawable!!)
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { onItemClick(app) }, shape = RoundedCornerShape(15.dp)
            ) {
                Row(
                    modifier = Modifier.padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    bitmapPainter?.let {
                        Image(
                            painter =  it,
                            contentDescription = null,
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    Column(
                        modifier = Modifier
                            .weight(1F)
                            .padding(start = 15.dp, end = 15.dp)
                    ) {
                        TextComponent(
                            text = app.name, fontWeight = FontWeight.Bold
                        )

                        TextComponent(
                            modifier = Modifier.padding(top = 5.dp),
                            text = app.packageName,
                            appTextStyle = AppTextStyle.Small,
                            textColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(
                                color = when (app.securityRiskLevel) {
                                    RiskLevel.Low -> colorResource(R.color.green)
                                    RiskLevel.Medium -> Color.Yellow
                                    RiskLevel.High -> colorResource(R.color.orange)
                                    RiskLevel.Critical -> Color.Red
                                }
                            )
                    )
                }
            }
        }
    }
}