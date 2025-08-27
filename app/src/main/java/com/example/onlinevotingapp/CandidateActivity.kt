package com.example.onlinevotingapp   // ✅ package fix

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class CandidateActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_candidate)

        val btnBjp = findViewById<Button>(R.id.btnBjp)
        val btnCongress = findViewById<Button>(R.id.btnCongress)
        val btnAap = findViewById<Button>(R.id.btnAap)
        val btnSp = findViewById<Button>(R.id.btnSp)
        val btnOther = findViewById<Button>(R.id.btnOther)

        btnBjp.setOnClickListener { openVoterDetail("BJP") }
        btnCongress.setOnClickListener { openVoterDetail("Congress") }
        btnAap.setOnClickListener { openVoterDetail("Aam Aadmi Party") }
        btnSp.setOnClickListener { openVoterDetail("Samajwadi Party") }
        btnOther.setOnClickListener { openVoterDetail("Other") }
    }

    private fun openVoterDetail(candidate: String) {
        val intent = Intent(this, VoterDetailActivity::class.java)
        intent.putExtra("candidate", candidate)
        startActivity(intent)
    }
}
