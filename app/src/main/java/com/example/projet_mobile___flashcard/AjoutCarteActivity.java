package com.example.projet_mobile___flashcard;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class AjoutCarteActivity extends AppCompatActivity {
    private Spinner spPaquet;
    private EditText etQuestion;
    private EditText etReponse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_ajout_carte);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        spPaquet = findViewById(R.id.spPaquet);
        etQuestion = findViewById(R.id.etQuestion);
        etReponse = findViewById(R.id.etReponse);
        Button btnEnregistrer = findViewById(R.id.btnEnregistrer);
        btnEnregistrer.setOnClickListener(v -> enregistrerCarte());
    }

    private void enregistrerCarte() {
        // 1. Lire les champs du formulaire
        String question = etQuestion.getText().toString().trim();
        String reponse = etReponse.getText().toString().trim();
        String paquet = spPaquet.getSelectedItem().toString();

        // 2. Refuser un champ obligatoire vide
        if (question.isEmpty()) {
            Toast.makeText(this, R.string.erreur_question_vide, Toast.LENGTH_SHORT).show();
            return;
        }
        if (reponse.isEmpty()) {
            Toast.makeText(this, R.string.erreur_reponse_vide, Toast.LENGTH_SHORT).show();
            return;
        }

        // 3. Tout est correct : confirmation (l'enregistrement réel viendra en séance 2)
        Toast.makeText(this, getString(R.string.carte_enregistree, paquet), Toast.LENGTH_SHORT).show();
    }
}
