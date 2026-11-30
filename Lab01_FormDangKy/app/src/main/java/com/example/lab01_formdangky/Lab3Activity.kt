package com.example.lab01_formdangky

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Lab3Student(
    val id: Int,
    val name: String,
    val major: String,
    val email: String,
    val phone: String
)

class Lab3Activity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val studentList = listOf(
            Lab3Student(1, "Nguyễn Văn An", "Công nghệ thông tin", "an.nguyen@example.com", "0123 456 789"),
            Lab3Student(2, "Trần Thị Bích", "Kế toán", "bich.tran@example.com", "0987 654 321"),
            Lab3Student(3, "Lê Hoàng Nam", "Quản trị kinh doanh", "nam.le@example.com", "0912 345 678")
        )

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var showMenu by remember { mutableStateOf(false) }

                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = { Text("Danh sách sinh viên", color = Color.White) },
                                navigationIcon = {
                                    Box {
                                        IconButton(onClick = { showMenu = true }) {
                                            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                                        }
                                        DropdownMenu(
                                            expanded = showMenu,
                                            onDismissRequest = { showMenu = false }
                                        ) {
                                            DropdownMenuItem(
                                                text = { Text("Theme và Dark Mode") },
                                                onClick = {
                                                    showMenu = false
                                                    val intent = Intent(this@Lab3Activity, Lab4ThemeActivity::class.java)
                                                    startActivity(intent)
                                                }
                                            )
                                            DropdownMenuItem(
                                                text = { Text("Quản lý UI State (Lab 5)") },
                                                onClick = {
                                                    showMenu = false
                                                    val intent = Intent(this@Lab3Activity, Lab5Activity::class.java)
                                                    startActivity(intent)
                                                }
                                            )
                                        }
                                    }
                                },
                                actions = {
                                    IconButton(onClick = { /* Tìm kiếm */ }) {
                                        Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                                    }
                                },
                                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF00796B))
                            )
                        }
                    ) { paddingValues ->
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(paddingValues)
                                .padding(16.dp)
                        ) {
                            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(studentList) { student ->
                                    StudentItemCard(student = student, onClick = {
                                        val intent = Intent(this@Lab3Activity, Lab3DetailActivity::class.java).apply {
                                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_ID, student.id)
                                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_NAME, student.name)
                                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_MAJOR, student.major)
                                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_EMAIL, student.email)
                                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_PHONE, student.phone)
                                        }
                                        startActivity(intent)
                                    })
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StudentItemCard(student: Lab3Student, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = student.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(text = student.major, fontSize = 14.sp, color = MaterialTheme.colorScheme.secondary)
        }
    }
}