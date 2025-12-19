package com.example.homework27.presentation.screen.splash

import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework27.R
import com.example.homework27.databinding.FragmentSplashBinding
import com.example.homework27.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment :
    BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    override fun bind() {
        navigateToAuth()
    }

    override fun listeners() = Unit

    private fun navigateToAuth() {
        viewLifecycleOwner.lifecycleScope.launch {
            delay(3000)
            findNavController().navigate(
                R.id.action_splashFragment_to_authorizationFragment
            )
        }
    }
}
