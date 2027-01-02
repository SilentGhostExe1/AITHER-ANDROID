package com.aithergroup.aither.feature.voice

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class VoiceViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(VoiceUiState())
    val uiState: StateFlow<VoiceUiState> = _uiState.asStateFlow()

    fun toggleMicrophone() {
        _uiState.update { state ->
            state.copy(
                isMicrophoneMuted = !state.isMicrophoneMuted
            )
        }
    }

    fun updateTranscript(text: String) {
        _uiState.update {
            it.copy(transcript = text)
        }
    }

    fun updateStatus(status: VoiceStatus) {
        _uiState.update {
            it.copy(
                status = status,
                errorMessage = null
            )
        }
    }

    fun updateModel(model: String) {
        _uiState.update {
            it.copy(activeModel = model)
        }
    }

    fun setError(message: String) {
        _uiState.update {
            it.copy(
                status = VoiceStatus.ERROR,
                errorMessage = message
            )
        }
    }

    fun endSession() {
        _uiState.value = VoiceUiState()
    }
}
