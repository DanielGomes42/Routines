package com.dgx.rotinadgx.Domain.usecase



import com.dgx.rotinadgx.Domain.model.Routine
import com.dgx.rotinadgx.Domain.repository.RoutineRepository

class SaveRoutineUseCase(
    private val repository: RoutineRepository
) {

    suspend operator fun invoke(
        routine: Routine
    ): Long {

        // Validação simples:
        // a rotina precisa ter um título.
        if (routine.title.isBlank()) {
            throw IllegalArgumentException(
                "O título da rotina não pode ficar vazio."
            )
        }

        // O texto que será falado também precisa existir.
        if (routine.speechText.isBlank()) {
            throw IllegalArgumentException(
                "O texto falado não pode ficar vazio."
            )
        }

        // Validação da hora.
        if (routine.hour !in 0..23) {
            throw IllegalArgumentException(
                "Hora inválida."
            )
        }

        // Validação dos minutos.
        if (routine.minute !in 0..59) {
            throw IllegalArgumentException(
                "Minuto inválido."
            )
        }

        // Se tudo estiver certo,
        // mandamos o Repository salvar a rotina.
        return repository.insertRoutine(routine)
    }
}