package com.nimnim.myapplication

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import androidx.core.view.marginRight

class WashFoldActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wash_fold)


        addButton("Detergent")
        addButton("Dryer Sheet")
        addButton("Bleach")

    }

    private fun addButton(preference:String){
        val button = Button(this)
        val layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT)
        layoutParams.setMargins(0, 0, 10, 0)
        button.layoutParams = layoutParams
        button.text = "+ $preference"


        button.setOnClickListener {
            if(button.text.contains('+')){
                button.text = "$preference x"
                button.setBackgroundColor(Color.rgb(50, 200, 100))
                button.setTextColor(Color.WHITE)
            }else{
                button.text = "+ $preference"
                button.setBackgroundColor(Color.rgb(210, 210, 210))
                button.setTextColor(Color.BLACK)
            }

        }

        button.setBackgroundColor(Color.rgb(210, 210, 210))
        button.setTextColor(Color.BLACK)
        val preferencesHolder = findViewById<LinearLayout>(R.id.preferences_holder)
        preferencesHolder.addView(button)
    }
}
