package com.example.growwithlove

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.growwithlove.model.Message

class ChatAdapter(
    private val messages: List<Message>,
    private val currentUserRole: String // "user" atau "dokter"
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val TYPE_USER = 1
    private val TYPE_DOKTER = 2

    override fun getItemViewType(position: Int): Int {
        return if (messages[position].senderRole == currentUserRole) TYPE_USER else TYPE_DOKTER
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_USER) {
            val view = inflater.inflate(R.layout.item_chat_right, parent, false)
            UserViewHolder(view)
        } else {
            val view = inflater.inflate(R.layout.item_chat_left, parent, false)
            DokterViewHolder(view)
        }
    }

    override fun getItemCount(): Int = messages.size

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val msg = messages[position]
        if (holder is UserViewHolder) {
            holder.bind(msg)
        } else if (holder is DokterViewHolder) {
            holder.bind(msg)
        }
    }

    // ViewHolder untuk pesan dari user
    inner class UserViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvPesanUser: TextView = view.findViewById(R.id.tvPesanUser)
        private val tvTime: TextView = view.findViewById(R.id.tvTime)

        fun bind(msg: Message) {
            tvPesanUser.text = msg.text
            tvTime.text = msg.timestamp
        }
    }

    // ViewHolder untuk pesan dari dokter
    inner class DokterViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvPesanDokter: TextView = view.findViewById(R.id.tvPesanDokter)
        private val tvTime: TextView = view.findViewById(R.id.tvTime)

        fun bind(msg: Message) {
            tvPesanDokter.text = msg.text
            tvTime.text = msg.timestamp
        }
    }
}
