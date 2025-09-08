package org.example

class Estoque {
    private val itens: MutableList<ItemProduto> = mutableListOf()

    fun entraItem(item: ItemProduto) {
        itens.add(item)
    }

    fun saiItem(item: ItemProduto): ItemProduto? {
        if (itens.remove(item)) {
            return item
        }
        return null // Retorna null se o item não for encontrado
    }

    fun getItens(): List<ItemProduto> {
        return itens.toList()
    }

    fun getItens(marca: Marca): List<ItemProduto> {
        return itens.filter { it.produto.marca == marca }
    }

    fun getItens(produto: Produto): List<ItemProduto> {
        return itens.filter { it.produto == produto }
    }

    fun getItens(genero: Genero): List<ItemProduto> {
        return itens.filter { it.produto.genero.javaClass == genero.javaClass }
    }

    fun qtdItens(): Int {
        return itens.size
    }
}