package org.example

import java.time.LocalDate

class Data(
    var dia: Int,
    var mes: Int,
    var ano: Int
)
    {
    init {
    }

    fun setData(dia: Int, mes: Int, ano: Int) {
        this.dia = dia
        this.mes = mes
        this.ano = ano
    }

    fun toStringFormatada(): String {
        return "$dia/$mes/$ano"
    }

    fun antes(outraData: Data): Boolean {
        val thisLocalDate = LocalDate.of(this.ano, this.mes, this.dia)
        val outraLocalDate = LocalDate.of(outraData.ano, outraData.mes, outraData.dia)
        return thisLocalDate.isBefore(outraLocalDate)
    }

    fun depois(outraData: Data): Boolean {
        val thisLocalDate = LocalDate.of(this.ano, this.mes, this.dia)
        val outraLocalDate = LocalDate.of(outraData.ano, outraData.mes, outraData.dia)
        return thisLocalDate.isAfter(outraLocalDate)
    }

    fun igual(outraData: Data): Boolean {
        return this.dia == outraData.dia &&
                this.mes == outraData.mes &&
                this.ano == outraData.ano
    }

    companion object {
        fun dataHoje(): Data {
            val hoje = LocalDate.now()
            return Data(hoje.dayOfMonth, hoje.monthValue, hoje.year)
        }
    }
}