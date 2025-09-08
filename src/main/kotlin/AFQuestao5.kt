package org.example

fun main() {
    val spw = SupermercadoWeb()

    // mostrar o estado inicial do estoque e carrinho
    println("###### ESTADO INICIAL ######")
    println("Estoque: ${spw.estoque.qtdItens()} itens.")
    println("Carrinho: ${spw.carrinho.getItens().size} itens.\n")

    // preencher o carrinho com 10 itens aleatórios
    val itensAleatorios = spw.estoque.getItens().shuffled().take(10)
    println("Adicionando 10 itens aleatórios ao carrinho...")

    // adicionar os itens ao carrinho
    itensAleatorios.forEach { item ->
        spw.carrinho.adicionaItem(item, spw.estoque)
    }

    // ,ostrar após adicionar os itens
    println("\n###### ESTADO APÓS ADICIONAR ITENS ######")
    println("Estoque: ${spw.estoque.qtdItens()} itens.")
    println("Carrinho: ${spw.carrinho.getItens().size} itens.\n")

    // colocar todos os itens do carrinho de volta no estoque
    println("Devolvendo todos os itens do carrinho para o estoque...")
    val itensNoCarrinho = spw.carrinho.getItens().toList() // Lista auxiliar

    itensNoCarrinho.forEach { item ->
        spw.carrinho.removeItem(item, spw.estoque)
    }

    // mostrar o estado final
    println("\n###### ESTADO FINAL ######")
    println("Estoque: ${spw.estoque.qtdItens()} itens.")
    println("Carrinho: ${spw.carrinho.getItens().size} itens.")
}