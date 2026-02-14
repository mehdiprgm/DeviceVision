package org.zen.devicevision.screens.start

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.zen.devicevision.R
import org.zen.devicevision.components.AppTextStyle
import org.zen.devicevision.components.TextComponent

@Composable
fun SplashScreen(
    innerPadding: PaddingValues,
    onNavigateToHome: () -> Unit
) {/* Track animation state */
    var animationStarted by remember { mutableStateOf(false) }
    val animationDurtaion = 800

    // Animate progress from 0 to 1
    val progress by animateFloatAsState(
        targetValue = if (animationStarted) 1f else 0f, animationSpec = tween(
            durationMillis = animationDurtaion, easing = CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f)
        ), label = "progress"
    )

    LaunchedEffect(Unit) {
        animationStarted = true
        delay(timeMillis = animationDurtaion.toLong())

        onNavigateToHome()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(all = 15.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_app),
                contentDescription = null,
                modifier = Modifier.size(size = 100.dp)
            )

            TextComponent(
                text = stringResource(id = R.string.app_name),
                fontWeight = FontWeight.Bold,
                appTextStyle = AppTextStyle.Huge
            )

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 50.dp, end = 50.dp, top = 20.dp)
                    .height(10.dp),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )
        }
    }
}

@Preview
@Composable
fun PreviewScreen() {
    SplashScreen(innerPadding = PaddingValues(15.dp)) {}
}