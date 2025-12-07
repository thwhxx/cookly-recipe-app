package com.example.cookly.data.favourites

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favourites")
data class FavouriteEntity(
    @PrimaryKey
    @ColumnInfo(name = "meal_id")
    val mealId: String,

    @ColumnInfo(name = "meal_name")
    val mealName: String,

    @ColumnInfo(name = "thumbnail")
    val thumbnail: String,

    @ColumnInfo(name = "notes")
    val notes: String? = null,

    // Lưu dạng millis cho gọn
    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis()
)
