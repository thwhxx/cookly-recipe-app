package com.example.cookly.data.favourites;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {FavouriteEntity.class}, version = 1)
public abstract class AppDb extends RoomDatabase {
    public abstract FavouriteDao favouriteDao();
}
