package com.example.lab_3_suggetiounsforeveryday.adapter

import android.content.Intent
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.lab_3_suggetiounsforeveryday.R
import com.example.lab_3_suggetiounsforeveryday.model.Tip
import com.example.lab_3_suggetiounsforeveryday.ui.TipDetailActivity

class TipAdapter(private val tips: List<Tip>) :
    RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val day: TextView = view.findViewById(R.id.textDay)
        val title: TextView = view.findViewById(R.id.textTitle)
        val description: TextView = view.findViewById(R.id.textDescription)
        val image: ImageView = view.findViewById(R.id.imageTip)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)

        return TipViewHolder(view)
    }

    override fun getItemCount(): Int = tips.size

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {

        val tip = tips[position]

        holder.day.text = "Day ${tip.day}"
        holder.title.text = tip.title
        holder.description.text = tip.description
        holder.image.setImageResource(tip.imageRes)

        holder.itemView.setOnClickListener {

            val context = holder.itemView.context

            val intent = Intent(context, TipDetailActivity::class.java)

            intent.putExtra("title", tip.title)
            intent.putExtra("text", tip.fullText)
            intent.putExtra("image", tip.imageRes)

            context.startActivity(intent)
        }
    }
}