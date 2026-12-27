package com.example.twoscreenapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val name = intent.getStringExtra("NAME")
        val email = intent.getStringExtra("EMAIL")

        val result = findViewById<TextView>(R.id.result)
        val back = findViewById<Button>(R.id.back)

        result.text = "Name: $name\nEmail: $email"

        back.setOnClickListener {
            finish()
        }
    }
}
