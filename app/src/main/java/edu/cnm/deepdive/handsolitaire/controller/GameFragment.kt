package edu.cnm.deepdive.handsolitaire.controller

import android.content.pm.ActivityInfo
import android.graphics.Rect
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import dagger.hilt.android.AndroidEntryPoint
import edu.cnm.deepdive.handsolitaire.adapter.HandAdapter
import edu.cnm.deepdive.handsolitaire.databinding.FragmentGameBinding
import edu.cnm.deepdive.handsolitaire.model.domain.Hand
import edu.cnm.deepdive.handsolitaire.model.game.GameViewModel
import kotlin.math.roundToInt

@AndroidEntryPoint
class GameFragment : Fragment() {

    private var _binding: FragmentGameBinding? = null
    private val binding: FragmentGameBinding
        get() = _binding ?: throw IllegalStateException("Binding not initialized")
    private val viewModel: GameViewModel by activityViewModels()

    private var initialOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameBinding.inflate(inflater, container, false)
        binding.draw.setOnClickListener {
            enableInteraction(false)
            viewModel.draw()
        }
        binding.reduce.setOnClickListener {
            enableInteraction(false)
            viewModel.reduce()
        }
        binding.lastPull.setOnClickListener {
            enableInteraction(false)
            viewModel.lastPull()
        }
        binding.hand.addItemDecoration(OverlapDecoration())
        binding.hand.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        enableInteraction(false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.hand.observe(viewLifecycleOwner) { hand ->
            handleHand(hand)
        }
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

    private fun handleHand(hand: Hand) {
        enableInteraction(true) // FIXME: see below
        // TODO: use the properties of hand and hand.deck to re-enable or otherwise update the state
        //  (enabled/disabled, visible/invisible/gone) of the buttons and any other widgets as appropriate.
        binding.hand.adapter = HandAdapter(hand, requireContext())
        binding.hand.scrollToPosition(hand.cards.indices.last)
    }

    private fun enableInteraction(isEnabled: Boolean) {
        binding.draw.isEnabled = isEnabled
        binding.reduce.isEnabled = isEnabled
        binding.lastPull.isEnabled = isEnabled
        // TODO: disable other widgets as appropriate.

    }

    private class OverlapDecoration : RecyclerView.ItemDecoration() {

        override fun getItemOffsets(
            outRect: Rect,
            view: View,
            parent: RecyclerView,
            state: RecyclerView.State
        ) {
//            if (parent.getChildAdapterPosition(view) != 0) {
            outRect.set(0, 0, (-0.5 * parent.height).roundToInt(), 0)
//            }
        }
    }
}
