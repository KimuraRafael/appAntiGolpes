package br.com.appantigolpes.analise

import br.com.appantigolpes.dados.modelo.AppOrigem
import br.com.appantigolpes.dados.modelo.NivelRisco
import br.com.appantigolpes.dados.modelo.Notificacao
import org.junit.Assert.assertNull
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class AnalisadorGolpeTest {
    private val analisador = AnalisadorGolpe()

    private fun mensagem(texto: String) =
        Notificacao("Desconhecido", texto, AppOrigem.SMS, LocalDateTime.now())

    @Test
    fun falsoParente_comPix_eRiscoAlto() {
        val alerta = analisador.analisarGolpe(mensagem("Oi mãe, troquei de número. Me faz um pix?"))

        assertEquals(NivelRisco.ALTO, alerta?.nivelRisco)
    }

    @Test
    fun pixSozinho_eRiscoMedio() {
        val alerta = analisador.analisarGolpe(mensagem("Me manda um pix"))

        assertEquals(NivelRisco.MEDIO, alerta?.nivelRisco)
    }

    @Test
    fun apenasLink_eRiscoBaixo() {
        val alerta = analisador.analisarGolpe(mensagem("https://exemplo.com"))

        assertEquals(NivelRisco.BAIXO, alerta?.nivelRisco)
    }

    @Test
    fun mensagemNormal_naoGeraAlerta() {
        val alerta = analisador.analisarGolpe(mensagem("Bom dia, vó! Tudo bem?"))

       assertNull(alerta)
    }

    @Test
    fun trocaDeNumero_emMaiusculo_eDetectada() {
        val alerta = analisador.analisarGolpe(mensagem("TROQUEI DE NÚMERO"))

        assertEquals(NivelRisco.MEDIO, alerta?.nivelRisco)
    }
}