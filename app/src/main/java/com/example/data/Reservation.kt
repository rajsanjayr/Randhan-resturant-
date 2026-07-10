package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reservations")
data class Reservation(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val phone: String,
    val guestCount: Int,
    val date: String,
    val time: String,
    val notes: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
