package com.example.twoscreenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val name = findViewById<EditText>(R.id.name)
        val email = findViewById<EditText>(R.id.email)
        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener {

            val intent = Intent(this, SecondActivity::class.java)

            intent.putExtra("NAME", name.text.toString())
            intent.putExtra("EMAIL", email.text.toString())

            startActivity(intent)
        }
    }
}
