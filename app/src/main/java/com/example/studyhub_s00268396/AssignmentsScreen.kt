package com.example.studyhub_s00268396

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studyhub_s00268396.Datas.MyAssignment_data.MyAssignmetClass


@Preview(showBackground = true)


@Composable
fun MyAssignmentsScreen(){
    var selectedTab by remember {
        mutableIntStateOf(2)
    }
    var selectedFilter by remember {
        mutableStateOf("All")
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
    ){ innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = "My Assignments",
                style = MaterialTheme.typography.headlineLarge
            )
        }
    }
    //Data
    val Assignmets = remember {
        mutableStateListOf(

            MyAssignmetClass(
                "Project 300",
                "Due: 21 Dec",
                "23:00",
                true

            ),

            MyAssignmetClass(
                "Mobile App Dev",
                "Due: 18 Dec",
                "9:00",
                false
            ),

            MyAssignmetClass(
                "Rich App Dev",
                "Due: 18 Dec",
                "23:00",
                true
            ),
        )
    }

    LazyColumn {

        items(Assignmets) { assignments ->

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
                        text = assignments.model,
                        style = MaterialTheme.typography.labelLarge
                    )

                    Text(
                        text = assignments.dueDate,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "${assignments.dueTime}"
                    )
                }

                when(selectedFilter){
                    "All" -> true
                    "Due soon" -> !assignments.isDone
                    "Done" -> assignments.isDone
                    else -> true

                }

                //Filter
               Row{
                   Button(onClick = {
                       selectedFilter = "All"
                   }){
                       Text("All")
                   }

                   Button(onClick = {
                       selectedFilter = "Due Soon"
                   }){
                       Text("Due Soon")
                   }

                   Button(onClick = {
                       selectedFilter = "Done"
                   }){
                       Text("Done")
                   }
               }
            }
        }
    }
}