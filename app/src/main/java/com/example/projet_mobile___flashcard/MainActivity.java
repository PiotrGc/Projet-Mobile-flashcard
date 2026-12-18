package com.example.projet_mobile___flashcard;

import android.os.Bundle;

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

        // Les 5 paquets d'exemple
        paquets.addAll(Paquet.creerExemples());

        // La liste : un paquet par ligne, de haut en bas
        RecyclerView rvPaquets = findViewById(R.id.rvPaquets);
        rvPaquets.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PaquetAdapter(paquets);
        rvPaquets.setAdapter(adapter);
    }
}