package com.boulangerie.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val clientName: String,
    val clientPhone: String,
    val description: String,
    val deliveryDateTime: Long,
    val isPaid: Boolean,
    val status: String
)