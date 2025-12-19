package com.example.homework27.presentation.screen.tutorregister

import androidx.lifecycle.viewModelScope
import com.example.homework27.domain.repository.SubjectRepository
import com.example.homework27.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(private val subjectRepository: SubjectRepository): BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(
    initialState = RegisterState()
) {
    init {
        onEvent(RegisterEvent.LoadSubjects)
    }

    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.LoadSubjects -> loadSubjects()
        }
    }

    private fun loadSubjects() {
        updateState { it.copy(isLoading = true) }

        viewModelScope.launch {
            updateState {
                it.copy(
                    isLoading = false,
                )
            }
        }
    }
}