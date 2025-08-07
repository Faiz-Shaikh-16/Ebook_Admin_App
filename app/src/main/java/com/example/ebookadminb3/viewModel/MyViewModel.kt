package com.example.ebookadminb3.viewModel

import androidx.lifecycle.ViewModel
import com.example.ebookadminb3.data.model.BookModel
import com.example.ebookadminb3.data.model.BookModelForDelete
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

@HiltViewModel
class MyViewModel @Inject constructor(
    private val firebaseDatabase: FirebaseDatabase
) : ViewModel()  {

    fun addBooks(
        bookName: String,
        bookAuthor: String,
        bookCategory: String,
        bookImage: String,
        bookUrl: String
    ): Flow<Result<String>> = callbackFlow {
        val addBook = BookModel(bookName, bookAuthor, bookCategory, bookImage, bookUrl)

        // Push data to Firebase
        firebaseDatabase.getReference("Books").push().setValue(addBook)
            .addOnSuccessListener {
                trySend(Result.success("Book added successfully"))
                close() // Close the flow after emitting
            }
            .addOnFailureListener { error ->
                trySend(Result.failure(error))
                close()
            }

        // Await close to handle flow cancellation properly
        awaitClose {
            close()
        }
    }

    fun getAllBooks(): Flow<Result<List<BookModelForDelete>>> = callbackFlow {
        val postListener = object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                val items = dataSnapshot.children.mapNotNull { snapshot ->
                    val book = snapshot.getValue(BookModelForDelete::class.java)
                    book?.copy(id = snapshot.key ?: "")
                }
                trySend(Result.success(items))
            }

            override fun onCancelled(databaseError: DatabaseError) {
                trySend(Result.failure(databaseError.toException()))
            }
        }
        firebaseDatabase.reference.child("Books").addValueEventListener(postListener)

        awaitClose {
            close()
        }
    }

    fun deleteBook(id: String): Flow<Result<String>> = callbackFlow {
        firebaseDatabase.getReference("Books").child(id).removeValue()
            .addOnSuccessListener {
                trySend(Result.success("Book deleted successfully"))
                close()
            }
            .addOnFailureListener { error ->
                trySend(Result.failure(error))
                close()
            }
        awaitClose {
            close()
        }
    }

}