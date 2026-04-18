package com.example.natureexplorer

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NatureAdapter(
    private val titles: List<String>,
    private val descriptions: List<String>,
    private val context: Context
) : RecyclerView.Adapter<NatureAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.cardImage)
        val title: TextView = itemView.findViewById(R.id.cardTitle)
        val description: TextView = itemView.findViewById(R.id.cardDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_item, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return titles.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.title.text = titles[position]
        holder.description.text = descriptions[position]

        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailsActivity::class.java)

            intent.putExtra("title", titles[position])
            intent.putExtra("description", descriptions[position])

            context.startActivity(intent)
        }
    }
}