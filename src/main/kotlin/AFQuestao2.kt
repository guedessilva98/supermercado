package org.example

fun main() {
    val supermercado = SupermercadoWeb()

    println("Digite a data (DD/MM/AAAA) para buscar itens com validade anterior:")
    print("Dia: ")
    val dia = readLine()?.toIntOrNull() ?: 0
    print("Mês: ")
    val mes = readLine()?.toIntOrNull() ?: 0
    print("Ano: ")
    val ano = readLine()?.toIntOrNull() ?: 0

    // Criar objeto
    val dataDeBusca = Data(dia, mes, ano)

    val itensNoEstoque = supermercado.estoque.getItens()

    // Filtragem de itens
    val itensVencidosAntesDaData = itensNoEstoque.filter { item ->
        item.validade.antes(dataDeBusca)
    }

    // A lista 'x' do enunciado é a 'itensVencidosAntesDaData'
    val x = itensVencidosAntesDaData

    println("\n###### ITENS COM VALIDADE ANTERIOR A ${dataDeBusca.toStringFormatada()} ######")
    if (x.isNotEmpty()) {
        x.forEach { item ->
            val produto = item.produto
            val valido = if (item.valido()) "sim" else "não"

            println("- Código: ${item.codigo}, Nome: ${produto.nome}, Preço: R$${produto.preco}, Validade: ${item.validade.toStringFormatada()}, Válido?: $valido")
        }
    } else {
        println("Nenhum item encontrado com validade anterior a ${dataDeBusca.toStringFormatada()}.")
    }

    println("\nTOTAL: ${x.size} itens.")
}