package com.example.Login

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Web : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.web)

        val tv_welcome: TextView = findViewById(R.id.tv_welcome)
        val btn_website: Button = findViewById(R.id.btn_website)

        val Username = intent.getStringExtra("nama" )

        tv_welcome.text = "Hai, Welcome ! $Username"

        btn_website.setOnClickListener {
            val url = "https://si.amikom.ac.id"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}