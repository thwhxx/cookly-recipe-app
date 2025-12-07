package com.example.cookly.data.favourites

import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FavouriteRepository {
    private val db = FirebaseFirestore.getInstance()
    private val favouritesRef = db.collection("favourite")

    suspend fun addFavourite(favouriteEntity: FavouriteEntity) {
        favouritesRef.document(favouriteEntity.id).set(favouriteEntity).await()
    }
    suspend fun getFavourites(): List<FavouriteEntity> {
        return favouritesRef.get().await().documents.mapNotNull { it.toObject(FavouriteEntity::class.java) }
    }
}