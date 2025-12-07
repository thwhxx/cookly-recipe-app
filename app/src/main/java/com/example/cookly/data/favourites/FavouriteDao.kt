package com.example.cookly.data.favourites

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavouriteDao {

    @Query("SELECT * FROM favourites ORDER BY updated_at DESC")
    fun getAll(): Flow<List<FavouriteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favourites WHERE meal_id = :mealId)")
    fun isFavourite(mealId: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(favourite: FavouriteEntity)

    @Query("DELETE FROM favourites WHERE meal_id = :mealId")
    suspend fun deleteByMealId(mealId: String)
}
