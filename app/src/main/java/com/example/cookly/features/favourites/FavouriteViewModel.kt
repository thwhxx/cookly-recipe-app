package com.example.cookly.features.favourites

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cookly.data.favourites.FavouriteDatabase
import com.example.cookly.data.favourites.FavouriteEntity
import com.example.cookly.data.favourites.FavouriteRepository
import com.example.cookly.data.source.remote.MealDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch
import java.util.Locale

class FavouriteViewModel(app: Application) : AndroidViewModel(app) {

    private val repo: FavouriteRepository

    val favourites: StateFlow<List<FavouriteEntity>>

    init {
        val dao = FavouriteDatabase.getInstance(app).favouriteDao()
        repo = FavouriteRepository(dao)

        favourites = repo.getFavourites()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
    }

    fun isFavouriteFlow(mealId: String) = repo.isFavourite(mealId)

    fun addFavourite(meal: MealDto) {
        val mealId = meal.idMeal ?: return
        val name = meal.strMeal ?: return
        val thumb = meal.strMealThumb ?: ""

        viewModelScope.launch {
            val entity = FavouriteEntity(
                mealId = mealId,
                mealName = name,
                thumbnail = thumb,
                notes = null,
                updatedAt = System.currentTimeMillis()
            )
            repo.addFavourite(entity)
        }
    }

    fun removeFavourite(mealId: String) {
        viewModelScope.launch {
            repo.removeFavourite(mealId)
        }
    }
}
