package com.example.growwithlove

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.growwithlove.model.Dokter
import java.text.NumberFormat
import java.util.*

class KonsultasiAdapter(
    private var list: List<Dokter>,
    private val onChatClick: (Dokter) -> Unit
) : RecyclerView.Adapter<KonsultasiAdapter.ViewHolder>() {

    private lateinit var ctx: Context

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nama: TextView = view.findViewById(R.id.tvNamaDokter)
        val jabatan: TextView = view.findViewById(R.id.tvJabatan)
        val harga: TextView = view.findViewById(R.id.tvHarga)
        val btnChat: ImageButton = view.findViewById(R.id.btnChat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        ctx = parent.context
        val view = LayoutInflater.from(ctx).inflate(R.layout.item_konsultasi, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val dokter = list[position]
        holder.nama.text = dokter.nama
        holder.jabatan.text = dokter.jabatan

        val hargaInt = try {
            dokter.harga.toString().toInt()
        } catch (e: Exception) {
            0
        }

        val formattedPrice = NumberFormat.getNumberInstance(Locale("in", "ID")).format(hargaInt)
        holder.harga.text = "Rp$formattedPrice"

        holder.btnChat.setOnClickListener {
            onChatClick(dokter)
        }
    }

    fun updateData(newList: List<Dokter>) {
        list = newList
        notifyDataSetChanged()
    }
}
