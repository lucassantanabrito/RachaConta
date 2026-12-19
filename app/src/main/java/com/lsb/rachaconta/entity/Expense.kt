package com.lsb.rachaconta.entity

data class Expense(
    val id: Int,
    val valueCents: Long,
    val shared: Boolean,
    val personId: Int?
)
