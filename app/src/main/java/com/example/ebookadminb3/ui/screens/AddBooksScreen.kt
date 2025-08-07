package com.example.ebookadminb3.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.ebookadminb3.viewModel.MyViewModel
import kotlinx.coroutines.launch

@Composable
fun AddBooksScreen(
    viewModel: MyViewModel = hiltViewModel(),
    navController: NavController
) {

    val bookName = remember { mutableStateOf("") }
    val bookAuthor = remember { mutableStateOf("") }
    val bookCategory = remember { mutableStateOf("") }
    val bookImage = remember { mutableStateOf("") }
    val bookUrl = remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = bookName.value,
            onValueChange = {
                bookName.value = it
            },
            label = { Text("Book Name") },
            modifier = Modifier.fillMaxWidth()

        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = bookAuthor.value,
            onValueChange = {
                bookAuthor.value = it
            },
            label = { Text("Book Author") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = bookCategory.value,
            onValueChange = {
                bookCategory.value = it
            },
            label = { Text("Book Category") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = bookImage.value,
            onValueChange = {
                bookImage.value = it
            },
            label = { Text("Book Image") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = bookUrl.value,
            onValueChange = {
                bookUrl.value = it
            },
            label = { Text("Book Url") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))


        ElevatedButton(
            onClick = {
                if (bookName.value.isEmpty() || bookAuthor.value.isEmpty() || bookCategory.value.isEmpty() || bookImage.value.isEmpty() || bookUrl.value.isEmpty()) {
                    Toast.makeText(context, "Please fill all the fields", Toast.LENGTH_SHORT).show()
                } else {
                    scope.launch {
                        viewModel.addBooks(
                            bookName = bookName.value,
                            bookAuthor = bookAuthor.value,
                            bookCategory = bookCategory.value,
                            bookImage = bookImage.value,
                            bookUrl = bookUrl.value
                        ).collect { result ->
                            result.onSuccess {
                                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                            }
                            result.onFailure { error ->
                                Toast.makeText(
                                    context,
                                    "Error: ${error.message}",
                                    Toast.LENGTH_SHORT
                                )
                                    .show()
                            }

                        }

                    }
                    navController.popBackStack()
                }
            }
        ) {
            Text(text = "Add Book")
        }

    }
}