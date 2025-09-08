package org.example

fun main() {
    val supermercado = SupermercadoWeb()

    println("###### ESTOQUE ######")
    println("CÓDIGO\t\tNOME\t\tMARCA\t\t\tGÊNERO\t\tPREÇO\t\tVALIDADE\tVÁLIDO?")

    // todos os itens do estoque
    val itensNoEstoque = supermercado.estoque.getItens()

    // itera sobre a lista de itens e imprime as informações
    itensNoEstoque.forEach { item ->
        val produto = item.produto
        val valido = if (item.valido()) "sim" else "não"

        println("${item.codigo}\t\t${produto.nome}\t\t${produto.marca.nome}\t\t${produto.genero.nome}\t\tR$${produto.preco}\t\t${item.validade.toStringFormatada()}\t\t${valido}")
    }

    // imprime o total de itens no final
    println("\nTOTAL: ${supermercado.estoque.qtdItens()} itens")
}