package com.example.lab01_formdangky

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExpenseViewModel(private val dao: ExpenseDao) : ViewModel() {
    val expenses = dao.observeAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    fun add(title: String, amountText: String, note: String) {
        val amount = amountText.toDoubleOrNull() ?: return
        if (title.trim().isEmpty() || amount <= 0.0) return
        viewModelScope.launch(Dispatchers.IO) {
            dao.insert(Expense(title = title.trim(), amount = amount, note = note.trim()))
        }
    }

    fun remove(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.delete(expense)
        }
    }

    @Suppress("UNCHECKED_CAST")
    class Factory(private val dao: ExpenseDao) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            ExpenseViewModel(dao) as T
    }
}