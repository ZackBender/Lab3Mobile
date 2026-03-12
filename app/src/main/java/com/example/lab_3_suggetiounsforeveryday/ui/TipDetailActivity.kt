package com.example.lab_3_suggetiounsforeveryday.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import com.example.lab_3_suggetiounsforeveryday.R

class TipDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tip_detail)

        val title = intent.getStringExtra("title")
        val text = intent.getStringExtra("text")
        val image = intent.getIntExtra("image",0)

        findViewById<TextView>(R.id.detailTitle).text = title
        findViewById<TextView>(R.id.detailText).text = text
        findViewById<ImageView>(R.id.detailImage).setImageResource(image)
    }
}