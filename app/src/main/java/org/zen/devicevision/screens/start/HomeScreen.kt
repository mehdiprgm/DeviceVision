package org.zen.devicevision.screens.start

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.zen.devicevision.R
import org.zen.devicevision.components.AboutUsDialog
import org.zen.devicevision.components.AppTextStyle
import org.zen.devicevision.components.ApplicationDetailsDialog
import org.zen.devicevision.components.ImageButtonComponent
import org.zen.devicevision.components.ScanResultDialog
import org.zen.devicevision.components.TextComponent
import org.zen.devicevision.models.Application
import org.zen.devicevision.models.ScanResult
import org.zen.devicevision.screens.ListApplications
import org.zen.devicevision.viewmodels.ApplicationViewModel

@Composable
fun HomeScreen(
    viewModel: ApplicationViewModel,
    innerPadding: PaddingValues,
    showDetailsClick: (application: Application) -> Unit,
    onNavigateToSearch: () -> Unit
) {
    val isLoading by viewModel.isLoading.collectAsState()

    /* load applications and generate scan result */
    val systemApps = viewModel.getSystemApps()
    val userApps = viewModel.getUserApps()
    val allApps = viewModel.getAllApps()

    val scanResult = ScanResult(
        userInstalledApps = userApps.size,
        systemInstalledApps = systemApps.size,
        allInstalledApps = allApps.size
    )

    var isShowingApplicationDetailsDialog by remember { mutableStateOf(false) }
    var selectedApplicaction by remember {
        mutableStateOf(
            Application.createInstance()
        )
    }

    var showTopBarButtons by remember { mutableStateOf(false) }

    /* Every time app changes chcek top bar status */
    LaunchedEffect(allApps) {
        showTopBarButtons = allApps.isNotEmpty()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues = innerPadding)
            .padding(15.dp)
    ) {
        TopBar(
            viewModel = viewModel,
            scanResult = scanResult,
            onNavigateToSearch = onNavigateToSearch,
            showTopBarButtons = showTopBarButtons
        )

        if (allApps.isEmpty()) {
            Content(
                onScanClick = { viewModel.refresh() }, isLoading = isLoading
            )
        } else {
            ListApplications(viewModel = viewModel, apps = allApps, onItemClick = { application ->
                isShowingApplicationDetailsDialog = true
                selectedApplicaction = application
            })
        }

        ApplicationDetailsDialog(
            show = isShowingApplicationDetailsDialog,
            application = selectedApplicaction,
            showDetailsClick = showDetailsClick,
            onDismiss = { isShowingApplicationDetailsDialog = false })
    }
}

@Composable
private fun TopBar(
    viewModel: ApplicationViewModel,
    scanResult: ScanResult,
    onNavigateToSearch: () -> Unit,
    showTopBarButtons: Boolean
) {
    var isShowingAboutUsDialog by remember {
        mutableStateOf(false)
    }

    var isShowingScanResultDialog by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_app),
                contentDescription = null,
                modifier = Modifier.size(50.dp)
            )

            TextComponent(
                modifier = Modifier.padding(start = 10.dp),
                text = stringResource(id = R.string.app_name),
                fontWeight = FontWeight.Bold,
                appTextStyle = AppTextStyle.Large
            )
        }

        Row {
            if (showTopBarButtons) {
                ImageButtonComponent(
                    modifier = Modifier.padding(end = 20.dp),
                    onClick = {
                        onNavigateToSearch()
                    },
                    painter = painterResource(id = R.drawable.ic_search),
                    contentDescription = "Search",
                    backgroundColor = MaterialTheme.colorScheme.background
                )

                ImageButtonComponent(
                    modifier = Modifier.padding(end = 20.dp),
                    onClick = {
                        isShowingScanResultDialog = true
                    },
                    painter = painterResource(id = R.drawable.ic_circle_check),
                    contentDescription = "Scan result",
                    backgroundColor = MaterialTheme.colorScheme.background
                )
            }

            ImageButtonComponent(
                onClick = {
                    isShowingAboutUsDialog = true
                },
                painter = painterResource(id = R.drawable.ic_info),
                contentDescription = "About us",
                backgroundColor = MaterialTheme.colorScheme.background
            )
        }
    }


    AboutUsDialog(
        show = isShowingAboutUsDialog, onDismiss = { isShowingAboutUsDialog = false })

    ScanResultDialog(
        show = isShowingScanResultDialog,
        onDismiss = { isShowingScanResultDialog = false },
        scanResult = scanResult
    )
}

@Composable
private fun Content(
    onScanClick: () -> Unit, isLoading: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 10.dp, bottom = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ImageButtonComponent(
                modifier = Modifier
                    .size(100.dp)
                    .clip(shape = CircleShape),
                iconPadding = 10.dp,
                painter = painterResource(id = R.drawable.ic_power),
                contentDescription = "Scan device",
                contentScale = ContentScale.Fit,
                onClick = onScanClick,
                backgroundColor = MaterialTheme.colorScheme.primary.copy(0.35F)
            )

            TextComponent(
                modifier = Modifier.padding(top = 15.dp),
                text = if (isLoading) "Loading applications..." else "Scan Device",
                fontWeight = FontWeight.Bold,
                appTextStyle = AppTextStyle.Large
            )
        }
    }
}
