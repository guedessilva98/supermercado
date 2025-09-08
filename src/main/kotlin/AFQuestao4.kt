package org.example

fun main() {
    val supermercado = SupermercadoWeb()
    val estoque = supermercado.estoque

    // mostrar o lucro total
    val itensNoEstoque = estoque.getItens()
    val lucroPotencial = itensNoEstoque.sumOf { it.produto.preco }

    println("Análise de Lucro e Prejuízo:")
    println("----------------------------")
    println("Estoque inicial:")
    println("- Total de itens: ${estoque.qtdItens()}")
    println("- Lucro potencial se todos os itens fossem vendidos: R$${String.format("%.2f", lucroPotencial)}\n")

    // prejuízo com itens vencidos e removê-los
    val itensVencidos = itensNoEstoque.filter { !it.valido() }
    val prejuizo = itensVencidos.sumOf { it.produto.preco }

    println("Removendo itens vencidos do estoque...")

    // remove os itens vencidos da lista principal do estoque
    itensVencidos.forEach { item ->
        estoque.saiItem(item)
    }

    // novo estado do estoque e o prejuízo
    val itensRestantes = estoque.getItens()

    println("\nEstoque após a remoção dos itens vencidos:")
    println("- Total de itens restantes: ${itensRestantes.size}")
    println("- Prejuízo com a perda de itens vencidos: R$${String.format("%.2f", prejuizo)}\n")

    // calcular e mostrar o lucro real
    val lucroReal = lucroPotencial - prejuizo

    println("----------------------------")
    println("Lucro real esperado: R$${String.format("%.2f", lucroReal)}")
}