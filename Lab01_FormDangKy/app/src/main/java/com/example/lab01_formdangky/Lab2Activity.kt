package com.example.lab01_formdangky

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Student(
    val id: Int,
    val name: String,
    val major: String,
    val email: String = "sv@example.com",
    val phone: String = "0123 456 789",
    val isNew: Boolean = false
)

class Lab2Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val newUserName = intent.getStringExtra(Lab1Activity.EXTRA_USER_NAME)
        val newUserEmail = intent.getStringExtra(Lab1Activity.EXTRA_USER_EMAIL)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    StudentListScreen(newUserName = newUserName, newUserEmail = newUserEmail)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentListScreen(newUserName: String?, newUserEmail: String?) {
    val context = LocalContext.current

    val studentList = remember {
        val list = mutableListOf(
            Student(1, "Nguyễn Văn An", "Công nghệ thông tin", "an.nguyen@example.com", "0123 456 789"),
            Student(2, "Trần Thị Bích", "Công nghệ thông tin", "bich.tran@example.com", "0987 654 321"),
            Student(3, "Lê Hoàng Minh", "Công nghệ thông tin", "minh.le@example.com", "0912 345 678"),
            Student(4, "Phạm Văn Nam", "An toàn thông tin", "nam.pham@example.com", "0933 111 222")
        )
        if (!newUserName.isNullOrBlank()) {
            val email = if (!newUserEmail.isNullOrBlank()) newUserEmail else "new.user@example.com"
            list.add(0, Student(0, newUserName, "Công nghệ thông tin", email, "0999 888 777", isNew = true))
        }
        list
    }

    var searchQuery by remember { mutableStateOf("") }
    var showMenu by remember { mutableStateOf(false) }

    val filteredStudents = studentList.filter {
        it.name.contains(searchQuery, ignoreCase = true)
    }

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
                                text = { Text("Form Đăng ký (Lab 1)") },
                                onClick = {
                                    showMenu = false
                                    val intent = Intent(context, Lab1Activity::class.java)
                                    context.startActivity(intent)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Theme và Dark Mode (Lab 4)") },
                                onClick = {
                                    showMenu = false
                                    val intent = Intent(context, Lab4ThemeActivity::class.java)
                                    context.startActivity(intent)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Intent List - Detail (Lab 3)") },
                                onClick = {
                                    showMenu = false
                                    val intent = Intent(context, Lab3Activity::class.java)
                                    context.startActivity(intent)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Quản lý UI State (Lab 5)") },
                                onClick = {
                                    showMenu = false
                                    val intent = Intent(context, Lab5Activity::class.java)
                                    context.startActivity(intent)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("ViewModel & StateFlow (Lab 6)") },
                                onClick = {
                                    showMenu = false
                                    val intent = Intent(context, Lab6CourseActivity::class.java)
                                    context.startActivity(intent)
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
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { Toast.makeText(context, "Thêm sinh viên mới", Toast.LENGTH_SHORT).show() },
                containerColor = Color(0xFF00796B)
            ) {
                Text("+", fontSize = 24.sp, color = Color.White)
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Tìm kiếm theo tên...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                singleLine = true
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredStudents, key = { it.id }) { student ->
                    StudentCard(student = student) { clickedStudent ->
                        Toast.makeText(context, "Xem chi tiết: ${clickedStudent.name}", Toast.LENGTH_SHORT).show()

                        val intent = Intent(context, Lab3DetailActivity::class.java).apply {
                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_ID, clickedStudent.id)
                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_NAME, clickedStudent.name)
                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_MAJOR, clickedStudent.major)
                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_EMAIL, clickedStudent.email)
                            putExtra(Lab3DetailActivity.EXTRA_STUDENT_PHONE, clickedStudent.phone)
                        }
                        context.startActivity(intent)
                    }
                }
            }
        }
    }
}

@Composable
fun StudentCard(student: Student, onDetailClick: (Student) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF00796B)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = student.name.firstOrNull()?.toString()?.uppercase() ?: "S",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = student.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = student.major,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            OutlinedButton(
                onClick = { onDetailClick(student) }
            ) {
                Text("Xem chi tiết", fontSize = 12.sp)
            }
        }
    }
}