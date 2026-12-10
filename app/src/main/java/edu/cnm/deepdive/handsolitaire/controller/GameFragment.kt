package edu.cnm.deepdive.handsolitaire.controller

import android.content.pm.ActivityInfo
import android.graphics.Rect
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import dagger.hilt.android.AndroidEntryPoint
import edu.cnm.deepdive.handsolitaire.adapter.HandAdapter
import edu.cnm.deepdive.handsolitaire.databinding.FragmentGameBinding
import edu.cnm.deepdive.handsolitaire.model.domain.Deck
import edu.cnm.deepdive.handsolitaire.model.domain.Hand
import kotlin.random.Random

@AndroidEntryPoint
class GameFragment : Fragment() {

    private var _binding: FragmentGameBinding? = null
    private val binding: FragmentGameBinding
        get() = _binding ?: throw IllegalStateException("Binding not initialized")

    private var initialOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val deck = Deck()
        deck.shuffle(Random.Default)
        val hand = Hand(deck)
        binding.hand.addItemDecoration(OverlapDecoration())
        binding.hand.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.hand.adapter = HandAdapter(hand, requireContext())
    }

    override fun onResume() {
        super.onResume()
        activity?.let {
            initialOrientation = it.requestedOrientation
            it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        }
    }

    override fun onPause() {
        activity?.requestedOrientation = initialOrientation
        super.onPause()
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    private class OverlapDecoration : RecyclerView.ItemDecoration() {

        override fun getItemOffsets(
            outRect: Rect,
            view: View,
            parent: RecyclerView,
            state: RecyclerView.State
        ) {
//            if (parent.getChildAdapterPosition(view) != 0) {
                outRect.set(0, 0, -300, 0)
//            }
        }
    }
}
