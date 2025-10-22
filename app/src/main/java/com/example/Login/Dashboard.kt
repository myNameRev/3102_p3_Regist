package com.example.Login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Dashboard : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dashboard)

        val et_username: EditText = findViewById(R.id.et_username)
        val et_email: EditText = findViewById(R.id.et_email)
        val et_password: EditText = findViewById(R.id.et_password)
        val et_Rtpassword: EditText = findViewById(R.id.et_rtpassword)
        val btn_daftar: Button = findViewById(R.id.btn_daftar)

        btn_daftar.setOnClickListener {
            val username = et_username.text.toString()

            val pindah : Intent= Intent(this, Dashboard:: class.java)

            pindah.putExtra("nama", username)

            startActivity(pindah)
        }
    }
}