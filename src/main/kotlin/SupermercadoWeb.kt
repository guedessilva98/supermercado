package org.example

import kotlin.random.Random
import java.time.LocalDate

class SupermercadoWeb {

    val estoque = Estoque()
    val carrinho = Carrinho()
    val carrinhoB = Carrinho()

    private val marcas: MutableList<Marca> = mutableListOf()
    private val generos: MutableList<Genero> = mutableListOf()
    private val produtos: MutableList<Produto> = mutableListOf()

    init {
        iniciaSupermercado()
    }

    fun getMarcas(): List<Marca> {
        return marcas.toList()
    }

    fun getProdutos(): List<Produto> {
        return produtos.toList()
    }

    fun getGeneros(): List<Genero> {
        return generos.toList()
    }

    private fun iniciaSupermercado() {
        // 1. Criar Marcas
        val marcaNestle = Marca("Nestlé")
        val marcaItambe = Marca("Itambé")
        val marcaDuleite = Marca("Duleite")
        val marcaABF = Marca("ABF")
        val marcaPepsico = Marca("Pepsico do Brasil")
        val marcaBretzke = Marca("Bretzke")
        val marcaPerdigao = Marca("Perdigão")
        val marcaSadia = Marca("Sadia")
        val marcaOutra = Marca("Outra")

        marcas.addAll(listOf(marcaNestle, marcaItambe, marcaDuleite, marcaABF, marcaPepsico, marcaBretzke, marcaPerdigao, marcaSadia, marcaOutra))

        // 2. Criar Gêneros
        val generoLeite = Leite()
        val generoAchocolatado = Achocolatado()
        val generoPresunto = Presunto()

        generos.addAll(listOf(generoLeite, generoAchocolatado, generoPresunto))

        // 3. Criar Produtos com todas as marcas e gêneros
        val produtoLeiteNinho = Produto(1, "Ninho", 10.50, marcaNestle, generoLeite)
        val produtoFarinhaLactea = Produto(2, "Farinha Láctea", 9.50, marcaNestle, generoLeite)
        val produtoLeiteItambe = Produto(3, "Leite em Pó Itambé", 8.90, marcaItambe, generoLeite)
        val produtoLeiteCaixaDuleite = Produto(4, "Leite em Caixa", 5.99, marcaDuleite, generoLeite)
        val produtoNescau = Produto(5, "Nescau", 9.80, marcaNestle, generoAchocolatado)
        val produtoOvomaltine = Produto(6, "Ovomaltine", 12.00, marcaABF, generoAchocolatado)
        val produtoToddy = Produto(7, "Toddy", 7.50, marcaPepsico, generoAchocolatado)
        val produtoMuky = Produto(8, "Muky", 6.80, marcaBretzke, generoAchocolatado)
        val produtoPresuntoPerdigao = Produto(9, "Presunto", 15.00, marcaPerdigao, generoPresunto)
        val produtoPresuntoSadia = Produto(10, "Salsichon", 14.50, marcaSadia, generoPresunto)
        val produtoPresuntoOutra = Produto(11, "Delicia", 13.00, marcaOutra, generoPresunto)

        produtos.addAll(listOf(produtoLeiteNinho, produtoFarinhaLactea, produtoLeiteItambe, produtoLeiteCaixaDuleite, produtoNescau, produtoOvomaltine, produtoToddy, produtoMuky, produtoPresuntoPerdigao, produtoPresuntoSadia, produtoPresuntoOutra))

        // 4. Criar e adicionar 100 itens ao estoque
        val totalItens = 100
        val totalValidos = (totalItens * 0.70).toInt()
        val totalVencidos = totalItens - totalValidos

        val produtosDisponiveis = produtos.shuffled()

        // Criar e adicionar os itens válidos
        for (i in 0 until totalValidos) {
            val produtoAleatorio = produtosDisponiveis[i % produtosDisponiveis.size]
            val validade = Data(25, 10, 2026) // Uma data no futuro
            val item = ItemProduto(i.toLong(), produtoAleatorio, validade)
            estoque.entraItem(item)
        }

        // Criar e adicionar os itens vencidos
        for (i in 0 until totalVencidos) {
            val produtoAleatorio = produtosDisponiveis[i % produtosDisponiveis.size]
            val validade = Data(15, 5, 2023) // Uma data no passado
            val item = ItemProduto((i + totalValidos).toLong(), produtoAleatorio, validade)
            estoque.entraItem(item)
        }
    }
}