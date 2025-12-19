package com.example.homework27.presentation.screen.authorization

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework27.databinding.FragmentAuthorizationBinding
import com.example.homework27.extension.showSnackBar
import com.example.homework27.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AuthorizationFragment :
    BaseFragment<FragmentAuthorizationBinding>(FragmentAuthorizationBinding::inflate) {

    private val viewModel: AuthorizationViewModel by viewModels()

    override fun bind() {
        collectSideEffects()
    }

    override fun listeners() = with(binding) {

        btnLogin.setOnClickListener {
            viewModel.onEvent(
                AuthorizationEvent.Login(
                    email = etEmail.text.toString(),
                    password = etPassword.text.toString()
                )
            )
        }

        btnTutorRegister.setOnClickListener {
            findNavController().navigate(
                AuthorizationFragmentDirections
                    .actionAuthorizationFragmentToRegisterFragment()
            )
        }

        btnStudentRegister.setOnClickListener {
            findNavController().navigate(
                AuthorizationFragmentDirections
                    .actionAuthorizationFragmentToStudentRegisterFragment()
            )
        }
    }

    private fun collectSideEffects() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.sideEffect.collect { effect ->
                when (effect) {
                    is AuthorizationSideEffect.ShowSnackBar -> {
                        binding.root.showSnackBar(effect.message)
                    }

                    AuthorizationSideEffect.NavigateToTutorList -> {
                        findNavController().navigate(
                            AuthorizationFragmentDirections
                                .actionAuthorizationFragmentToTutorListFragment()
                        )
                    }
                }
            }
        }
    }
}
