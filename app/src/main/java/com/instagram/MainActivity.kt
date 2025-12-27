package com.instagram

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.instagram.databinding.ActivityMainBinding
import com.instagram.fragment.HomeFragment
import com.instagram.fragment.SearchFragment
import com.instagram.marketplace.fragment.MarketplaceFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set status bar & navigation bar colors to match dark theme
        window.statusBarColor = ContextCompat.getColor(this, R.color.background_dark)
        // navigation bar color (optional)
        window.navigationBarColor = ContextCompat.getColor(this, R.color.navigation_dark)

        // Ensure bottom nav uses our selector (safe even if already set in XML)
        binding.bottom.itemIconTintList = ContextCompat.getColorStateList(this, R.color.nav_selector)
        binding.bottom.itemTextColor = ContextCompat.getColorStateList(this, R.color.nav_selector)

        // Start with Home fragment
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.frame, HomeFragment())
            .commit()

        // Set the selected item visually
        binding.bottom.selectedItemId = R.id.home

        // Handle bottom navigation clicks
        binding.bottom.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.frame, HomeFragment())
                        .commit()
                    true
                }
                R.id.chat -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.frame, SearchFragment())
                        .commit()
                    true
                }
                R.id.market -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.frame, MarketplaceFragment())
                        .commit()
                    true
                }
                R.id.add -> {
                    // If you have an Add/Gallery fragment, replace here. Fallback to Home for now.
                    // supportFragmentManager.beginTransaction().replace(R.id.frame, GalleryFragment()).commit()
                    true
                }
                R.id.profile -> {
                    // If you have a Profile fragment, replace here.
                    // supportFragmentManager.beginTransaction().replace(R.id.frame, ProfileFragment()).commit()
                    true
                }
                else -> false
            }
        }

        // Optional: prevent reselect doing anything (avoid reloading same fragment)
        binding.bottom.setOnItemReselectedListener { /* no-op */ }
    }
}
