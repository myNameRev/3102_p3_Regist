package com.example.Login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity


class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        val et_username: EditText = findViewById(R.id.et_username)
        val et_password: EditText = findViewById(R.id.et_password)
        val btn_login: Button = findViewById(R.id.btn_login)

        btn_login.setOnClickListener {
            val username = et_username.text.toString()

            val pindah : Intent= Intent(this, Dashboard:: class.java)

            pindah.putExtra("nama", username)

            startActivity(pindah)
        }



    }
}