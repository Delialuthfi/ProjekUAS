package com.example.growwithlove

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import java.util.*
import com.example.growwithlove.model.ChildData


class EditChildActivity : AppCompatActivity() {

    private lateinit var edtTitle: EditText
    private lateinit var edtDescription: EditText
    private lateinit var edtDate: EditText
    private lateinit var btnUpdate: Button
    private lateinit var btnDelete: Button

    private var childId: String? = null
    private var title: String? = null
    private var description: String? = null
    private var date: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_child)

        edtTitle = findViewById(R.id.edtTitle)
        edtDescription = findViewById(R.id.edtDescription)
        edtDate = findViewById(R.id.edtDate)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnDelete = findViewById(R.id.btnDelete)

        // Ambil data dari Intent
        childId = intent.getStringExtra("id")
        title = intent.getStringExtra("title")
        description = intent.getStringExtra("description")
        date = intent.getStringExtra("date")

        // Isi data ke form
        edtTitle.setText(title)
        edtDescription.setText(description)
        edtDate.setText(date)

        // Tampilkan date picker
        edtDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(this,
                { _, year, month, day ->
                    val picked = "$day/${month + 1}/$year"
                    edtDate.setText(picked)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }

        // Tombol update
        btnUpdate.setOnClickListener {
            updateData()
        }

        // Tombol hapus
        btnDelete.setOnClickListener {
            deleteData()
        }
    }

    private fun updateData() {
        val newTitle = edtTitle.text.toString()
        val newDesc = edtDescription.text.toString()
        val newDate = edtDate.text.toString()

        if (childId != null) {
            val ref = FirebaseDatabase.getInstance().getReference("perkembangan_anak").child(childId!!)
            val updatedData = ChildData(childId!!, newTitle, newDesc, newDate)
            ref.setValue(updatedData).addOnSuccessListener {
                Toast.makeText(this, "Data berhasil diupdate", Toast.LENGTH_SHORT).show()
                finish()
            }.addOnFailureListener {
                Toast.makeText(this, "Gagal update data", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun deleteData() {
        if (childId != null) {
            val ref = FirebaseDatabase.getInstance().getReference("perkembangan_anak").child(childId!!)
            ref.removeValue().addOnSuccessListener {
                Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                finish()
            }.addOnFailureListener {
                Toast.makeText(this, "Gagal hapus data", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
