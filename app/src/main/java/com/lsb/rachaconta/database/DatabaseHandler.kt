package com.lsb.rachaconta.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.lsb.rachaconta.entity.Expense
import com.lsb.rachaconta.entity.People

class DatabaseHandler(context: Context): SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object {
        private const val ID = 0
        private const val NOME = 1
        private const val DATABASE_NAME = "banco.db"
        private const val TABLE_PEOPLE = "people"
        private const val TABLE_EXPENSES = "expenses"
        private const val DATABASE_VERSION = 1
    }

    override fun onConfigure(banco: SQLiteDatabase?) {
        banco?.setForeignKeyConstraintsEnabled(true)
    }

    override fun onCreate(banco: SQLiteDatabase?) {
        banco?.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TABLE_PEOPLE (
                _id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL
            )
            """.trimIndent()
        )

        banco?.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TABLE_EXPENSES (
                _id INTEGER PRIMARY KEY AUTOINCREMENT,
                valor_centavos INTEGER NOT NULL,
                compartilhada INTEGER NOT NULL DEFAULT 0,
                pessoa_id INTEGER,
                FOREIGN KEY (pessoa_id) REFERENCES $TABLE_PEOPLE(_id)
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(
        banco: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        banco?.execSQL("DROP TABLE IF EXISTS $TABLE_EXPENSES")
        banco?.execSQL("DROP TABLE IF EXISTS $TABLE_PEOPLE")
        this.onCreate(banco)
    }

    fun inserir(people: People): Boolean {
        val banco: SQLiteDatabase = this.writableDatabase

        val registro = ContentValues()
        registro.put("nome", people.name)

        return banco.insert(TABLE_PEOPLE, null, registro) != -1L
    }

    fun listarPessoas(): List<People> {
        val pessoas = mutableListOf<People>()

        this.readableDatabase.query(
            TABLE_PEOPLE, arrayOf("_id", "nome"), null, null, null, null, "nome"
        ).use { cursor ->
            while (cursor.moveToNext()) {
                pessoas.add(People(cursor.getInt(ID), cursor.getString(NOME)))
            }
        }

        return pessoas
    }

    fun inserir(expense: Expense): Boolean {
        val banco: SQLiteDatabase = this.writableDatabase

        val registro = ContentValues()
        registro.put("valor_centavos", expense.valueCents)
        registro.put("compartilhada", if (expense.shared) 1 else 0)
        registro.put("pessoa_id", expense.personId)

        return banco.insert(TABLE_EXPENSES, null, registro) != -1L
    }
}
