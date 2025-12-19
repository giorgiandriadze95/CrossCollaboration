package com.example.homework27.presentation.screen.tutorlist

import androidx.recyclerview.widget.DiffUtil
import com.example.homework27.domain.model.Tutor

class TutorDiffCallback : DiffUtil.ItemCallback<Tutor>() {

    override fun areItemsTheSame(oldItem: Tutor, newItem: Tutor): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Tutor, newItem: Tutor): Boolean {
        return oldItem == newItem
    }
}