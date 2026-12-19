package com.lsb.rachaconta.viewModel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.lsb.rachaconta.database.DatabaseHandler
import com.lsb.rachaconta.entity.Expense
import com.lsb.rachaconta.entity.People
import com.lsb.rachaconta.entity.PersonShare

class SplitBillViewModel(application: Application) : AndroidViewModel(application) {
    private val banco = DatabaseHandler(application)

    var rateio by mutableStateOf(carregarRateio())
        private set

    fun novaConta() {
        banco.limparDados()
        rateio = carregarRateio()
    }

    private fun carregarRateio(): List<PersonShare> {
        return ratear(banco.listarPessoas(), banco.listarDespesas())
    }

    override fun onCleared() {
        banco.close()
    }
}

fun ratear(pessoas: List<People>, despesas: List<Expense>): List<PersonShare> {
    if (pessoas.isEmpty()) return emptyList()

    val totalCompartilhado = despesas.filter { it.shared }.sumOf { it.valueCents }
    val parte = totalCompartilhado / pessoas.size
    // Centavos que sobram da divisão: um a mais para cada uma das primeiras pessoas.
    val sobra = totalCompartilhado % pessoas.size

    return pessoas.mapIndexed { index, pessoa ->
        val especificas = despesas
            .filter { !it.shared && it.personId == pessoa.id }
            .sumOf { it.valueCents }
        val centavoExtra = if (index < sobra) 1 else 0

        PersonShare(pessoa, parte + centavoExtra + especificas)
    }
}
