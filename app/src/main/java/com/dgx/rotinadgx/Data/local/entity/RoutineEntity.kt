package com.dgx.rotinadgx.Data.local.entity


import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "routines")
data class RoutineEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val title: String,

    val speechText: String,

    val hour: Int,

    val minute: Int,

    val isEnabled: Boolean = true
)