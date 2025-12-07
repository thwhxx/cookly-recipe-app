package com.example.cookly.data.favourites

import kotlinx.coroutines.flow.Flow

class FavouriteRepository(
    private val dao: FavouriteDao
) {

    fun getFavourites(): Flow<List<FavouriteEntity>> = dao.getAll()

    fun isFavourite(mealId: String): Flow<Boolean> = dao.isFavourite(mealId)

    suspend fun addFavourite(entity: FavouriteEntity) {
        dao.upsert(entity)
    }

    suspend fun removeFavourite(mealId: String) {
        dao.deleteByMealId(mealId)
    }
}
