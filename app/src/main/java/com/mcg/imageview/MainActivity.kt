package com.mcg.imageview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.mcg.imageview.R // Import R for layout access

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}