package io.github.khaledabidi42_lgtm.studentlist

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val nom = intent.getStringExtra("nom_etudiant")
        if (nom != null) {
            findViewById<TextView>(R.id.textViewNomEtudiant).text = nom
        }
    }
}