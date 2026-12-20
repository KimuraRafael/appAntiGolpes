package br.com.appantigolpes.dados.modelo

import java.time.LocalDateTime

data class Alerta(
    val notificacao: Notificacao,
    val nivelRisco: NivelRisco,
    val motivos: List<String>,
    val dataHora: LocalDateTime,
    val resposta: Resposta? = null)
