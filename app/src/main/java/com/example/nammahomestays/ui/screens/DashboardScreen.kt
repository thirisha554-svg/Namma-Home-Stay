package com.example.nammahomestays.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.nammahomestays.ui.theme.ForestGreen
import com.example.nammahomestays.ui.theme.GoldenAmber
import com.example.nammahomestays.ui.theme.SoftRed
import com.example.nammahomestays.ui.theme.Terracotta
import com.example.nammahomestays.ui.theme.TerracottaDark
import com.example.nammahomestays.ui.viewmodel.DashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Namma-HomeStay",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            )
                        )

                        Text(
                            text = "Welcome, ${uiState.hostName}",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),

                actions = {
                    BadgedBox(
                        badge = {
                            if (uiState.unreadInquiries > 0) {
                                Badge(
                                    containerColor = SoftRed,
                                    contentColor = Color.White
                                ) {
                                    Text("${uiState.unreadInquiries}")
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = Terracotta,
                            modifier = Modifier.padding(end = 16.dp)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),

            contentPadding = PaddingValues(
                horizontal = 16.dp,
                vertical = 8.dp
            ),

            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                VerificationProgressCard(
                    progress = uiState.verificationProgress
                )
            }

            item {
                Text(
                    text = "Manage Your Home-Stay",

                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold
                    ),

                    modifier = Modifier.padding(
                        top = 8.dp,
                        bottom = 4.dp
                    )
                )
            }

            item {
                ActionCardGrid(navController)
            }

            item {
                QuickStatsCard(
                    menuItems = uiState.todayMenuItems,
                    inquiries = uiState.unreadInquiries,
                    spots = uiState.localSpotsCount
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun VerificationProgressCard(progress: Float) {

    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        label = "progress"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,

                horizontalArrangement = Arrangement.SpaceBetween,

                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Home Verification",

                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )

                Text(
                    text = "${(progress * 100).toInt()}%",

                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = TerracottaDark
                    )
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = { animatedProgress },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(5.dp)),

                color = ForestGreen,

                trackColor = MaterialTheme.colorScheme.outlineVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text =
                    if (progress >= 1f)
                        "Your home is fully verified!"
                    else
                        "Complete remaining checks to get verified",

                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme
                        .onPrimaryContainer
                        .copy(alpha = 0.7f)
                )
            )
        }
    }
}

@Composable
private fun ActionCardGrid(navController: NavController) {

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            ActionCard(
                title = "My Home Profile",
                subtitle = "Photos & Verification",

                icon = Icons.Default.AccountCircle,

                iconBg = Terracotta.copy(alpha = 0.12f),
                iconTint = Terracotta,

                modifier = Modifier.weight(1f),

                onClick = {
                    navController.navigate("home_profile")
                }
            )

            ActionCard(
                title = "Daily Menu",
                subtitle = "Update in 1 minute",

                icon = Icons.AutoMirrored.Filled.MenuBook,

                iconBg = ForestGreen.copy(alpha = 0.12f),
                iconTint = ForestGreen,

                modifier = Modifier.weight(1f),

                onClick = {
                    navController.navigate("daily_menu")
                }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            ActionCard(
                title = "Inquiry Box",
                subtitle = "Traveler messages",

                icon = Icons.Default.Message,

                iconBg = GoldenAmber.copy(alpha = 0.12f),
                iconTint = GoldenAmber,

                modifier = Modifier.weight(1f),

                onClick = {
                    navController.navigate("inquiry")
                }
            )

            ActionCard(
                title = "Local Guide",
                subtitle = "Secret spots nearby",

                icon = Icons.Default.Explore,

                iconBg = SoftRed.copy(alpha = 0.12f),
                iconTint = SoftRed,

                modifier = Modifier.weight(1f),

                onClick = {
                    navController.navigate("local_guide")
                }
            )
        }
    }
}

@Composable
private fun ActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier.clickable {
            onClick()
        },

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),

            horizontalAlignment = Alignment.Start
        ) {

            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(iconBg),

                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,

                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = title,

                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.SemiBold
                )
            )

            Text(
                text = subtitle,

                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
private fun QuickStatsCard(
    menuItems: Int,
    inquiries: Int,
    spots: Int
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),

            horizontalArrangement = Arrangement.SpaceEvenly,

            verticalAlignment = Alignment.CenterVertically
        ) {

            StatItem(
                count = menuItems.toString(),
                label = "Menu Items",
                icon = Icons.Default.LocationOn,
                iconTint = ForestGreen
            )

            StatItem(
                count = inquiries.toString(),
                label = "New Inquiries",
                icon = Icons.Default.Message,
                iconTint = Terracotta
            )

            StatItem(
                count = spots.toString(),
                label = "Local Spots",
                icon = Icons.Default.Explore,
                iconTint = GoldenAmber
            )
        }
    }
}

@Composable
private fun StatItem(
    count: String,
    label: String,
    icon: ImageVector,
    iconTint: Color
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,

            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = count,

            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            )
        )

        Text(
            text = label,

            style = MaterialTheme.typography.bodySmall.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
    }
}
