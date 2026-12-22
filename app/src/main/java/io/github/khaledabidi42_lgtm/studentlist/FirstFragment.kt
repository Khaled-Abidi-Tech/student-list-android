package io.github.khaledabidi42_lgtm.studentlist

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import io.github.khaledabidi42_lgtm.studentlist.databinding.FragmentFirstBinding
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import java.util.Collections

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!

    private val etudiantsRestants = ArrayList<String>()
    private val etudiantsAffiches = ArrayList<String>()

    private lateinit var adaptateur: ArrayAdapter<String>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etudiantsRestants.clear()
        etudiantsAffiches.clear()

        if (savedInstanceState == null) {
            for (numero in 1..20) {
                etudiantsRestants.add("nom$numero")
            }
            Collections.shuffle(etudiantsRestants)
        } else {
            etudiantsRestants.addAll(
                savedInstanceState.getStringArrayList("etudiants_restants").orEmpty()
            )
            etudiantsAffiches.addAll(
                savedInstanceState.getStringArrayList("etudiants_affiches").orEmpty()
            )
        }

        adaptateur = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            etudiantsAffiches
        )

        binding.listViewEtudiants.adapter = adaptateur

        binding.listViewEtudiants.setOnItemClickListener { _, _, position, _ ->
            val nom = etudiantsAffiches.removeAt(position)
            adaptateur.notifyDataSetChanged()

            Toast.makeText(
                requireContext(),
                "L'etudiant $nom a ete supprime",
                Toast.LENGTH_LONG
            ).show()
        }

        binding.listViewEtudiants.setOnItemLongClickListener { _, _, position, _ ->
            val nom = etudiantsAffiches[position]
            val intention = Intent(requireContext(), DetailsActivity::class.java)
            intention.putExtra("nom_etudiant", nom)
            startActivity(intention)
            true
        }

        val boutonAjouter =
            requireActivity().findViewById<FloatingActionButton>(R.id.fab)

        boutonAjouter.setOnClickListener {
            if (etudiantsRestants.isEmpty()) {
                Snackbar.make(
                    view,
                    "Tous les etudiants sont ajoutes",
                    Snackbar.LENGTH_LONG
                ).setAnchorView(R.id.fab).show()
            } else {
                val nom = etudiantsRestants.removeAt(0)
                etudiantsAffiches.add(nom)
                adaptateur.notifyDataSetChanged()

                Snackbar.make(
                    view,
                    "L'etudiant $nom a ete ajoute",
                    Snackbar.LENGTH_LONG
                ).setAnchorView(R.id.fab).show()
            }
        }
    }

    fun reinitialiserEtudiants() {
        etudiantsRestants.clear()
        etudiantsAffiches.clear()

        for (numero in 1..20) {
            etudiantsRestants.add("nom$numero")
        }

        Collections.shuffle(etudiantsRestants)
        adaptateur.notifyDataSetChanged()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putStringArrayList("etudiants_restants", etudiantsRestants)
        outState.putStringArrayList("etudiants_affiches", etudiantsAffiches)
        super.onSaveInstanceState(outState)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}