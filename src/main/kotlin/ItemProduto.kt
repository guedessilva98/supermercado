package org.example

import java.time.LocalDate

class ItemProduto(
    val codigo: Long,
    val produto: Produto,
    val validade: Data
) {
    fun valido(): Boolean {
        val dataDeHoje = Data.dataHoje()
        return this.validade.depois(dataDeHoje)
    }
}