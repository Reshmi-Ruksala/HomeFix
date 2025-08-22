package com.example.homefix

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class onboard1_MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.onboard_1)

        findViewById<View>(R.id.btnonb1).setOnClickListener {
            //open onboardscreen 2 when button is clicked
            val intent = Intent(this,Onboard2Activity::class.java)
            startActivity(intent)
        }
    }
}