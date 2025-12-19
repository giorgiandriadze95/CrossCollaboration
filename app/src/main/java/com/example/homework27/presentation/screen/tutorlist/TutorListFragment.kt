package com.example.homework27.presentation.screen.tutorlist

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.homework27.databinding.FragmentTutorListBinding
import com.example.homework27.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class TutorListFragment : BaseFragment<FragmentTutorListBinding>(FragmentTutorListBinding::inflate) {

    private val viewModel: TutorListViewModel by viewModels()
    private lateinit var subjectAdapter: SubjectAdapter
    private lateinit var tutorAdapter: TutorAdapter

    override fun bind() {
        subjectAdapter = SubjectAdapter { name ->
            viewModel.onSubjectClicked(name)
        }
        binding.rvSubjectFilter.adapter = subjectAdapter

        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewModel.subjects.collect {
                subjectAdapter.submitList(it)
            }
        }

        subjectAdapter = SubjectAdapter { name ->
            viewModel.onSubjectClicked(name)
        }
        binding.rvSubjectFilter.adapter = subjectAdapter

        tutorAdapter = TutorAdapter()
        binding.rvTutorList.adapter = tutorAdapter

        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewModel.subjects.collect {
                subjectAdapter.submitList(it)
            }
        }

        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewModel.tutors.collect {
                tutorAdapter.submitList(it)
            }
        }
    }

    override fun listeners() {

    }
}