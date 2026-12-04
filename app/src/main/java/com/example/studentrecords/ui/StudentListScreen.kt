package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student

@Composable
fun StudentListScreen(viewModel: StudentViewModel, onAddClick: () -> Unit, onStudentClick: (Int) -> Unit) {
    val students by viewModel.students.collectAsState()
    val searchText by viewModel.searchText.collectAsState()
    var studentToDelete by remember { mutableStateOf<Student?>(null) }

    StudentListContent(
        students = students,
        searchText = searchText,
        onSearchChange = { viewModel.searchText.value = it },
        onAddClick = onAddClick,
        onStudentClick = onStudentClick,
        onDeleteClick = { studentToDelete = it }
    )

    studentToDelete?.let { student ->
        DeleteConfirmDialog(
            studentName = student.name,
            onConfirm = {
                viewModel.deleteStudent(student)
                studentToDelete = null
            },
            onDismiss = { studentToDelete = null }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StudentListContent(
    students: List<Student>,
    searchText: String,
    onSearchChange: (String) -> Unit,
    onAddClick: () -> Unit,
    onStudentClick: (Int) -> Unit,
    onDeleteClick: (Student) -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Student Records") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Text("+", style = MaterialTheme.typography.headlineMedium)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = searchText,
                onValueChange = onSearchChange,
                label = { Text("Search name or course") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            if (students.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No records yet")
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(students, key = { it.id }) { student ->
                        Card(
                            onClick = { onStudentClick(student.id) },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(student.name, style = MaterialTheme.typography.titleMedium)
                                    Text("${student.course} - Year ${student.yearLevel}")
                                }
                                IconButton(onClick = { onDeleteClick(student) }) {
                                    Icon(
                                        painter = painterResource(android.R.drawable.ic_menu_delete),
                                        contentDescription = "Delete"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StudentListPreview() {
    MaterialTheme {
        StudentListContent(
            students = listOf(Student(1, "Ana Cruz", "BSIT", 2)),
            searchText = "",
            onSearchChange = {},
            onAddClick = {},
            onStudentClick = {},
            onDeleteClick = {}
        )
    }
}