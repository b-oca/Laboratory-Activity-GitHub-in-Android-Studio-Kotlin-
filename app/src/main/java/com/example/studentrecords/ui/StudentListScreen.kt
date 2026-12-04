package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentListScreen(viewModel: StudentViewModel, onAddClick: () -> Unit, onStudentClick: (Int) -> Unit) {
    val students by viewModel.students.collectAsState()
    val searchText by viewModel.searchText.collectAsState()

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
                onValueChange = { viewModel.searchText.value = it },
                label = { Text("Search name or course") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(students, key = { it.id }) { student ->
                    Card(
                        onClick = { onStudentClick(student.id) },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(student.name, style = MaterialTheme.typography.titleMedium)
                            Text("${student.course} - Year ${student.yearLevel}")
                        }
                    }
                }
            }
        }
    }
}