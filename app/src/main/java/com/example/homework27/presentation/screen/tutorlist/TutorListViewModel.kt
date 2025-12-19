package com.example.homework27.presentation.screen.tutorlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework27.domain.model.Subject
import com.example.homework27.domain.model.Tutor
import com.example.homework27.domain.usecase.GetSubjectsUseCase
import com.example.homework27.domain.usecase.GetTutorsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TutorListViewModel @Inject constructor(
    private val getSubjectsUseCase: GetSubjectsUseCase,
    private val getTutorsUseCase: GetTutorsUseCase
) : ViewModel() {

    private val _subjects = MutableStateFlow<List<Subject>>(emptyList())
    val subjects = _subjects.asStateFlow()

    private val _allTutors = MutableStateFlow<List<Tutor>>(emptyList())
    private val _filteredTutors = MutableStateFlow<List<Tutor>>(emptyList())
    val tutors = _filteredTutors.asStateFlow()

    init {
        loadSubjects()
        loadTutors()
    }

    private fun loadSubjects() {
        _subjects.value = getSubjectsUseCase()
    }

    private fun loadTutors() {
        viewModelScope.launch {
            val tutors = getTutorsUseCase()
            _allTutors.value = tutors
            _filteredTutors.value = tutors
        }
    }

    fun onSubjectClicked(subjectName: String) {
        _subjects.value = _subjects.value.map {
            it.copy(isSelected = it.name == subjectName)
        }

        _filteredTutors.value =
            _allTutors.value.filter { it.subject == subjectName }
    }
}

