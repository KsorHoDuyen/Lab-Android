package com.example.lab01_formdangky

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CourseViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<CourseUiState>(CourseUiState.Loading)
    val uiState: StateFlow<CourseUiState> = _uiState.asStateFlow()

    private var loadCount = 0

    init {
        load()
    }

    fun load() {
        val attempt = loadCount
        loadCount++
        viewModelScope.launch {
            _uiState.value = CourseUiState.Loading
            delay(1200)
            _uiState.value = if (attempt % 2 == 0) {
                CourseUiState.Success(
                    listOf(
                        Course(1, "Lập trình Android - Kotlin", "Thực hành ViewModel & StateFlow (Lab 6)"),
                        Course(2, "Lập trình Web với React", "Dựng giao diện Component & State management"),
                        Course(3, "Cơ sở dữ liệu SQL", "Truy vấn và quản lý cơ sở dữ liệu")
                    )
                )
            } else {
                CourseUiState.Error("Không tải được dữ liệu. Thử lại!")
            }
        }
    }
}