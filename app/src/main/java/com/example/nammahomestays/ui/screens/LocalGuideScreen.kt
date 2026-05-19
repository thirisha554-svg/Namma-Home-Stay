package com.example.nammahomestays.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BeachAccess
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.nammahomestays.data.LocalSpot
import com.example.nammahomestays.data.SpotType
import com.example.nammahomestays.ui.theme.ForestGreen
import com.example.nammahomestays.ui.theme.GoldenAmber
import com.example.nammahomestays.ui.theme.Terracotta
import com.example.nammahomestays.ui.viewmodel.LocalGuideViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun LocalGuideScreen(
    navController: NavController,
    viewModel: LocalGuideViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var showFilters by remember { mutableStateOf(false) }
    var selectedFilter by remember { mutableStateOf<SpotType?>(null) }

    val filteredSpots = if (selectedFilter != null) {
        uiState.spots.filter { it.type == selectedFilter }
    } else {
        uiState.spots
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Local Guide",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showFilters = !showFilters }
                    ) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = "Filter"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.showAddDialog() },
                containerColor = Terracotta,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Spot"
                )
            }
        }

    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),

            contentPadding = PaddingValues(
                horizontal = 16.dp,
                vertical = 12.dp
            ),

            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {

            if (showFilters) {

                item {

                    FilterChipsRow(
                        selectedFilter = selectedFilter,
                        onFilterSelected = {
                            selectedFilter =
                                if (selectedFilter == it) null else it
                        }
                    )
                }
            }

            item {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "${filteredSpots.size} spot${if (filteredSpots.size != 1) "s" else ""} nearby",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    if (selectedFilter != null) {

                        TextButton(
                            onClick = { selectedFilter = null }
                        ) {
                            Text("Clear filter")
                        }
                    }
                }
            }

            items(
                items = filteredSpots,
                key = { it.id }
            ) { spot ->

                SpotCard(
                    spot = spot,
                    onDelete = {
                        viewModel.deleteSpot(spot.id)
                    }
                )
            }

            if (filteredSpots.isEmpty()) {

                item {
                    EmptySpotsState()
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (uiState.showAddDialog) {

        AddSpotDialog(
            name = uiState.newSpotName,
            description = uiState.newSpotDescription,
            distance = uiState.newSpotDistance,
            selectedType = uiState.selectedSpotType,

            onNameChange = viewModel::updateNewSpotName,
            onDescriptionChange = viewModel::updateNewSpotDescription,
            onDistanceChange = viewModel::updateNewSpotDistance,
            onTypeChange = viewModel::updateSelectedSpotType,

            onDismiss = {
                viewModel.dismissAddDialog()
            },

            onAdd = {
                viewModel.addSpot()
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FilterChipsRow(
    selectedFilter: SpotType?,
    onFilterSelected: (SpotType) -> Unit
) {

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        SpotType.entries.forEach { type ->

            val isSelected = selectedFilter == type
            val color = spotTypeColor(type)

            SuggestionChip(
                onClick = {
                    onFilterSelected(type)
                },

                label = {
                    Text(
                        text = type.name.lowercase()
                            .replaceFirstChar { it.uppercase() }
                    )
                },

                colors = SuggestionChipDefaults.suggestionChipColors(
                    containerColor = if (isSelected) {
                        color.copy(alpha = 0.15f)
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    },

                    labelColor = if (isSelected) {
                        color
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                ),

                icon = {
                    Icon(
                        imageVector = spotTypeIcon(type),
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = if (isSelected) {
                            color
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            )
        }
    }
}

@Composable
private fun SpotCard(
    spot: LocalSpot,
    onDelete: () -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    val typeColor = spotTypeColor(spot.type)
    val typeIcon = spotTypeIcon(spot.type)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                expanded = !expanded
            }
            .animateContentSize(),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )

    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(typeColor.copy(alpha = 0.12f)),

                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = typeIcon,
                        contentDescription = null,
                        tint = typeColor,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = spot.name,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.SemiBold
                            )
                        )

                        if (spot.isSecret) {

                            Spacer(modifier = Modifier.width(6.dp))

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        GoldenAmber.copy(alpha = 0.15f)
                                    )
                                    .padding(
                                        horizontal = 6.dp,
                                        vertical = 1.dp
                                    )
                            ) {

                                Text(
                                    text = "Secret",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = GoldenAmber
                                    )
                                )
                            }
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(14.dp)
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = "${spot.distance} from your home",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }

                IconButton(
                    onClick = onDelete
                ) {

                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                    )
                }
            }

            AnimatedVisibility(
                visible = expanded
            ) {

                Column {

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = spot.description,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,

                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(typeColor.copy(alpha = 0.1f))
                            .padding(
                                horizontal = 10.dp,
                                vertical = 4.dp
                            )
                    ) {

                        Icon(
                            imageVector = typeIcon,
                            contentDescription = null,
                            tint = typeColor,
                            modifier = Modifier.size(14.dp)
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = spot.type.name.lowercase()
                                .replaceFirstChar { it.uppercase() },

                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = typeColor
                            )
                        )
                    }
                }
            }

            if (!expanded) {

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Tap to see details",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                )
            }
        }
    }
}

private fun spotTypeColor(type: SpotType): Color =
    when (type) {

        SpotType.WATERFALL -> Terracotta
        SpotType.VIEWPOINT -> GoldenAmber
        SpotType.TEMPLE -> Terracotta
        SpotType.BEACH -> GoldenAmber
        SpotType.TREK -> ForestGreen
        SpotType.FARM -> ForestGreen
        SpotType.OTHER -> Terracotta
    }

private fun spotTypeIcon(type: SpotType): ImageVector =
    when (type) {

        SpotType.WATERFALL -> Icons.Default.WaterDrop
        SpotType.VIEWPOINT -> Icons.Default.Explore
        SpotType.TEMPLE -> Icons.Default.TempleHindu
        SpotType.BEACH -> Icons.Default.BeachAccess
        SpotType.TREK -> Icons.Default.Place
        SpotType.FARM -> Icons.Default.Forest
        SpotType.OTHER -> Icons.Default.LocationOn
    }

@Composable
private fun EmptySpotsState() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 64.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(
                    GoldenAmber.copy(alpha = 0.1f)
                ),

            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Default.Explore,
                contentDescription = null,
                tint = GoldenAmber.copy(alpha = 0.5f),
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "No spots added yet",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold
            )
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Share secret spots with your guests",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AddSpotDialog(
    name: String,
    description: String,
    distance: String,
    selectedType: SpotType,

    onNameChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onDistanceChange: (String) -> Unit,
    onTypeChange: (SpotType) -> Unit,

    onDismiss: () -> Unit,
    onAdd: () -> Unit
) {

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {

            Text(
                text = "Add Secret Spot",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        },

        text = {

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedTextField(
                    value = name,
                    onValueChange = onNameChange,

                    label = {
                        Text("Spot Name *")
                    },

                    placeholder = {
                        Text("e.g., Hidden Waterfall")
                    },

                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = onDescriptionChange,

                    label = {
                        Text("Description")
                    },

                    placeholder = {
                        Text("Tell guests what makes it special")
                    },

                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    minLines = 2
                )

                OutlinedTextField(
                    value = distance,
                    onValueChange = onDistanceChange,

                    label = {
                        Text("Distance from home *")
                    },

                    placeholder = {
                        Text("e.g., 3 km")
                    },

                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Text(
                    text = "Spot Type",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.SemiBold
                    )
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    SpotType.entries.forEach { type ->

                        val isSelected = selectedType == type
                        val color = spotTypeColor(type)

                        SuggestionChip(
                            onClick = {
                                onTypeChange(type)
                            },

                            label = {
                                Text(
                                    text = type.name.lowercase()
                                        .replaceFirstChar { it.uppercase() }
                                )
                            },

                            colors = SuggestionChipDefaults.suggestionChipColors(
                                containerColor = if (isSelected) {
                                    color.copy(alpha = 0.15f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant
                                },

                                labelColor = if (isSelected) {
                                    color
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        )
                    }
                }
            }
        },

        confirmButton = {

            Button(
                onClick = onAdd,

                enabled = name.isNotBlank() &&
                        distance.isNotBlank(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Terracotta
                ),

                shape = RoundedCornerShape(12.dp)
            ) {

                Text("Add Spot")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {

                Text("Cancel")
            }
        },

        shape = RoundedCornerShape(20.dp)
    )
}
