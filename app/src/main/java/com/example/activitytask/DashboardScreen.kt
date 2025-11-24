package com.example.activitytask

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(
    username: String,
    items: List<Item>,
    onAddClick: () -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.DarkGray)
                .padding(horizontal = 20.dp, vertical = 20.dp)
                .padding(top = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "$username's Dashboard",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge
            )
        }

        Text(
            "List Items",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp)
        )

        if (items.isEmpty()) {
            Text("There's nothing here.", modifier = Modifier.padding(16.dp))
        } else {

            Column(Modifier.padding(horizontal = 16.dp)) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Text("Name", modifier = Modifier.weight(1f))
                    Text("Quantity", modifier = Modifier.weight(0.5f))
                }

                HorizontalDivider()

                LazyColumn {
                    items(items) { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp)
                        ) {
                            Text(item.name, modifier = Modifier.weight(1f))
                            Text(item.quantity.toString(), modifier = Modifier.weight(0.5f))
                        }
                        HorizontalDivider()
                    }
                }
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomEnd
        ) {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = Color.DarkGray,
                contentColor = Color.White,
                modifier = Modifier.padding(20.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDashboardScreen() {
    MaterialTheme {
        DashboardScreen(
            username = "User",
            items = listOf(
                Item("Monitor", 2),
                Item("Processor", 3),
                Item("RAM", 5),
                Item("SSD", 3),
                Item("Mouse", 1)
            ),
            onAddClick = {}
        )
    }
}