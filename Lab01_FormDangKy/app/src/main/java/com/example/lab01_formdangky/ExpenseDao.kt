package com.example.lab01_formdangky

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses ORDER BY id DESC")
    fun observeAll(): Flow<List<Expense>>

    @Insert
    fun insert(expense: Expense)

    @Delete
    fun delete(expense: Expense)
}