package com.example.ontapde1.ui.view

import android.os.Bundle
import android.util.Log
import android.widget.Adapter
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ontapde1.R
import com.example.ontapde1.data.BookApdapter
import com.example.ontapde1.data.BookDatabase
import com.example.ontapde1.data.BookRepository
import com.example.ontapde1.databinding.ActivityBookListBinding
import com.example.ontapde1.ui.viewmodel.BookViewModel

class BookListActivity : AppCompatActivity() {
    lateinit var binding: ActivityBookListBinding
    lateinit var repository: BookRepository
    lateinit var viewModel: BookViewModel
    lateinit var adapter: BookApdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityBookListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = BookDatabase.getInstance(this)
        repository = BookRepository(db.bookDao())
        viewModel = BookViewModel(repository)

        adapter = BookApdapter()
        binding.rvBooklist.layoutManager = LinearLayoutManager(this)
        binding.rvBooklist.adapter = adapter

        viewModel.getAll()
        viewModel.allBook.observe(this) {
            books -> adapter.submitList(books)
        }

        binding.btBack.setOnClickListener {
            finish()
        }
    }
}