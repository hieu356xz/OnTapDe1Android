package com.example.ontapde1.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "book")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val picture: Int,
    val title: String,
    val author: String,
    val description: String,
    val price: Float,
    val favourite: Boolean,
)
