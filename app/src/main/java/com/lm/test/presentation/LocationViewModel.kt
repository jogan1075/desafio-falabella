package com.lm.test.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.lm.test.dataModels.LocationModel
import com.lm.test.domain.model.LocationModel
import com.lm.test.domain.usecase.ObserveLocationUseCase
import com.lm.test.domain.usecase.SaveLocationUseCase
import com.lm.test.di.ServiceLocator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class UiLocationState(
    val current: LocationModel? = null,
    val history: List<LocationModel> = emptyList(), // optional: we can map Room entity -> model
    val isCollecting: Boolean = false
)

class LocationViewModel(application: Application) : AndroidViewModel(application) {
    private val observeUseCase: ObserveLocationUseCase = ServiceLocator.provideObserveLocationUseCase(application)
    private val saveUseCase: SaveLocationUseCase = ServiceLocator.provideSaveLocationUseCase(application)

    private val _uiState = MutableStateFlow(UiLocationState())
    val uiState: StateFlow<UiLocationState> = _uiState.asStateFlow()

    // Shared flow to avoid multiple providers
    private val sharedLocationFlow = observeUseCase.observeLocations().shareIn(viewModelScope, SharingStarted.WhileSubscribed(5000), replay = 0)

    private var collecting = false

    fun startCollection() {
        if (collecting) return
        collecting = true
        _uiState.update { it.copy(isCollecting = true) }

        viewModelScope.launch {
            sharedLocationFlow.collect { loc ->
                // persist on IO
                withContext(Dispatchers.IO) { saveUseCase.save(loc) }

                // update ui
                _uiState.update { it.copy(current = loc) }
            }
        }
    }

    fun stopCollection() {
        collecting = false
        _uiState.update { it.copy(isCollecting = false) }
        // shared flow will naturally stop if no collectors; if you want cancel, keep a Job reference and cancel it
    }
}
