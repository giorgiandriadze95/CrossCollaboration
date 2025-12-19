package com.example.homework27.data.remote.mapper

import com.example.homework27.data.remote.dto.TutorRemoteDto
import com.example.homework27.domain.model.Tutor

fun TutorRemoteDto.toDomain(): Tutor {
    return Tutor(
        id = id,
        name = name,
        subject = subject,
        location = address,
        priceMonth = price.toDouble(),
        imageUrl = photoUrl,
        lat = lat,
        lng = lng
    )
}
