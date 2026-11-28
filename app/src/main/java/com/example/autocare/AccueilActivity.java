
package com.example.autocare;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class AccueilActivity extends AppCompatActivity {

    Button btnAjouterVehicule;
    Button btnPlanifierEntretien;
    Button btnVoirEntretiens;

    ArrayList<String> vehicules = new ArrayList<>();
    ArrayList<String> entretiens = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_accueil);

        btnAjouterVehicule = findViewById(R.id.btnAjouterVehicule);
        btnPlanifierEntretien = findViewById(R.id.btnPlanifierEntretien);
        btnVoirEntretiens = findViewById(R.id.btnVoirEntretiens);

        btnAjouterVehicule.setOnClickListener(v -> ajouterVehicule());

        btnPlanifierEntretien.setOnClickListener(v -> planifierEntretien());

        btnVoirEntretiens.setOnClickListener(v -> voirEntretiens());
    }

    private void ajouterVehicule() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 10);

        EditText marque = new EditText(this);
        marque.setHint("Marque du véhicule");
        layout.addView(marque);

        EditText modele = new EditText(this);
        modele.setHint("Modèle");
        layout.addView(modele);

        EditText annee = new EditText(this);
        annee.setHint("Année");
        annee.setInputType(InputType.TYPE_CLASS_NUMBER);
        layout.addView(annee);

        new AlertDialog.Builder(this)
                .setTitle("Ajouter un véhicule")
                .setView(layout)
                .setPositiveButton("Ajouter", (dialog, which) -> {

                    String m = marque.getText().toString().trim();
                    String mo = modele.getText().toString().trim();
                    String a = annee.getText().toString().trim();

                    if (m.isEmpty() || mo.isEmpty() || a.isEmpty()) {
                        Toast.makeText(this,
                                "Veuillez remplir tous les champs",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }

                    String voiture = m + " " + mo + " (" + a + ")";
                    vehicules.add(voiture);

                    Toast.makeText(this,
                            "Véhicule ajouté : " + voiture,
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void planifierEntretien() {

        if (vehicules.isEmpty()) {
            Toast.makeText(this,
                    "Ajoutez d'abord un véhicule",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 10);

        TextView titre = new TextView(this);
        titre.setText("Véhicule : " + vehicules.get(0));
        layout.addView(titre);

        EditText type = new EditText(this);
        type.setHint("Type d'entretien");
        layout.addView(type);

        EditText date = new EditText(this);
        date.setHint("Date (ex : 10/12/2026)");
        layout.addView(date);

        new AlertDialog.Builder(this)
                .setTitle("Planifier un entretien")
                .setView(layout)
                .setPositiveButton("Enregistrer", (dialog, which) -> {

                    String t = type.getText().toString().trim();
                    String d = date.getText().toString().trim();

                    if (t.isEmpty() || d.isEmpty()) {
                        Toast.makeText(this,
                                "Veuillez remplir tous les champs",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }

                    String entretien = vehicules.get(0)
                            + "\nEntretien : " + t
                            + "\nDate : " + d;

                    entretiens.add(entretien);

                    Toast.makeText(this,
                            "Entretien planifié !",
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void voirEntretiens() {

        if (entretiens.isEmpty()) {
            new AlertDialog.Builder(this)
                    .setTitle("Mes entretiens")
                    .setMessage("Aucun entretien planifié.")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        StringBuilder liste = new StringBuilder();

        for (int i = 0; i < entretiens.size(); i++) {
            liste.append(i + 1)
                    .append(". ")
                    .append(entretiens.get(i))
                    .append("\n\n");
        }

        new AlertDialog.Builder(this)
                .setTitle("Mes entretiens")
                .setMessage(liste.toString())
                .setPositiveButton("Fermer", null)
                .show();
    }
}
