package com.example.projet_mobile___flashcard;

import android.os.Bundle;
import android.widget.TextView;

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

    private TextView tvNomPaquet;
    private TextView tvCompteur;
    private TextView tvScore;
    private TextView tvQuestion;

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

        afficherCarte();
    }


    private void afficherCarte() {
        tvNomPaquet.setText(nom);
        tvQuestion.setText(questions[position]);
        tvCompteur.setText(getString(R.string.compteur_cartes, position + 1, questions.length));
        tvScore.setText(getString(R.string.score_actuel, score));
    }
}