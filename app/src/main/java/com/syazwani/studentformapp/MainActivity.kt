package com.syazwani.studentformapp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val spinner = findViewById<Spinner>(R.id.spinnerProdi)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val cb1 = findViewById<CheckBox>(R.id.cbMembaca)
        val cb2 = findViewById<CheckBox>(R.id.cbOlahraga)
        val cb3 = findViewById<CheckBox>(R.id.cbGaming)
        val btn = findViewById<Button>(R.id.btnSubmit)

        val list = arrayOf("Pilih Prodi", "Informatika", "SI", "Elektro")
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, list)

        btn.setOnClickListener {

            val nama = etNama.text.toString()
            val nim = etNim.text.toString()

            if (nama.isEmpty()) {
                etNama.error = "Isi nama"
                return@setOnClickListener
            }

            if (nim.isEmpty()) {
                etNim.error = "Isi NIM"
                return@setOnClickListener
            }

            if (spinner.selectedItemPosition == 0) {
                Toast.makeText(this, "Pilih prodi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (radioGroup.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Pilih gender", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val gender = findViewById<RadioButton>(
                radioGroup.checkedRadioButtonId
            ).text.toString()

            val hobiList = mutableListOf<String>()
            if (cb1.isChecked) hobiList.add("Membaca")
            if (cb2.isChecked) hobiList.add("Olahraga")
            if (cb3.isChecked) hobiList.add("Gaming")

            if (hobiList.size < 3) {
                Toast.makeText(this, "Minimal 3 hobi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = User(
                nama,
                nim,
                spinner.selectedItem.toString(),
                gender,
                hobiList.joinToString(", ")
            )

            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("DATA", user)
            startActivity(intent)
        }
    }
}