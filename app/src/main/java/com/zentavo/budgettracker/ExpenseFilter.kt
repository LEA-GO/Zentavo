package com.zentavo.budgettracker

data class ExpenseFilter(
    val keyword: String = "",
    val category: String? = null,
    val startDate: String? = null,
    val endDate: String? = null
)