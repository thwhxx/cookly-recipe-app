package com.example.cookly.data.favourites

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FavouriteDao {
    @get:Query("SELECT * FROM favourites")
    val all: MutableList<FavouriteEntity?>?

    @Query("SELECT * FROM favourites WHERE id IN (:favouriteIds)")
    fun loadAllByIds(favouriteIds: Array<String?>?): MutableList<FavouriteEntity?>?

    @Query("SELECT * FROM favourites WHERE meal_name LIKE :name LIMIT 1")
    fun findByName(name: String?): FavouriteEntity?

    @Insert
    fun insertAll(vararg favourites: FavouriteEntity?)

    @Delete
    fun delete(favourite: FavouriteEntity?)
}
