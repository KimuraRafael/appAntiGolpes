package br.com.appantigolpes.dados.modelo

import java.time.LocalDateTime

data class Notificacao(val remetente: String,
                       val texto: String,
                       val appOrigem: AppOrigem,
                       val  dataHora: LocalDateTime)
