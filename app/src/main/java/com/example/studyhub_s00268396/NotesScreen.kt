package com.example.studyhub_s00268396

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studyhub_s00268396.Datas.Class_Data.TimetableClass
import androidx.compose.material.icons.filled.Person
import com.example.studyhub_s00268396.Datas.Notes_Data.NotesClass
import androidx.compose.foundation.layout.Spacer

@Preview(showBackground = true)

@Composable
fun NotesScreen() {

    var selectedTab by remember {
        mutableIntStateOf(4)
    }
    var searchText by remember {
        mutableIntStateOf("")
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
                text = "My Notes",
                style = MaterialTheme.typography.headlineLarge
            )
        }

        //Search
//        Text(
//
//        )

    }
    //Data
    val notes = remember {
        mutableStateListOf(

            NotesClass(
                "Tue",
                "09:00",
            ),

            NotesClass(
                "Tue",
                "09:00",
            ),

            NotesClass(
                "Tue",
                "09:00",
            )
        )
    }

    Spacer(modifier = Modifier.height((16.dp)))

    LazyColumn {

        items(notes) { NotesClass ->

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
                        text = NotesClass.tile,
                        style = MaterialTheme.typography.labelLarge
                    )

                    Text(
                        text = NotesClass.description,
                        style = MaterialTheme.typography.titleMedium
                    )

                }
            }
        }
    }
}
