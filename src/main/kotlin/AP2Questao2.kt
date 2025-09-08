package org.example

fun main() {
    val supermercado = SupermercadoWeb()
    val itensNoEstoque = supermercado.estoque.getItens()

    // os itens por gênero
    val itensAgrupadosPorGenero = itensNoEstoque.groupBy { it.produto.genero.nome }

    println("###### ESTOQUE POR GÊNERO ######")

    // itera sobre cada grupo de itens
    itensAgrupadosPorGenero.forEach { (nomeDoGenero, listaDeItens) ->
        println("\n--- GÊNERO: $nomeDoGenero ---")
        println("CÓDIGO\t\tNOME\t\tMARCA\t\tPREÇO\t\tVALIDADE\tVÁLIDO?")

        // itera sobre os itens dentro de cada grupo
        listaDeItens.forEach { item ->
            val produto = item.produto
            val valido = if (item.valido()) "sim" else "não"

            println("${item.codigo}\t\t${produto.nome}\t\t${produto.marca.nome}\t\tR$${produto.preco}\t\t${item.validade.toStringFormatada()}\t\t${valido}")
        }

        // imprime o total de itens para o gênero
        println("TOTAL GENERO: ${listaDeItens.size} itens.")
    }

    // imprime o total geral no final
    println("\nTOTAL: ${itensNoEstoque.size} itens.")
}