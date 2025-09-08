package org.example

fun main() {
    val supermercado = SupermercadoWeb()

    // solicitar a entrada do usuário
    println("Digite o nome da marca para buscar itens válidos:")
    val nomeMarca = readLine() ?: ""

    // procurar a marca na lista do supermercado
    val marcaEncontrada = supermercado.getMarcas().find { it.nome.equals(nomeMarca, ignoreCase = true) }

    if (marcaEncontrada != null) {
        // obter e filtrar os itens válidos da marca
        val itensDaMarca = supermercado.estoque.getItens(marcaEncontrada)
        val itensValidosDaMarca = itensDaMarca.filter { it.valido() }

        println("\n###### ITENS VÁLIDOS DA MARCA '$nomeMarca' ######")

        if (itensValidosDaMarca.isNotEmpty()) {
            itensValidosDaMarca.forEach { item ->
                val produto = item.produto
                val valido = if (item.valido()) "sim" else "não"

                println("- Código: ${item.codigo}, Nome: ${produto.nome}, Preço: R$${produto.preco}, Validade: ${item.validade.toStringFormatada()}, Válido?: $valido")
            }
            println("\nTOTAL DE ITENS ENCONTRADOS: ${itensValidosDaMarca.size}")
        } else {
            println("Nenhum item válido encontrado para a marca '$nomeMarca'.")
        }
    } else {
        println("Marca '$nomeMarca' não encontrada.")
    }
}

