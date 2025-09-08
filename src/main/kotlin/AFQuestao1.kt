package org.example

import java.util.Locale

fun main() {
    val supermercado = SupermercadoWeb()

    println("Digite o nome de um gênero (Leite, Presunto, Achocolatado):")
    val nomeGenero = readLine()?.lowercase(Locale.getDefault())

    var genero: Genero? = null

    // Instancia
    when (nomeGenero) {
        "leite" -> genero = Leite()
        "presunto" -> genero = Presunto()
        "achocolatado" -> genero = Achocolatado()
        else -> println("Gênero não encontrado.")
    }

    if (genero != null) {
        val itensEncontrados = supermercado.estoque.getItens(genero)

        println("\n###### ESTOQUE ######")
        println("CÓDIGO\t\tNOME\t\tGÊNERO\t\tMARCA\t\tPREÇO\t\tVALIDADE\tVÁLIDO?")

        itensEncontrados.forEach { item ->
            val produto = item.produto
            val valido = if (item.valido()) "sim" else "não"

            println("${item.codigo}\t\t${produto.nome}\t\t${produto.genero.nome}\t\t${produto.marca.nome}\t\tR$${produto.preco}\t\t${item.validade.toStringFormatada()}\t\t${valido}")
        }

        println("\nTOTAL: ${itensEncontrados.size} itens.")
    }
}