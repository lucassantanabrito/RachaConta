package com.lsb.rachaconta.viewModel

import com.lsb.rachaconta.entity.Expense
import com.lsb.rachaconta.entity.People
import org.junit.Assert.assertEquals
import org.junit.Test

class RatearTest {
    private val maria = People(1, "Maria da Silva")
    private val jose = People(2, "José Pereira")
    private val pedro = People(3, "Pedro Lima")
    private val pessoas = listOf(maria, jose, pedro)

    private fun valores(despesas: List<Expense>) =
        ratear(pessoas, despesas).map { it.valueCents }

    @Test
    fun exemploDoEnunciado() {
        val despesas = listOf(
            Expense(1, 4500, shared = true, personId = null),
            Expense(2, 1500, shared = true, personId = null),
            Expense(3, 1000, shared = false, personId = jose.id)
        )

        assertEquals(listOf(2000L, 3000L, 2000L), valores(despesas))
    }

    @Test
    fun centavosQueSobramNaoSePerdem() {
        val despesas = listOf(Expense(1, 1000, shared = true, personId = null))

        assertEquals(listOf(334L, 333L, 333L), valores(despesas))
    }

    @Test
    fun semPessoasRetornaListaVazia() {
        val despesas = listOf(Expense(1, 1000, shared = true, personId = null))

        assertEquals(emptyList<Any>(), ratear(emptyList(), despesas))
    }
}
