package org.example

import kotlin.random.Random

fun main() {
    val supermercado = SupermercadoWeb()

    // obter apenas os itens válidos do estoque
    val itensValidos = supermercado.estoque.getItens().filter { it.valido() }

    // embaralha a lista de itens válidos para uma seleção aleatória
    val itensEmbaralhados = itensValidos.shuffled()

    // seleciona um número aleatório de itens
    val quantidadeAleatoria = if (itensEmbaralhados.isNotEmpty()) Random.nextInt(1, itensEmbaralhados.size + 1) else 0

    // seleciona os itens que serão movidos para o carrinho
    val itensParaCarrinho = itensEmbaralhados.take(quantidadeAleatoria)

    println("Movendo $quantidadeAleatoria itens válidos aleatoriamente para o carrinho...")

    // adiciona os itens selecionados ao carrinho
    itensParaCarrinho.forEach { item ->
        supermercado.carrinho.adicionaItem(item, supermercado.estoque)
    }

    // mostrar os itens no carrinho
    println("\n###### ITENS NO CARRINHO ######")
    val itensNoCarrinho = supermercado.carrinho.getItens()

    if (itensNoCarrinho.isNotEmpty()) {
        itensNoCarrinho.forEach { item ->
            val produto = item.produto
            println("- Código: ${item.codigo}, Nome: ${produto.nome}, Preço: R$${produto.preco}")
        }
        println("\nTOTAL NO CARRINHO: ${itensNoCarrinho.size} itens")
    } else {
        println("O carrinho está vazio.")
    }

    // mostrar os itens restantes no estoque
    println("\n###### ITENS RESTANTES NO ESTOQUE ######")
    val itensRestantesEstoque = supermercado.estoque.getItens()

    if (itensRestantesEstoque.isNotEmpty()) {
        itensRestantesEstoque.forEach { item ->
            val produto = item.produto
            println("- Código: ${item.codigo}, Nome: ${produto.nome}, Preço: R$${produto.preco}")
        }
        println("\nTOTAL NO ESTOQUE: ${itensRestantesEstoque.size} itens")
    } else {
        println("O estoque está vazio.")
    }
}