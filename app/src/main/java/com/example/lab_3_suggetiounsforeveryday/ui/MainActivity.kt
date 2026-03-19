package com.example.lab_3_suggetiounsforeveryday.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab_3_suggetiounsforeveryday.R
import com.example.lab_3_suggetiounsforeveryday.adapter.TipAdapter
import com.example.lab_3_suggetiounsforeveryday.data.TipDataSource

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler = findViewById<RecyclerView>(R.id.recyclerTips)

        recycler.layoutManager = LinearLayoutManager(this)

        recycler.adapter = TipAdapter(TipDataSource.getTips(this))
    }
}