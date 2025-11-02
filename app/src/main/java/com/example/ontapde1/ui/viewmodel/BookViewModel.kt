package com.example.ontapde1.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ontapde1.R
import com.example.ontapde1.data.Book
import com.example.ontapde1.data.BookRepository
import kotlinx.coroutines.launch

class BookViewModel(
    private val bookRepository: BookRepository
): ViewModel() {

    private var _allBook = MutableLiveData<List<Book>>()
    val allBook: LiveData<List<Book>> = _allBook

    private var _toastMessage = MutableLiveData<String?>()
    val toastMessage: LiveData<String?> = _toastMessage

    fun addBook(title: String, author: String, description: String, priceStr: String): Boolean {
        if (title.isBlank()) {
            _toastMessage.value = "Tên sách không được để trống"
            return false
        }

        if (author.isBlank()) {
            _toastMessage.value = "Tác giả không được để trống"
            return false
        }

        if (priceStr.isBlank()) {
            _toastMessage.value = "Giá sách không được để trống"
            return false
        }

        val price = priceStr.toFloatOrNull()

        if (price == null) {
            _toastMessage.value = "Giá sách không hợp lệ"
            return false
        }

        val book = Book(
            title = title,
            author = author,
            description = description,
            price = price,
            picture = R.drawable.ic_launcher_background,
            favourite = false,
        )

        viewModelScope.launch {
            try {
                bookRepository.insert(book)
                _toastMessage.value = "Thêm thành công"
            } catch(e: Exception) {
                _toastMessage.value = "Thêm thất bại"
                print(e)
            }
        }

        return true
    }

    fun getAll() {
        viewModelScope.launch {
            _allBook.value = bookRepository.selectAll()
        }
    }
}