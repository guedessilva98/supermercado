package org.example

fun main() {
    val supermercado = SupermercadoWeb()
    val itensNoEstoque = supermercado.estoque.getItens()

    // itens por gênero
    val itensAgrupadosPorGenero = itensNoEstoque.groupBy { it.produto.genero.nome }

    println("###### PRODUTOS MAIS BARATOS POR GÊNERO ######\n")

    // encontrar o produto mais barato
    itensAgrupadosPorGenero.forEach { (nomeDoGenero, listaDeItens) ->
        // Encontra o item do produto com o menor preço
        val itemMaisBarato = listaDeItens.minByOrNull { it.produto.preco }

        if (itemMaisBarato != null) {
            val produtoMaisBarato = itemMaisBarato.produto
            println("Gênero: $nomeDoGenero")
            println("  Produto mais barato: ${produtoMaisBarato.nome}")
            println("  Preço: R$${produtoMaisBarato.preco}\n")
        }
    }
}