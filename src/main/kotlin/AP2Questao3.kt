package org.example

fun main() {
    val supermercado = SupermercadoWeb()
    val itensNoEstoque = supermercado.estoque.getItens()

    // apenas os itens válidos
    val itensValidos = itensNoEstoque.filter { it.valido() }

    // itens válidos por gênero e depois por marca
    val agrupamento = itensValidos.groupBy { it.produto.genero.nome }

    println("###### ESTOQUE POR GÊNERO E MARCA ######")

    // itera sobre o agrupamento de Gêneros
    agrupamento.forEach { (nomeDoGenero, itensDoGenero) ->
        println("\n--- GÊNERO: $nomeDoGenero ---")

        // itens do gênero por marca
        val agrupamentoPorMarca = itensDoGenero.groupBy { it.produto.marca.nome }

        // itera sobre o agrupamento de Marcas dentro do Gênero
        agrupamentoPorMarca.forEach { (nomeDaMarca, itensDaMarca) ->
            println("\n--- MARCA: $nomeDaMarca ---")
            println("CÓDIGO\t\tNOME\t\tPREÇO\t\tVALIDADE\tVÁLIDO?")

            // itera sobre os itens da marca
            itensDaMarca.forEach { item ->
                val produto = item.produto
                val valido = if (item.valido()) "sim" else "não"

                println("${item.codigo}\t\t${produto.nome}\t\tR$${produto.preco}\t\t${item.validade.toStringFormatada()}\t\t${valido}")
            }
        }
    }

    // imprime o total de itens válidos
    println("\nTOTAL: ${itensValidos.size} itens.")
}