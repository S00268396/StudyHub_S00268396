package com.example.studyhub_s00268396

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableIntStateOf
import kotlinx.coroutines.selects.select
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Text
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studyhub_s00268396.Datas.Class_Data.TimetableClass
import androidx.compose.material3.CardDefaults

@Preview(showBackground = true)

@Composable
fun TimetableScreen() {

    var selectedTab by remember {
        mutableIntStateOf(1)
    }

    Scaffold(

        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = "Home")
                    },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = {
                        Icon(Icons.Default.CalendarMonth, contentDescription = "My Timetable")
                    },
                    label = { Text("My Timetable") }
                )

                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = {
                        Icon(Icons.Default.CheckCircle, contentDescription = "My Assignments")
                    },
                    label = { Text("My Assignments") }
                )

                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    },
                    label = { Text("Profile") }
                )
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = "My Timetable",
                style = MaterialTheme.typography.headlineLarge
            )
        }

    }
    //Data
    val classes = remember {
        mutableStateListOf(

            TimetableClass(
                "Tue",
                "09:00",
                "11:00",
                "Advanced Games Programming",
                "B2313"
            ),

            TimetableClass(
                "Tue",
                "11:00",
                "12:00",
                "Rich App Dev",
                "E0011"
            ),

            TimetableClass(
                "Tue",
                "12:00",
                "13:00",
                "Soft Proj Mgmt",
                "B2313"
            )
        )
    }
    LazyColumn {

        items(classes) { timetableClass ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),

                elevation = CardDefaults.cardElevation(
                    defaultElevation = 4.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = timetableClass.day,
                        style = MaterialTheme.typography.labelLarge
                    )

                    Text(
                        text = timetableClass.model,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "${timetableClass.startTime} - ${timetableClass.endTime}"
                    )

                    Text(
                        text = "Room: ${timetableClass.room}"
                    )
                }
            }
        }
    }
}
