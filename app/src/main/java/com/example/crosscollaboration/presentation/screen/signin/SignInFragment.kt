package com.example.crosscollaboration.presentation.screen.signin

import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.crosscollaboration.R
import com.example.crosscollaboration.databinding.FragmentSignInBinding
import com.example.crosscollaboration.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SignInFragment :
    BaseFragment<FragmentSignInBinding>(FragmentSignInBinding::inflate) {

    private val viewModel: SignInViewModel by viewModels()

    override fun bind() {

    }

    override fun listeners() = with(binding) {

        etEmail.doAfterTextChanged {
            viewModel.onEvent(
                SignInEvent.EmailChanged(it.toString())
            )
        }

        etPassword.doAfterTextChanged {
            viewModel.onEvent(
                SignInEvent.PasswordChanged(it.toString())
            )
        }

        btnSignIn.setOnClickListener {
            viewModel.onEvent(SignInEvent.LoginClicked)
        }

        tvForgotPassword.setOnClickListener {
            findNavController().navigate(
                R.id.action_signInFragment_to_forgotPasswordFragment
            )
        }

        tvSignUp.setOnClickListener {
            findNavController().navigate(
                R.id.action_signInFragment_to_signUpFragment
            )
        }
    }

    override fun setupObservers() {

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                with(binding) {
                    btnSignIn.isEnabled = !state.isLoading
                    btnSignIn.text =
                        if (state.isLoading) {
                            "Loading..."
                        } else {
                            getString(R.string.sign_in_btn)
                        }
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.sideEffect.collect { effect ->
                when (effect) {
                    SignInSideEffect.NavigateToMain -> {
                        findNavController().navigate(
                            R.id.action_signInFragment_to_mainFragment
                        )
                    }
                }
            }
        }
    }
}