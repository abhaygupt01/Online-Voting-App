package com.example.onlinevotingapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnVoteNow = findViewById<Button>(R.id.btnVoteNow)
        val btnSeeResults = findViewById<Button>(R.id.btnSeeResults)

        btnVoteNow.setOnClickListener {
            startActivity(Intent(this, CandidateActivity::class.java))
        }

        btnSeeResults.setOnClickListener {
            startActivity(Intent(this, ResultActivity::class.java))
        }
    }
}
