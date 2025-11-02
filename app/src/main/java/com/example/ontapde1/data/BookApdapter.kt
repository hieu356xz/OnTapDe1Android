package com.example.ontapde1.data

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.ontapde1.R

class BookApdapter : ListAdapter<Book, BookHolder>(ItemDiffCallback()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.book_item, parent, false)
        return BookHolder(view)
    }

    override fun onBindViewHolder(holder: BookHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    class ItemDiffCallback : DiffUtil.ItemCallback<Book>() {
        override fun areItemsTheSame(oldItem: Book, newItem: Book): Boolean {
            return newItem.id == oldItem.id
        }

        override fun areContentsTheSame(oldItem: Book, newItem: Book): Boolean {
            return newItem == oldItem
        }
    }
}