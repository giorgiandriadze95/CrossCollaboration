package com.example.homework27.data.remote.source

import com.example.homework27.data.remote.dto.TutorRemoteDto
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class TutorRemoteDataSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {

    suspend fun getTutors(): List<TutorRemoteDto> {
        return firestore
            .collection("რეპეტიტორები")
            .get()
            .await()
            .documents
            .mapNotNull { doc ->
                doc.toObject(TutorRemoteDto::class.java)?.copy(
                    id = doc.id
                )
            }
    }
}
