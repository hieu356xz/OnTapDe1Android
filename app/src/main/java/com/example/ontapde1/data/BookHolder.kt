package com.example.ontapde1.data

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ontapde1.R

class BookHolder(view: View): RecyclerView.ViewHolder(view) {
    val iv_picture = view.findViewById<ImageView>(R.id.iv_picture)
    val tv_title = view.findViewById<TextView>(R.id.tv_title)
    val tv_author = view.findViewById<TextView>(R.id.tv_author)
    val tv_description = view.findViewById<TextView>(R.id.tv_description)
    val tv_price = view.findViewById<TextView>(R.id.tv_price)

    fun bind(book: Book) {
        iv_picture.setImageResource(book.picture)
        tv_title.text = book.title
        tv_author.text = book.author
        tv_description.text = book.description
        tv_price.text = book.price.toString() + "đ"
    }
}