package com.example.homework27.presentation.screen.tutorlist

import androidx.recyclerview.widget.RecyclerView
import com.example.homework27.databinding.ItemTutorBinding
import com.example.homework27.domain.model.Tutor
import coil.load
import com.example.homework27.R

class TutorViewHolder(
    private val binding: ItemTutorBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(tutor: Tutor) {
        binding.tvTutorName.text = tutor.name
        binding.tvTutorSubject.text = tutor.subject
        binding.tvTutorPrice.text = "${tutor.priceMonth} ₾"
        binding.tvTutorLocation.text = tutor.location

        binding.ivTutorAvatar.load(tutor.imageUrl) {
            placeholder(R.drawable.ic_person_placeholder)
            error(R.drawable.ic_person_placeholder)
        }
    }
}
