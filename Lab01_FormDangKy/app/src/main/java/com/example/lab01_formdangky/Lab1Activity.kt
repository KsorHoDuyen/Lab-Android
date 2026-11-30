package com.example.lab01_formdangky

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.lab01_formdangky.databinding.ActivityMainBinding

open class Lab1Activity : AppCompatActivity() {
    companion object {
        const val EXTRA_USER_NAME = "extra_user_name"
        const val EXTRA_USER_EMAIL = "extra_user_email"
    }

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            val name = binding.edtName.text?.toString()?.trim().orEmpty()
            val email = binding.edtEmail.text?.toString()?.trim().orEmpty()
            val password = binding.edtPassword.text?.toString()?.trim().orEmpty()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, Lab2Activity::class.java).apply {
                    putExtra(EXTRA_USER_NAME, name)
                    putExtra(EXTRA_USER_EMAIL, email)
                }
                startActivity(intent)
            }
        }

        binding.btnBack.setOnClickListener {
            Toast.makeText(this, "Quay lại", Toast.LENGTH_SHORT).show()
        }
    }
}