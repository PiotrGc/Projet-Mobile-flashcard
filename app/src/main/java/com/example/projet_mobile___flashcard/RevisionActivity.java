package com.example.projet_mobile___flashcard;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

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
    private int position = 0;  // carte affichée, à partir de 0
    private int score = 0;

    private TextView tvNomPaquet;
    private TextView tvCompteur;
    private TextView tvScore;
    private TextView tvQuestion;
    private EditText etReponse;
    private TextView tvResultat;
    private Button btnValider;
    private boolean carteValidee = false;  // la carte affichée a-t-elle déjà été validée ?
    private boolean scoreAffiche = false;  // l'écran de fin est-il affiché ?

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

        // Lire les 3 extras envoyés par la liste
        nom = getIntent().getStringExtra(EXTRA_NOM);
        questions = getIntent().getStringArrayExtra(EXTRA_QUESTIONS);
        reponses = getIntent().getStringArrayExtra(EXTRA_REPONSES);

        // Si le paquet est vide, on ferme l'écran (évite un plantage)
        if (questions == null || questions.length == 0) {
            finish();
            return;
        }

        // Retrouver les vues du layout
        tvNomPaquet = findViewById(R.id.tvNomPaquet);
        tvCompteur = findViewById(R.id.tvCompteur);
        tvScore = findViewById(R.id.tvScore);
        tvQuestion = findViewById(R.id.tvQuestion);
        etReponse = findViewById(R.id.etReponse);
        tvResultat = findViewById(R.id.tvResultat);
        btnValider = findViewById(R.id.btnValider);

        // Un seul bouton, son action dépend de l'état
        btnValider.setOnClickListener(v -> boutonClique());

        afficherCarte();
    }

    // Affiche la carte n° position, le compteur et le score
    private void afficherCarte() {
        tvNomPaquet.setText(nom);
        tvQuestion.setText(questions[position]);
        tvCompteur.setText(getString(R.string.compteur_cartes, position + 1, questions.length));
        tvScore.setText(getString(R.string.score_actuel, score));
    }

    // Choisit l'action selon l'état de l'écran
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

    // Vérifie la réponse tapée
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

        // La carte est validée : elle ne peut plus être comptée deux fois
        carteValidee = true;
        if (position < questions.length - 1) {
            btnValider.setText(R.string.bouton_carte_suivante);
        } else {
            btnValider.setText(R.string.bouton_voir_score);
        }
    }

    // Passe à la carte suivante
    private void carteSuivante() {
        position = position + 1;
        carteValidee = false;
        etReponse.setText("");
        tvResultat.setText("");
        btnValider.setText(R.string.bouton_valider);
        afficherCarte();
    }


    private void voirScore() {
        tvResultat.setText(getString(R.string.score_final, score, questions.length));
        btnValider.setText(R.string.bouton_retour_liste);
        scoreAffiche = true;
    }
}