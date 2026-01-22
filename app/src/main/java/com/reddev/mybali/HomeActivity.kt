package com.reddev.mybali

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val galleryButton: LinearLayout = findViewById(R.id.gallery_button)
        galleryButton.setOnClickListener {
            val intent = Intent(this, GalleryActivity::class.java)
            startActivity(intent)
        }

        val eventButton: LinearLayout = findViewById(R.id.event_button)
        eventButton.setOnClickListener {
            val intent = Intent(this, EventActivity::class.java)
            startActivity(intent)
        }

        val culinaryButton: LinearLayout = findViewById(R.id.culinary_button)
        culinaryButton.setOnClickListener {
            val intent = Intent(this, CulinaryActivity::class.java)
            startActivity(intent)
        }

        val favoriteButton: LinearLayout = findViewById(R.id.favorite_button)
        favoriteButton.setOnClickListener {
            val intent = Intent(this, FavoriteActivity::class.java)
            startActivity(intent)
        }

        val profileButton: LinearLayout = findViewById(R.id.profile_button)
        profileButton.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}