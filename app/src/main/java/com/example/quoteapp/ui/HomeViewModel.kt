package com.example.quoteapp.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quoteapp.data.QuoteModel
import com.example.quoteapp.data.QuoteRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class HomeViewModel(private val quoteRepository: QuoteRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _timeLeft = MutableStateFlow(10)
    val timeLeft = _timeLeft.asStateFlow()

    private var timerJob: Job? = null

    init {
        getRandomQuote()
    }


    fun getRandomQuote() {
        startTimer()
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (isActive) {
                try {
                    val response = quoteRepository.getRandomQuote()
                    _uiState.value = UiState.Success(response)

                } catch (e: Exception) {
                    Log.d("HomeViewModel", "Error fetching random quote: ${e.message}")
                    _uiState.value = UiState.Error("Failed to fetch random quote")
                    e.printStackTrace()
                }

                _timeLeft.value = 10
                while (_timeLeft.value > 0) {
                    delay(5000)
                    _timeLeft.value--
                }
            }
        }
    }
}

sealed class UiState {
    object Loading : UiState()
    data class Success(val quote: QuoteModel) : UiState()
    data class Error(val message: String) : UiState()
}
