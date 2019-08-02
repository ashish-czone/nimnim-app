package com.nimnim.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class LocationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location)

        val view_list = findViewById<TextView>(R.id.view_list);
        view_list.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent);
        }


    }
}
