package com.example.hw1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.view.View
import androidx.appcompat.widget.AppCompatImageView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import android.view.View
import androidx.appcompat.widget.AppCompatImageView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var main_IMG_hearts: Array<AppCompatImageView>
    private lateinit var main_IMG_cars: Array<AppCompatImageView>
    private lateinit var main_FAB_left: ExtendedFloatingActionButton
    private lateinit var main_FAB_right: ExtendedFloatingActionButton

    private var currentLane: Int = 1 // Start in the middle lane (0, 1, 2)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViews()
        initViews()
    }

    private fun initViews() {
        main_FAB_left.setOnClickListener { moveCar(left = true) }
        main_FAB_right.setOnClickListener { moveCar(left = false) }
        refreshUI()
    }

    private fun moveCar(left: Boolean) {
        if (left && currentLane > 0) {
            currentLane--
        } else if (!left && currentLane < 2) {
            currentLane++
        }
        refreshUI()
    }

    private fun refreshUI() {
        // Update Car position
        for (i in main_IMG_cars.indices) {
            main_IMG_cars[i].visibility = if (i == currentLane) View.VISIBLE else View.INVISIBLE
        }
    }

    private fun findViews() {
        main_FAB_left = findViewById<ExtendedFloatingActionButton>(R.id.main_FAB_left)
        main_FAB_right = findViewById<ExtendedFloatingActionButton>(R.id.main_FAB_right)
        main_LBL_score = findViewById<MaterialTextView>
        main_IMG_hearts = arrayOf(
            findViewById<AppCompatImageView>(R.id.main_IMG_heart1),
            findViewById<AppCompatImageView>(R.id.main_IMG_heart2),
            findViewById<AppCompatImageView>(R.id.main_IMG_heart3)
        )

        main_IMG_cars = arrayOf(
            findViewById<AppCompatImageView>(R.id.main_IMG_car0),
            findViewById<AppCompatImageView>(R.id.main_IMG_car1),
            findViewById<AppCompatImageView>(R.id.main_IMG_car2)
        )
    }
}