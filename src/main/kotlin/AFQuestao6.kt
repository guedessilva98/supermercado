package org.example

fun main() {
    val spw = SupermercadoWeb()

    // itens válidos e inválidos do estoque
    val itensValidos = spw.estoque.getItens().filter { it.valido() }
    val itensInvalidos = spw.estoque.getItens().filter { !it.valido() }

    println("Separando itens válidos e inválidos em dois carrinhos...")

    // o carrinhoA com itens válidos
    itensValidos.forEach { item ->
        spw.carrinho.adicionaItem(item, spw.estoque)
    }

    // o carrinhoB com itens inválidos
    itensInvalidos.forEach { item ->
        spw.carrinhoB.adicionaItem(item, spw.estoque)
    }

    // mostrando o estado final
    println("\n###### ESTADO FINAL ######")
    println("\n--- ITENS NO ESTOQUE ---")
    println("Total: ${spw.estoque.qtdItens()} itens")
    if (spw.estoque.qtdItens() > 0) {
        spw.estoque.getItens().forEach { item ->
            val produto = item.produto
            println("- Código: ${item.codigo}, Nome: ${produto.nome}, Preço: R$${produto.preco}")
        }
    }

    println("\n--- ITENS NO CARRINHO A (VÁLIDOS) ---")
    println("Total: ${spw.carrinho.getItens().size} itens")
    if (spw.carrinho.getItens().isNotEmpty()) {
        spw.carrinho.getItens().forEach { item ->
            val produto = item.produto
            println("- Código: ${item.codigo}, Nome: ${produto.nome}, Preço: R$${produto.preco}")
        }
    }

    println("\n--- ITENS NO CARRINHO B (INVÁLIDOS) ---")
    println("Total: ${spw.carrinhoB.getItens().size} itens")
    if (spw.carrinhoB.getItens().isNotEmpty()) {
        spw.carrinhoB.getItens().forEach { item ->
            val produto = item.produto
            println("- Código: ${item.codigo}, Nome: ${produto.nome}, Preço: R$${produto.preco}")
        }
    }
}