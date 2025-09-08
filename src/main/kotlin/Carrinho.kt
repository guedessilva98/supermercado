package org.example

class Carrinho {
    private val itens: MutableList<ItemProduto> = mutableListOf()

    fun adicionaItem(item: ItemProduto, estoque: Estoque) {
        val itemRemovido = estoque.saiItem(item)
        if (itemRemovido != null) {
            itens.add(itemRemovido)
        }
    }

    fun removeItem(item: ItemProduto, estoque: Estoque) {
        if (itens.remove(item)) {
            estoque.entraItem(item)
        }
    }

    fun totalAPagar(): Double {
        return itens.sumOf { it.produto.preco.toDouble() }
    }

    fun getItens(): List<ItemProduto> {
        return itens.toList()
    }
}