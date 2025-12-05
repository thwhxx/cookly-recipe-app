package com.example.cookly.data.favourites;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FavouriteDao {
    @Query("SELECT * FROM favourite")
    List<FavouriteEntity> getAll();

    @Query("SELECT * FROM favourite WHERE id IN (:favouriteIds)")
    List<FavouriteEntity> loadAllByIds(int[] favouriteIds);

    @Query("SELECT * FROM favourite WHERE meal_name LIKE :mealName LIMIT 1")
    FavouriteEntity findByName(String name);

    @Insert
    void insertAll(FavouriteEntity... favourites);

    @Delete
    void delete(FavouriteEntity favourite);
}
