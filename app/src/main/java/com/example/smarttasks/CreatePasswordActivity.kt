package com.example.smarttasks

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class CreatePasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_password)

        val pass = findViewById<EditText>(R.id.etPassword)
        val confirm = findViewById<EditText>(R.id.etConfirmPassword)
        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {
            if (pass.text.toString() == confirm.text.toString()) {
                val intent = Intent(this, ConfirmActivity::class.java)
                startActivity(intent)
            } else {
                confirm.error = "Passwords do not match"
            }
        }
    }
}
