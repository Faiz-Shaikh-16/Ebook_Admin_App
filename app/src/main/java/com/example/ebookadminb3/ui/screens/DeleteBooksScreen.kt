package com.example.ebookadminb3.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil3.compose.SubcomposeAsyncImage
import com.example.ebookadminb3.data.model.BookModelForDelete
import com.example.ebookadminb3.ui.nav.Routes
import com.example.ebookadminb3.viewModel.MyViewModel
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

@Composable
fun DeleteBooksScreen(viewModel: MyViewModel = hiltViewModel(), navController: NavController) {

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Routes.AddBooksScreen)
                },
                containerColor = Color.Yellow,
                modifier = Modifier.size(60.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(50.dp)
                )
            }
        }
    ) { innerPadding ->


        val bookListState = produceState<Result<List<BookModelForDelete>>?>(initialValue = null) {
            viewModel.getAllBooks().collect {
                value = it
            }
        }

        val context = LocalContext.current
        val scope = rememberCoroutineScope()
        when (val result = bookListState.value) {
            null -> {
                Text(text = "Loading...")
            }

            is Result -> {
                if (result.isSuccess) {
                    val books = result.getOrDefault(emptyList())
                    LazyColumn(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                        items(books) {
                            AllBooksCard(
                                id = it.id,
                                bookImage = it.bookImage,
                                bookName = it.bookName,
                                bookCategory = it.bookCategory,
                                bookAuthor = it.bookAuthor,
                                onDelete = {
                                    scope.launch {
                                        viewModel.deleteBook(id = it.id).collect {
                                            it.onSuccess {
                                                Toast.makeText(context, it, Toast.LENGTH_SHORT)
                                                    .show()
                                            }
                                            it.onFailure { error ->
                                                Toast.makeText(
                                                    context,
                                                    "Error: ${error.message}",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        }
                                    }
                                }
                            )
                        }
                    }
                } else {
                    Text(text = "Error loading books: ${result.exceptionOrNull()?.localizedMessage}")
                }
            }
        }
    }
}

@Composable
fun AllBooksCard(
    id: String = "",
    bookImage: String,
    bookName: String,
    bookCategory: String,
    bookAuthor: String,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(5.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
                .height(IntrinsicSize.Min)  // ensures Row height adapts to tallest child
            //here the image is tallest so it will be the height of the row
        ) {
            SubcomposeAsyncImage(
                model = bookImage,
                contentDescription = null,
                modifier = Modifier.size(150.dp),
                error = {
                    Icon(
                        imageVector = Icons.Default.Book,
                        contentDescription = null,
                        modifier = Modifier.size(150.dp)
                    )
                }
            )

            Column(
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxSize()
                    .weight(1f)
            ) {
                BoldLabelValue("Id", id)
                BoldLabelValue("Name", bookName)
                BoldLabelValue("Category", bookCategory)

                Spacer(modifier = Modifier.weight(1f)) // pushes content below it to the bottom
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("Author: ")
                        }
                        append(bookAuthor)
                    },
                    modifier = Modifier.align(Alignment.End)
                )

            }

            IconButton(
                onClick = {
                    onDelete()
                }
            ) {
                Icon(
                    imageVector =
                        Icons.Default.Delete,
                    contentDescription = null
                )
            }
        }
    }
}

@Composable
fun BoldLabelValue(label: String, value: String) {
    Text(
        text = buildAnnotatedString {
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("$label: ")
            }
            append(value)
        }
    )
}