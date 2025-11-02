package com.example.ontapde1.ui.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ontapde1.data.BookDatabase
import com.example.ontapde1.data.BookRepository
import com.example.ontapde1.databinding.ActivityMainBinding
import com.example.ontapde1.ui.viewmodel.BookViewModel

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    lateinit var repository: BookRepository
    lateinit var viewModel: BookViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = BookDatabase.getInstance(this)
        repository = BookRepository(db.bookDao())
        viewModel = BookViewModel(repository)

        binding.btSave.setOnClickListener {
            val title = binding.etTitle.text.toString()
            val author = binding.etAuthor.text.toString()
            val desc = binding.etDescription.text.toString()
            val price = binding.etPrice.text.toString()

            val success = viewModel.addBook(title, author, desc, price)

            if (success) {
                val i = Intent(this@MainActivity, BookListActivity::class.java)
                startActivity(i)
            }
        }

        binding.btCancel.setOnClickListener {
            binding.etTitle.setText("")
            binding.etAuthor.setText("")
            binding.etDescription.setText("")
            binding.etPrice.setText("")
            binding.cbFavourite.isChecked = false
        }

        viewModel.toastMessage.observe(this) {
            message -> Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }
}