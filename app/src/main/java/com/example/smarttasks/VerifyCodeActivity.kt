package com.example.smarttasks

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class VerifyCodeActivity : AppCompatActivity() {

    private lateinit var etCode1: EditText
    private lateinit var etCode2: EditText
    private lateinit var etCode3: EditText
    private lateinit var etCode4: EditText
    private lateinit var etCode5: EditText
    private lateinit var btnVerify: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify_code)

        // Ánh xạ các view
        etCode1 = findViewById(R.id.etCode1)
        etCode2 = findViewById(R.id.etCode2)
        etCode3 = findViewById(R.id.etCode3)
        etCode4 = findViewById(R.id.etCode4)
        etCode5 = findViewById(R.id.etCode5)
        btnVerify = findViewById(R.id.btnVerify)

        setupOtpInputs()

        btnVerify.setOnClickListener {
            val otp = "${etCode1.text}${etCode2.text}${etCode3.text}${etCode4.text}${etCode5.text}"

            if (otp.length == 5) {
                Toast.makeText(this, "Mã bạn nhập là: $otp", Toast.LENGTH_SHORT).show()

                // Chuyển sang màn tạo mật khẩu
                val intent = Intent(this, CreatePasswordActivity::class.java)
                intent.putExtra("code", otp)
                startActivity(intent)

            } else {
                Toast.makeText(this, "Vui lòng nhập đủ 5 số", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupOtpInputs() {
        val otpFields = listOf(etCode1, etCode2, etCode3, etCode4, etCode5)

        for (i in otpFields.indices) {
            otpFields[i].addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s?.length == 1 && i < otpFields.size - 1) {
                        otpFields[i + 1].requestFocus()
                    } else if (s?.isEmpty() == true && i > 0) {
                        otpFields[i - 1].requestFocus()
                    }
                }

                override fun afterTextChanged(s: Editable?) {}
            })
        }
    }
}
