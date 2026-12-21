package br.com.appantigolpes.analise

data class RegraGolpe(
    val nome:String,
    val padrao: Regex,
    val peso: Int,
    val motivo: String)
