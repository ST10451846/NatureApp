package com.example.natureexplorer

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val titles = listOf(
            "Forest",
            "Mountain",
            "River"
        )

        val descriptions = listOf(
            "Beautiful green forest",
            "Amazing mountain view",
            "Calm flowing river"
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = NatureAdapter(titles, descriptions, this)
    }
}