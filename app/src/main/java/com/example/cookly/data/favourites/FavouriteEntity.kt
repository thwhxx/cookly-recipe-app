package com.example.cookly.data.favourites;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class FavouriteEntity{
    @PrimaryKey
    public int id;

    @ColumnInfo(name = "meal_name")
    public String mealName;
}
