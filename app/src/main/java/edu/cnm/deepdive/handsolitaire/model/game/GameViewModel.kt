package edu.cnm.deepdive.handsolitaire.model.game

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.cnm.deepdive.handsolitaire.model.domain.Hand
import edu.cnm.deepdive.handsolitaire.service.GameService
import jakarta.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(private val gameService: GameService): ViewModel() {

    val hand: LiveData<Hand>
        field: MutableLiveData<Hand> = MutableLiveData()
    val throwable: LiveData<Throwable?>
        field: MutableLiveData<Throwable?> = MutableLiveData()

    init {
        newGame()
    }

    fun newGame() {
        throwable.value = null
        gameService.newGame()
            .thenAccept { hand.postValue(it) }
            .exceptionally { postThrowable(it) }
    }

    fun draw() {
        throwable.value = null
        gameService.draw(hand.value ?: throw IllegalStateException("Hand is null"))
            .thenAccept { hand.postValue(it) }
            .exceptionally { postThrowable(it) }
    }

    fun reduce() {
        throwable.value = null
        gameService.reduce(hand.value ?: throw IllegalStateException("Hand is null"))
            .thenAccept { hand.postValue(it) }
            .exceptionally { postThrowable(it) }
    }

    fun lastPull() {
        throwable.value = null
        gameService.lastPull(hand.value ?: throw IllegalStateException("Hand is null"))
            .thenAccept { hand.postValue(it) }
            .exceptionally { postThrowable(it) }
    }

    private fun postThrowable(throwable: Throwable): Void? {
        Log.e(tag, throwable.message, throwable)
        this.throwable.postValue(throwable)
        return null
    }
}

private val tag: String = GameViewModel::class.java.simpleName