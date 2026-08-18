package com.dgx.rotinadgx.Domain.repository


import com.dgx.rotinadgx.Domain.model.Routine
import kotlinx.coroutines.flow.Flow

interface RoutineRepository {

    suspend fun insertRoutine(routine: Routine): Long

    fun getAllRoutines(): Flow<List<Routine>>

    suspend fun getRoutineById(id: Long): Routine?

    suspend fun deleteRoutine(id: Long)

    suspend fun updateEnabled(
        id: Long,
        enabled: Boolean
    )
}