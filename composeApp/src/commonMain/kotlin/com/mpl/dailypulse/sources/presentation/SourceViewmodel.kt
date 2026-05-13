package com.mpl.dailypulse.sources.presentation

import com.mpl.dailypulse.BaseViewmodel
import com.mpl.dailypulse.sources.domain.SourceUsecase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SourceViewmodel(
    private val sourceUsecase: SourceUsecase
): BaseViewmodel() {
    private val _sourceState: MutableStateFlow<SourceState> = MutableStateFlow(
        SourceState(
            loading = true
        )
    )

    val sourceState: StateFlow<SourceState> get() = _sourceState

    init {
        getSources()
    }

    fun getSources(fetchSources: Boolean = false) {
        scope.launch {
            _sourceState.emit(
                SourceState(
                    loading = true,
                    sourceList = _sourceState.value.sourceList
                )
            )

            delay(2000)

            val fetchSources = sourceUsecase.getSource(fetchSources)

            _sourceState.emit(SourceState(sourceList = fetchSources))
        }
    }
}