package org.example

fun main() {
    val spw = SupermercadoWeb()

    println("Total de itens no estoque: ${spw.estoque.qtdItens()}")
    println("------------------------------------")
    println("Itens de Leite:")
    spw.estoque.getItens(Leite()).forEach { item ->
        println("  - Código: ${item.codigo}, Produto: ${item.produto.nome}, Válido: ${item.valido()}")
    }
    println("------------------------------------")
    println("Itens de Achocolatado:")
    spw.estoque.getItens(Achocolatado()).forEach { item ->
        println("  - Código: ${item.codigo}, Produto: ${item.produto.nome}, Válido: ${item.valido()}")
    }
    println("------------------------------------")
    println("Itens de Presunto:")
    spw.estoque.getItens(Presunto()).forEach { item ->
        println("  - Código: ${item.codigo}, Produto: ${item.produto.nome}, Válido: ${item.valido()}")
    }
}