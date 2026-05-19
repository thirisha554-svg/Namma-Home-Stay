package com.example.nammahomestays.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BreakfastDining
import androidx.compose.material.icons.filled.DinnerDining
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.nammahomestays.data.MenuCategory
import com.example.nammahomestays.data.MenuItem
import com.example.nammahomestays.ui.theme.ForestGreen
import com.example.nammahomestays.ui.theme.GoldenAmber
import com.example.nammahomestays.ui.theme.SoftRed
import com.example.nammahomestays.ui.theme.Terracotta
import com.example.nammahomestays.ui.theme.TerracottaDark
import com.example.nammahomestays.ui.viewmodel.DailyMenuViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyMenuScreen(
    navController: NavController,
    viewModel: DailyMenuViewModel = viewModel()
) {

    val uiState = viewModel.uiState.collectAsState().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Today's Menu",
                        fontWeight = FontWeight.Bold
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
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.showAddDialog() },
                containerColor = Terracotta,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add"
                )
            }
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background),

            contentPadding = PaddingValues(16.dp),

            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(uiState.menuItems) { item ->

                MenuItemCard(
                    item = item,
                    onToggleAvailability = {
                        viewModel.toggleAvailability(item.id)
                    },
                    onDelete = {
                        viewModel.deleteItem(item.id)
                    }
                )
            }

            item {

                if (uiState.menuItems.isEmpty()) {

                    Text(
                        text = "No menu items added",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }

    if (uiState.showAddDialog) {

        AddMenuItemDialog(
            name = uiState.newItemName,
            description = uiState.newItemDescription,
            price = uiState.newItemPrice,
            selectedCategory = uiState.selectedCategory,

            onNameChange = {
                viewModel.updateNewItemName(it)
            },

            onDescriptionChange = {
                viewModel.updateNewItemDescription(it)
            },

            onPriceChange = {
                viewModel.updateNewItemPrice(it)
            },

            onCategoryChange = {
                viewModel.updateSelectedCategory(it)
            },

            onDismiss = {
                viewModel.dismissAddDialog()
            },

            onAdd = {
                viewModel.addItem()
            }
        )
    }
}

@Composable
fun MenuItemCard(
    item: MenuItem,
    onToggleAvailability: () -> Unit,
    onDelete: () -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { },

        shape = RoundedCornerShape(16.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray),

                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = getCategoryIcon(item.category),
                    contentDescription = null
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = item.name,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = item.description
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Rs. ${item.price}",
                    color = ForestGreen,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                horizontalAlignment = Alignment.End
            ) {

                Box {

                    IconButton(
                        onClick = {
                            expanded = true
                        }
                    ) {

                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More"
                        )
                    }

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = {
                            expanded = false
                        }
                    ) {

                        DropdownMenuItem(
                            text = {
                                Text("Delete")
                            },

                            onClick = {
                                onDelete()
                                expanded = false
                            }
                        )
                    }
                }

                Switch(
                    checked = item.isAvailable,
                    onCheckedChange = {
                        onToggleAvailability()
                    }
                )
            }
        }
    }
}

@Composable
fun AddMenuItemDialog(
    name: String,
    description: String,
    price: String,
    selectedCategory: MenuCategory,

    onNameChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onPriceChange: (String) -> Unit,
    onCategoryChange: (MenuCategory) -> Unit,

    onDismiss: () -> Unit,
    onAdd: () -> Unit
) {

    AlertDialog(

        onDismissRequest = onDismiss,

        title = {
            Text("Add Menu Item")
        },

        text = {

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                OutlinedTextField(
                    value = name,
                    onValueChange = onNameChange,
                    label = {
                        Text("Dish Name")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = onDescriptionChange,
                    label = {
                        Text("Description")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = price,
                    onValueChange = onPriceChange,
                    label = {
                        Text("Price")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Select Category",
                    fontWeight = FontWeight.Bold
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    MenuCategory.entries.forEach { category ->

                        FilterChip(
                            selected = selectedCategory == category,

                            onClick = {
                                onCategoryChange(category)
                            },

                            label = {
                                Text(category.name)
                            }
                        )
                    }
                }
            }
        },

        confirmButton = {

            Button(
                onClick = onAdd
            ) {
                Text("Add")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}

fun getCategoryIcon(category: MenuCategory): ImageVector {

    return when (category) {

        MenuCategory.BREAKFAST -> Icons.Default.BreakfastDining

        MenuCategory.LUNCH -> Icons.Default.LunchDining

        MenuCategory.DINNER -> Icons.Default.DinnerDining

        MenuCategory.SNACK -> Icons.Default.Restaurant

        MenuCategory.BEVERAGE -> Icons.Default.LocalBar
    }
}
