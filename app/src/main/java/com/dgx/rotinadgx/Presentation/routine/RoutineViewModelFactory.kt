package com.dgx.rotinadgx.Presentation.routine

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dgx.rotinadgx.Domain.model.Routine
import com.dgx.rotinadgx.Domain.usecase.SaveRoutineUseCase
import kotlinx.coroutines.launch

class RoutineViewModel(
    private val saveRoutineUseCase: SaveRoutineUseCase
) : ViewModel() {

    fun saveRoutine(
        title: String,
        speechText: String,
        hour: Int,
        minute: Int
    ) {

        viewModelScope.launch {

            val routine = Routine(
                title = title,
                speechText = speechText,
                hour = hour,
                minute = minute
            )

            saveRoutineUseCase(routine)
        }
    }
}
