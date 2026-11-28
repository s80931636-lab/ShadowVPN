package com.example.shadowvpn

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 50, 50, 50)
        }

        val textView = TextView(this).apply {
            text = "Shadow VPN готов к работе!"
            textSize = 20f
        }

        val button = Button(this).apply {
            text = "Подключиться"
            setOnClickListener {
                text = "Нажато!"
            }
        }

        layout.addView(textView)
        layout.addView(button)
        setContentView(layout)
    }
}
