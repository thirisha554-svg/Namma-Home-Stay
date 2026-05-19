package com.example.nammahomestays.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Bathroom
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiNature
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.nammahomestays.data.VerificationCheck
import com.example.nammahomestays.ui.theme.ForestGreen
import com.example.nammahomestays.ui.theme.GoldenAmber
import com.example.nammahomestays.ui.theme.SoftRed
import com.example.nammahomestays.ui.theme.Terracotta
import com.example.nammahomestays.ui.viewmodel.HomeProfileViewModel
import com.example.nammahomestays.ui.viewmodel.PhotoCategory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeProfileScreen(
    navController: NavController,
    viewModel: HomeProfileViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val profile = uiState.profile

    val completedCount =
        profile.verificationChecks.count { it.isCompleted }

    val totalCount =
        profile.verificationChecks.size

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = "My Home Profile",
                        fontWeight = FontWeight.Bold
                    )
                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },

                actions = {

                    IconButton(
                        onClick = {
                            viewModel.toggleEditing()
                        }
                    ) {

                        Icon(
                            imageVector =
                                if (uiState.isEditing)
                                    Icons.Default.Save
                                else
                                    Icons.Default.Edit,

                            contentDescription = "Edit"
                        )
                    }
                }
            )
        }

    ) { paddingValues ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),

            contentPadding = PaddingValues(16.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        if (uiState.isEditing) {

                            OutlinedTextField(
                                value = profile.homeName,
                                onValueChange = {
                                    viewModel.updateHomeName(it)
                                },
                                label = {
                                    Text("Home Name")
                                },
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedTextField(
                                value = profile.hostName,
                                onValueChange = {
                                    viewModel.updateHostName(it)
                                },
                                label = {
                                    Text("Host Name")
                                },
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedTextField(
                                value = profile.description,
                                onValueChange = {
                                    viewModel.updateDescription(it)
                                },
                                label = {
                                    Text("Description")
                                },
                                modifier = Modifier.fillMaxWidth()
                            )

                        } else {

                            Text(
                                text = profile.homeName,
                                style = MaterialTheme.typography.headlineSmall,
                                color = Terracotta,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "Host: ${profile.hostName}"
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = profile.description
                            )
                        }
                    }
                }
            }

            item {

                PhotoSection(
                    title = "Room Photos",
                    icon = Icons.Default.Home,
                    photos = profile.roomPhotos,
                    onAddClick = {
                        viewModel.showAddPhoto(PhotoCategory.ROOM)
                    }
                )
            }

            item {

                PhotoSection(
                    title = "Bathroom Photos",
                    icon = Icons.Default.Bathroom,
                    photos = profile.toiletPhotos,
                    onAddClick = {
                        viewModel.showAddPhoto(PhotoCategory.TOILET)
                    }
                )
            }

            item {

                PhotoSection(
                    title = "Farm Photos",
                    icon = Icons.Default.EmojiNature,
                    photos = profile.farmPhotos,
                    onAddClick = {
                        viewModel.showAddPhoto(PhotoCategory.FARM)
                    }
                )
            }

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "Verification Checklist",
                                fontWeight = FontWeight.Bold
                            )

                            VerificationBadge(
                                completedCount = completedCount,
                                totalCount = totalCount
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        profile.verificationChecks.forEach { check ->

                            VerificationCheckRow(
                                check = check,
                                onToggle = {
                                    viewModel.toggleVerificationCheck(check.id)
                                }
                            )

                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun PhotoSection(
    title: String,
    icon: ImageVector,
    photos: List<String>,
    onAddClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Terracotta
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold
                    )
                }

                IconButton(
                    onClick = onAddClick
                ) {

                    Icon(
                        imageVector = Icons.Default.AddAPhoto,
                        contentDescription = "Add Photo"
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (photos.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .clickable {
                            onAddClick()
                        },

                    contentAlignment = Alignment.Center
                ) {

                    Text("No Photos Added")
                }

            } else {

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    items(photos) {

                        Box(
                            modifier = Modifier
                                .size(120.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.LightGray),

                            contentAlignment = Alignment.Center
                        ) {

                            Text("Photo")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VerificationCheckRow(
    check: VerificationCheck,
    onToggle: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onToggle()
            }
            .padding(vertical = 4.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector =
                if (check.isCompleted)
                    Icons.Default.CheckCircle
                else
                    Icons.Default.RadioButtonUnchecked,

            contentDescription = null,

            tint =
                if (check.isCompleted)
                    ForestGreen
                else
                    MaterialTheme.colorScheme.outline
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = check.label
        )
    }
}

@Composable
fun VerificationBadge(
    completedCount: Int,
    totalCount: Int
) {

    val color =
        if (completedCount == totalCount)
            ForestGreen
        else
            GoldenAmber

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(color.copy(alpha = 0.2f))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {

        Text(
            text = "$completedCount/$totalCount",
            color = color,
            fontWeight = FontWeight.Bold
        )
    }
}
