package com.example.onlinevotingapp

import android.app.AlertDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class VoterDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_voter_detail)

        val candidate = intent.getStringExtra("candidate")

        val etName = findViewById<EditText>(R.id.etName)
        val etDob = findViewById<EditText>(R.id.etDob)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitVote)

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            val dob = etDob.text.toString().trim()

            if (name.isNotEmpty() && dob.isNotEmpty()) {
                // 🔹 Save vote in SharedPreferences
                val sharedPref = getSharedPreferences("VotesData", MODE_PRIVATE)
                val editor = sharedPref.edit()

                val currentVotes = sharedPref.getInt(candidate, 0)
                editor.putInt(candidate, currentVotes + 1)
                editor.apply()

                // 🔹 Show popup after vote complete
                val dialog = AlertDialog.Builder(this)
                    .setTitle("Vote Complete")
                    .setMessage("Your vote for $candidate is recorded successfully!")
                    .setPositiveButton("Cast Another Vote") { _, _ ->
                        startActivity(Intent(this, CandidateActivity::class.java))
                        finish()
                    }
                    .setNegativeButton("See Results") { _, _ ->
                        startActivity(Intent(this, ResultActivity::class.java))
                        finish()
                    }
                    .setCancelable(false)
                    .create()
                dialog.show()
            } else {
                etName.error = "Enter Name"
                etDob.error = "Enter DOB"
            }
        }
    }
}
