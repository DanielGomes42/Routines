package com.dgx.rotinadgx.Domain.model


data class Routine(
    val id: Long = 0,

    // Nome da rotina
    val title: String,

    // Texto que o aplicativo vai falar
    val speechText: String,

    // Hora do lembrete
    val hour: Int,

    // Minuto do lembrete
    val minute: Int,

    // Diz se a rotina está ativa
    val isEnabled: Boolean = true
)