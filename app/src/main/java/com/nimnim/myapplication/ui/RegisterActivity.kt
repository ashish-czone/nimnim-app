package com.nimnim.myapplication.ui

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.nimnim.myapplication.OtpActivity
import com.nimnim.myapplication.R
import com.nimnim.myapplication.ui.login.LoginActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val loginLink = findViewById<TextView>(R.id.login_link);
        loginLink.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java);
            startActivity(intent);
        }

        val submitBtn = findViewById<Button>(R.id.submit_btn);
        submitBtn.setOnClickListener {
            val intent = Intent(this, OtpActivity::class.java);
            startActivity(intent);
        }
    }
}
