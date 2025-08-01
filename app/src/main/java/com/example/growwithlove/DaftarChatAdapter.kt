package com.example.growwithlove

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.growwithlove.model.ChatPreview
import android.widget.Button



class DaftarChatAdapter(
    private val list: List<ChatPreview>,
    private val onBalasClick: (ChatPreview) -> Unit
) : RecyclerView.Adapter<DaftarChatAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvUserName: TextView = view.findViewById(R.id.tvUserName)
        val btnBalas: Button = view.findViewById(R.id.btnBalas)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chat, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val chat = list[position]
        holder.tvUserName.text = chat.userName

        holder.btnBalas.setOnClickListener {
            onBalasClick(chat)
        }
    }

    override fun getItemCount(): Int = list.size
}
