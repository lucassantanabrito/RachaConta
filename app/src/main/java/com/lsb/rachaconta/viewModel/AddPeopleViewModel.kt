package com.lsb.rachaconta.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.lsb.rachaconta.database.DatabaseHandler
import com.lsb.rachaconta.entity.People

class AddPeopleViewModel(application: Application) : AndroidViewModel(application) {
    private val banco = DatabaseHandler(application)

    fun cadastrar(name: String): Boolean {
        return banco.inserir(People(id = 0, name = name.trim()))
    }

    override fun onCleared() {
        banco.close()
    }
}
