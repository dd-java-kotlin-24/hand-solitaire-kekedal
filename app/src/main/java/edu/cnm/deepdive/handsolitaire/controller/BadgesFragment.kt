package edu.cnm.deepdive.handsolitaire.controller

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import dagger.hilt.android.AndroidEntryPoint
import edu.cnm.deepdive.handsolitaire.databinding.FragmentBadgesBinding

@AndroidEntryPoint
class BadgesFragment : Fragment() {

    private lateinit var binding: FragmentBadgesBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBadgesBinding.inflate(inflater, container, false)
        return binding.root
    }

}
