package br.com.appantigolpes.analise

object RegrasPadrao {

    private val ignorarMaiusculas = setOf(RegexOption.IGNORE_CASE)

    val lista = listOf(
        RegraGolpe(
            nome = "troca_numero",
            padrao = Regex("troquei de n[uú]mero|meu n[uú]mero novo|esse [eé] meu novo", ignorarMaiusculas),
            peso = 3,
            motivo = "Diz que trocou de número",
        ),
        RegraGolpe(
            nome = "pedido_financeiro",
            padrao = Regex("\\bpix\\b|transfer[eê]ncia|transfere|boleto|deposit|me empresta", ignorarMaiusculas),
            peso = 3,
            motivo = "Pede dinheiro ou Pix",
        ),
        RegraGolpe(
            nome = "urgencia",
            padrao = Regex("\\burgente\\b|preciso agora|suspenso|fui bloqueado|hoje ainda", ignorarMaiusculas),
            peso = 2,
            motivo = "Pedido de urgência",
        ),
        RegraGolpe(
            nome = "premio_falso",
            padrao = Regex("\\bresgate\\b|pr[eê]mio|resgate agora|ganhou|promo[cç][aã]o", ignorarMaiusculas),
            peso = 2,
            motivo = "Solicitação de prêmio falso",
        ),
        RegraGolpe(
            nome = "atualizacao_suspeita",
            padrao = Regex("\\batualize seus dados\\b|confirme seus dados|informe a senha|realize o cadastro", ignorarMaiusculas),
            peso = 2,
            motivo = "Solicitação de troca de dados",
        ),
        RegraGolpe(
            nome = "link_suspeito",
            padrao = Regex("\\bhttps?://|www\\.|bit\\.ly|clique no link", ignorarMaiusculas),
            peso = 1,
            motivo = "Link suspeito",
        )
    )
}