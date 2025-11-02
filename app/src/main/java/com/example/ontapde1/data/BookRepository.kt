package com.example.ontapde1.data

import androidx.lifecycle.LiveData

class BookRepository(
    private val bookDao: BookDao
) {
    suspend fun selectAll(): List<Book> {
        return bookDao.selectAll()
    }

    suspend fun insert(book: Book) {
        bookDao.insert(book)
    }

    suspend fun update(book: Book) {
        bookDao.update(book)
    }

    suspend fun delete(book: Book) {
        bookDao.delete(book)
    }
}