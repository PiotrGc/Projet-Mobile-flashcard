package com.example.projet_mobile___flashcard;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private final ArrayList<Paquet> paquets = new ArrayList<>();
    private PaquetAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // La liste : un paquet par ligne, de haut en bas
        RecyclerView rvPaquets = findViewById(R.id.rvPaquets);
        rvPaquets.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PaquetAdapter(paquets);
        rvPaquets.setAdapter(adapter);

        Button btnAjouterCarte = findViewById(R.id.btnAjouterCarte);
        btnAjouterCarte.setOnClickListener(v -> startActivity(new Intent(this, AjoutCarteActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        paquets.clear();
        paquets.addAll(Paquet.creerExemples());
        Stockage.chargerDans(this, paquets);
        adapter.notifyDataSetChanged();
    }
}