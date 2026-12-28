package br.com.appantigolpes.analise

import br.com.appantigolpes.dados.modelo.Alerta
import br.com.appantigolpes.dados.modelo.NivelRisco
import br.com.appantigolpes.dados.modelo.Notificacao
import java.time.LocalDateTime

class AnalisadorGolpe(private val regras: List<RegraGolpe> = RegrasPadrao.lista) {

    fun analisarGolpe(notificacao: Notificacao): Alerta? {
        val texto = notificacao.texto.lowercase()
        val casadas = regras.filter { it.padrao.containsMatchIn(notificacao.texto) }
        val pontos = casadas.sumOf { it.peso }

        if(casadas.isEmpty()) return null

        return Alerta(
            notificacao = notificacao,
            nivelRisco = classificar(pontos),
            motivos = casadas.map { it.motivo },
            dataHora = LocalDateTime.now(),
        )
    }

    private fun classificar(pontos: Int): NivelRisco = when (pontos) {
        in 0..2 -> NivelRisco.BAIXO
        in 3..4 -> NivelRisco.MEDIO
        else -> NivelRisco.ALTO
    }
}