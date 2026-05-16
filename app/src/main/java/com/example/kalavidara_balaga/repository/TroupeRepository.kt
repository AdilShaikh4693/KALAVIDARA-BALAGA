package com.example.kalavidara_balaga.repository

import com.example.kalavidara_balaga.model.Troupe
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class TroupeRepository {
    private val firestore = FirebaseFirestore.getInstance()
    private val troupesCollection = firestore.collection("troupes")

    suspend fun getTroupes(): List<Troupe> {
        return try {
            val snapshot = troupesCollection.get().await()
            val list = snapshot.toObjects(Troupe::class.java)
            if (list.isEmpty()) getMockTroupes() else list
        } catch (e: Exception) {
            getMockTroupes()
        }
    }

    private fun getMockTroupes(): List<Troupe> {
        return listOf(
            Troupe(
                id = "1",
                name = "Sri Vinayaka Dollu Kunitha",
                artForm = "Dollu Kunitha",
                district = "Shimoga",
                leadContact = "9876543210",
                groupPhotoUrl = "https://karnatakatourism.org/wp-content/uploads/2020/06/Dollu-Kunitha.jpg",
                description = "Authentic Dollu Kunitha performers with over 20 years of experience. We perform at weddings, festivals, and corporate events.",
                equipment = "10 Large Drums, 2 Cymbals, Own Sound System",
                portfolioUrls = listOf(
                    "https://karnatakatourism.org/wp-content/uploads/2020/06/Dollu-Kunitha.jpg",
                    "https://i.ytimg.com/vi/x_tT4L0z0yU/maxresdefault.jpg"
                )
            ),
            Troupe(
                id = "2",
                name = "Karunadu Pooja Kunitha",
                artForm = "Pooja Kunitha",
                district = "Mandya",
                leadContact = "9123456789",
                groupPhotoUrl = "https://karnatakatourism.org/wp-content/uploads/2020/06/Pooja-Kunitha.jpg",
                description = "Traditional Pooja Kunitha dancers specializing in religious ceremonies and cultural fairs.",
                equipment = "Decorated Pooja structures, Traditional Costumes",
                portfolioUrls = listOf(
                    "https://karnatakatourism.org/wp-content/uploads/2020/06/Pooja-Kunitha.jpg"
                )
            )
        )
    }

    suspend fun getTroupeById(id: String): Troupe? {
        return try {
            val doc = troupesCollection.document(id).get().await()
            doc.toObject(Troupe::class.java)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun addTroupe(troupe: Troupe) {
        try {
            troupesCollection.add(troupe).await()
        } catch (e: Exception) {
            // Log error
        }
    }
}
