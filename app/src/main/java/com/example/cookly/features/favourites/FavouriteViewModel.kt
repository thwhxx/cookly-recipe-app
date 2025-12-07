package com.example.cookly.features.favourites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.identity.util.UUID
import com.example.cookly.data.favourites.FavouriteEntity
import com.example.cookly.data.favourites.FavouriteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.util.Calendar

class FavouriteViewModel : ViewModel() {
    private val repository = FavouriteRepository()
    val name = MutableStateFlow("")
    val thumbnail = MutableStateFlow("")
    val notes = MutableStateFlow("")
    val updatedAt = MutableStateFlow("")

    private val _favourites = MutableStateFlow<List<FavouriteEntity>>(emptyList())
    val favourites: StateFlow<List<FavouriteEntity>> = _favourites

    init {
        loadFavourites()
    }

    fun loadFavourites() {
        viewModelScope.launch {
            _favourites.value = repository.getFavourites()
        }
    }

    suspend fun addFavourite() {
        if (name.value.isNotBlank() && thumbnail.value.isNotBlank()) {
            val favourite = FavouriteEntity(
                id = UUID.randomUUID().toString(),
                mealName = name.value,
                notes = notes.value,
                thumbnail = thumbnail.value,
                updatedAt = SimpleDateFormat("yyyy-MM-dd").format(
                    Calendar.getInstance().time.toString()
                )
            )
            repository.addFavourite(favourite)
            name.value = ""
            notes.value = ""
            thumbnail.value = ""
            loadFavourites()
        }
    }
}