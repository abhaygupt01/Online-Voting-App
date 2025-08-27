package com.example.onlinevotingapp   // package correct hona chahiye

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)   // yahi layout hona chahiye

        val tvResults = findViewById<TextView>(R.id.tvResults)

        val sharedPref = getSharedPreferences("VotesData", MODE_PRIVATE)

        val bjp = sharedPref.getInt("BJP", 0)
        val congress = sharedPref.getInt("Congress", 0)
        val aap = sharedPref.getInt("Aam Aadmi Party", 0)
        val sp = sharedPref.getInt("Samajwadi Party", 0)
        val other = sharedPref.getInt("Other", 0)

        val resultText = """
            BJP: $bjp Votes
            Congress: $congress Votes
            Aam Aadmi Party: $aap Votes
            Samajwadi Party: $sp Votes
            Other: $other Votes
        """.trimIndent()

        tvResults.text = resultText
    }
}
