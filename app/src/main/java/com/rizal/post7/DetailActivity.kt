package com.rizal.post7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.rizal.post7.databinding.ActivityDetailBinding


class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imgCover = findViewById<ImageView>(R.id.imgCoverDetail)
        val txtTitle = findViewById<TextView>(R.id.txtTitleDetail)
        val txtRelease = findViewById<TextView>(R.id.txtRelease)
        val txtDesc = findViewById<TextView>(R.id.txtDescDetail)
        val txtPages = findViewById<TextView>(R.id.txtPagesDetail)

        txtTitle.text = intent.getStringExtra("title")
        txtRelease.text = intent.getStringExtra("release")
        txtDesc.text = intent.getStringExtra("desc")
        txtPages.text = String.format("%d pages", intent.getIntExtra("pages", 0))

        Glide.with(this)
            .load(intent.getStringExtra("cover"))
            .into(imgCover)
    }
}
