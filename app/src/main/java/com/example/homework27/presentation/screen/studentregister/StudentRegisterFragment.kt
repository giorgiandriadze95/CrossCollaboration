package com.example.homework27.presentation.screen.studentregister

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework27.databinding.FragmentStudentRegisterBinding
import com.example.homework27.extension.showSnackBar
import com.example.homework27.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class StudentRegisterFragment :
    BaseFragment<FragmentStudentRegisterBinding>(
        FragmentStudentRegisterBinding::inflate
    ) {

    private val viewModel: StudentRegisterViewModel by viewModels()

    override fun bind() {
        observeSideEffects()
    }

    override fun listeners() {
        binding.btnRegister.setOnClickListener {
            viewModel.onEvent(
                StudentRegisterEvent.Register(
                    email = binding.etEmail.text.toString(),
                    password = binding.etPassword.text.toString()
                )
            )
        }
    }

    private fun observeSideEffects() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.sideEffect.collect { effect ->
                when (effect) {
                    is StudentRegisterSideEffect.ShowSnackBar -> {
                        binding.root.showSnackBar(effect.message)
                    }

                    StudentRegisterSideEffect.NavigateToLogin -> {
                        findNavController().popBackStack()
                    }
                }
            }
        }
    }
}