package org.example

fun main() {
    val supermercado = SupermercadoWeb()

    // selecionar os itens com código ímpar e adicioná-los ao carrinho
    val itensParaRemover = supermercado.estoque.getItens().filter { it.codigo % 2L != 0L }

    println("Movendo itens com código ímpar para o carrinho...")

    itensParaRemover.forEach { item ->
        supermercado.carrinho.adicionaItem(item, supermercado.estoque)
    }

    // mostrar os itens no carrinho
    println("\n###### ITENS NO CARRINHO ######")
    val itensNoCarrinho = supermercado.carrinho.getItens()

    itensNoCarrinho.forEach { item ->
        val produto = item.produto
        println("- Código: ${item.codigo}, Nome: ${produto.nome}, Preço: R$${produto.preco}")
    }

    println("\nTOTAL NO CARRINHO: ${itensNoCarrinho.size} itens")
    println("VALOR TOTAL A PAGAR: R$${supermercado.carrinho.totalAPagar()}")

    // mostrar os itens restantes no estoque
    println("\n###### ITENS RESTANTES NO ESTOQUE ######")
    val itensRestantesEstoque = supermercado.estoque.getItens()

    itensRestantesEstoque.forEach { item ->
        val produto = item.produto
        println("- Código: ${item.codigo}, Nome: ${produto.nome}, Preço: R$${produto.preco}")
    }

    println("\nTOTAL NO ESTOQUE: ${itensRestantesEstoque.size} itens")
}