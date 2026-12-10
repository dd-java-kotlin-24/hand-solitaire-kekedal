package edu.cnm.deepdive.handsolitaire.model.game

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.cnm.deepdive.handsolitaire.model.domain.Hand
import edu.cnm.deepdive.handsolitaire.service.GameService
import jakarta.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(gameService: GameService) {

    val hand: LiveData<Hand>
        field: MutableLiveData<Hand> = MutableLiveData()
    val throwable: LiveData<Throwable>
        field: MutableLiveData<Throwable> = MutableLiveData()

    fun newGame() {
        TODO("Provide the implementation")
    }

    fun reduce() {
        TODO("Provide the implementation")
    }

    fun lastPull() {
        TODO("Provide the return value")
    }

    private fun postThrowable(throwable: Throwable): Void? {
        Log.e(tag, throwable.message, throwable)
        this.throwable.postValue(throwable)
        return null
    }
}

private val tag: String = GameViewModel::class.java.simpleName