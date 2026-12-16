package com.example.studyhub_s00268396.Datas

class MyAssignment_data {

    data class MyAssignmetClass(
        val model : String,
        val dueDate: String,
        val dueTime: String,
        val isDone: Boolean = false
    )
}