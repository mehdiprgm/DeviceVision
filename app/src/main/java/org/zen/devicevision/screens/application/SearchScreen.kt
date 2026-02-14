package org.zen.devicevision.screens.application

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.zen.devicevision.R
import org.zen.devicevision.components.AppTextStyle
import org.zen.devicevision.components.ApplicationDetailsDialog
import org.zen.devicevision.components.ImageButtonComponent
import org.zen.devicevision.components.LottieAnimationComponent
import org.zen.devicevision.components.TextComponent
import org.zen.devicevision.components.TextFieldComponent
import org.zen.devicevision.models.Application
import org.zen.devicevision.screens.ListApplications
import org.zen.devicevision.viewmodels.ApplicationViewModel

@Composable
fun SearchScreen(
    viewModel: ApplicationViewModel = viewModel(),
    innerPadding: PaddingValues,
    onItemClick: (application: Application) -> Unit
) {
    var apps by rememberSaveable {
        mutableStateOf(viewModel.getAllApps())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues = innerPadding)
            .verticalScroll(rememberScrollState())
            .padding(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        var text by rememberSaveable {
            mutableStateOf("")
        }

        var isShowingApplicationDetailsDialog by remember { mutableStateOf(false) }
        var selectedApplicaction by remember {
            mutableStateOf(
                Application.createInstance()
            )
        }
        TextComponent(
            modifier = Modifier.padding(start = 15.dp),
            text = "Seach",
            appTextStyle = AppTextStyle.Huge,
            fontWeight = FontWeight.Bold
        )

        TextFieldComponent(
            shape = RoundedCornerShape(size = 15.dp),
            text = text,
            hint = "Application name...",
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 15.dp),
            onTextChange = {
                text = it
                apps = viewModel.searchApps(text)
            })

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp, bottom = 10.dp)
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            if (apps.isEmpty()) {
                Content()
            } else {
                ListApplications(viewModel = viewModel, apps = apps, onItemClick = { application ->
                    isShowingApplicationDetailsDialog = true
                    selectedApplicaction = application
                })
            }

            ApplicationDetailsDialog(
                show = isShowingApplicationDetailsDialog,
                application = selectedApplicaction,
                showDetailsClick = onItemClick,
                onDismiss = { isShowingApplicationDetailsDialog = false })
        }
    }
}

@Composable
private fun Content() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LottieAnimationComponent(modifier = Modifier.size(size = 100.dp), resId = R.raw.empty_box)
        TextComponent(
            text = "Nothing to show",
            appTextStyle = AppTextStyle.Small,
            fontWeight = FontWeight.Bold
        )
    }
}