package com.lsb.rachaconta.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.lsb.rachaconta.database.DatabaseHandler
import com.lsb.rachaconta.entity.Expense
import com.lsb.rachaconta.entity.People

class AddExpenseViewModel(application: Application) : AndroidViewModel(application) {
    private val banco = DatabaseHandler(application)

    val pessoas: List<People> = banco.listarPessoas()

    fun adicionar(valueCents: Long, shared: Boolean, person: People?): Boolean {
        return banco.inserir(
            Expense(
                id = 0,
                valueCents = valueCents,
                shared = shared,
                personId = if (shared) null else person?.id
            )
        )
    }

    override fun onCleared() {
        banco.close()
    }
}
