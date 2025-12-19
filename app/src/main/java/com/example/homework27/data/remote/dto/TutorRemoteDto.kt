package com.example.homework27.data.remote.dto

import com.google.firebase.firestore.DocumentId

data class TutorRemoteDto(
    @DocumentId
    val id: String = "",

    val name: String = "",
    val subject: String = "",
    val price: Int = 0,
    val address: String = "",
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val photoUrl: String = ""
)
