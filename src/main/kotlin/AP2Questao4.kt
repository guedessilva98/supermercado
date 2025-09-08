package org.example

fun main() {
    val supermercado = SupermercadoWeb()
    val itensNoEstoque = supermercado.estoque.getItens()

    // Contar itens válidos
    val itensValidos = itensNoEstoque.filter { it.valido() }
    val totalValidos = itensValidos.size

    // Contar itens vencidos
    val itensVencidos = itensNoEstoque.filter { !it.valido() }
    val totalVencidos = itensVencidos.size

    // Somar e verificar
    val somaTotais = totalValidos + totalVencidos
    val totalGeralEstoque = supermercado.estoque.qtdItens()
    val verificacao = (somaTotais == totalGeralEstoque)

    // apenas para aparecer verdadeiro e não true
    val resultadoVerificacao = if (verificacao) "verdadeiro" else "falso"

    println("Análise do Estoque:")
    println("- Total de itens válidos: $totalValidos")
    println("- Total de itens vencidos: $totalVencidos")
    println("- Soma dos totais (válidos + vencidos): $somaTotais")
    println("- Total de itens no estoque (obtido diretamente): $totalGeralEstoque")
    println("A soma dos itens válidos e vencidos é igual ao total do estoque? $resultadoVerificacao")
}