package com.example.homework27.presentation.screen.tutorlist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import com.example.homework27.databinding.ItemTutorBinding
import com.example.homework27.domain.model.Tutor

class TutorAdapter :
    ListAdapter<Tutor, TutorViewHolder>(TutorDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TutorViewHolder {
        val binding = ItemTutorBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TutorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TutorViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
