package com.example.projet_mobile___flashcard;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class RevisionActivity extends AppCompatActivity {
    public static final String EXTRA_NOM = "nom";
    public static final String EXTRA_QUESTIONS = "questions";
    public static final String EXTRA_REPONSES = "reponses";

    private String nom;
    private String[] questions;
    private String[] reponses;
    private int position = 0;
    private int score = 0;

    // Vues de l'écran
    private TextView tvNomPaquet;
    private TextView tvCompteur;
    private TextView tvScore;
    private TextView tvQuestion;
    private EditText etReponse;
    private TextView tvResultat;
    private Button btnValider;

    private boolean carteValidee = false;
    private boolean scoreAffiche = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_revision);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        nom = getIntent().getStringExtra(EXTRA_NOM);
        questions = getIntent().getStringArrayExtra(EXTRA_QUESTIONS);
        reponses = getIntent().getStringArrayExtra(EXTRA_REPONSES);


        if (questions == null || questions.length == 0) {
            finish();
            return;
        }


        tvNomPaquet = findViewById(R.id.tvNomPaquet);
        tvCompteur = findViewById(R.id.tvCompteur);
        tvScore = findViewById(R.id.tvScore);
        tvQuestion = findViewById(R.id.tvQuestion);
        etReponse = findViewById(R.id.etReponse);
        tvResultat = findViewById(R.id.tvResultat);
        btnValider = findViewById(R.id.btnValider);


        btnValider.setOnClickListener(v -> boutonClique());


        // Reprise après une rotation
        if (savedInstanceState != null) {
            position = savedInstanceState.getInt("position");
            score = savedInstanceState.getInt("score");
            carteValidee = savedInstanceState.getBoolean("carteValidee");
            scoreAffiche = savedInstanceState.getBoolean("scoreAffiche");
            tvResultat.setText(savedInstanceState.getString("resultat"));
            btnValider.setText(savedInstanceState.getString("bouton"));
        }

        afficherCarte();
    }


    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);


        if (tvResultat == null) {
            return;
        }

        outState.putInt("position", position);
        outState.putInt("score", score);
        outState.putBoolean("carteValidee", carteValidee);
        outState.putBoolean("scoreAffiche", scoreAffiche);
        outState.putString("resultat", tvResultat.getText().toString());
        outState.putString("bouton", btnValider.getText().toString());
    }


    private void afficherCarte() {
        tvNomPaquet.setText(nom);
        tvQuestion.setText(questions[position]);
        tvCompteur.setText(getString(R.string.compteur_cartes, position + 1, questions.length));
        tvScore.setText(getString(R.string.score_actuel, score));
    }


    private void boutonClique() {
        if (scoreAffiche) {
            finish();
        } else if (!carteValidee) {
            valider();
        } else if (position < questions.length - 1) {
            carteSuivante();
        } else {
            voirScore();
        }
    }


    private void valider() {
        String saisie = etReponse.getText().toString().trim();

        if (saisie.isEmpty()) {
            Toast.makeText(this, R.string.erreur_votre_reponse_vide, Toast.LENGTH_SHORT).show();
            return;
        }

        String bonneReponse = reponses[position];
        if (saisie.equalsIgnoreCase(bonneReponse.trim())) {
            tvResultat.setText(R.string.bonne_reponse);
            score = score + 1;
        } else {
            tvResultat.setText(getString(R.string.mauvaise_reponse, bonneReponse));
        }
        tvScore.setText(getString(R.string.score_actuel, score));

        carteValidee = true;
        if (position < questions.length - 1) {
            btnValider.setText(R.string.bouton_carte_suivante);
        } else {
            btnValider.setText(R.string.bouton_voir_score);
        }
    }

    private void carteSuivante() {
        position = position + 1;
        carteValidee = false;
        etReponse.setText("");
        tvResultat.setText("");
        btnValider.setText(R.string.bouton_valider);
        afficherCarte();
    }

    private void voirScore() {
        SharedPreferences prefs = getSharedPreferences("app_prefs", MODE_PRIVATE);
        int ancien = prefs.getInt("meilleur_" + nom, -1);
        // On garde seulement le meilleur score
        if (score > ancien) {
            prefs.edit().putInt("meilleur_" + nom, score).apply();
        }

        tvResultat.setText(getString(R.string.score_final, score, questions.length));
        btnValider.setText(R.string.bouton_retour_liste);
        scoreAffiche = true;
    }
}