package com.example.growwithlove

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.BaseAdapter
import com.example.growwithlove.model.Message


class MessageAdapter(
    private val context: Context,
    private val messages: List<Message>
) : BaseAdapter() {

    private val inflater: LayoutInflater = LayoutInflater.from(context)

    override fun getCount(): Int = messages.size

    override fun getItem(position: Int): Any = messages[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val message = messages[position]

        val layoutId = if (message.senderRole == "user") {
            R.layout.item_chat_right // user → kanan
        } else {
            R.layout.item_chat_left // dokter → kiri
        }

        val view = inflater.inflate(layoutId, parent, false)
        val tvMessage = view.findViewById<TextView>(R.id.tvMessage)
        val tvTime = view.findViewById<TextView>(R.id.tvTime)

        tvMessage.text = message.text
        tvTime.text = message.timestamp

        return view
    }
}
