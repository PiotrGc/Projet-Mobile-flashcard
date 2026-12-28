package com.example.projet_mobile___flashcard;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PaquetAdapter extends RecyclerView.Adapter<PaquetAdapter.PaquetViewHolder> {

    private final ArrayList<Paquet> paquets;

    public PaquetAdapter(ArrayList<Paquet> paquets) {
        this.paquets = paquets;
    }

    // Le ViewHolder garde les vues d'UNE ligne
    public static class PaquetViewHolder extends RecyclerView.ViewHolder {
        final TextView tvNom;
        final TextView tvNombreCarte;
        final TextView tvScore;

        public PaquetViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNom = itemView.findViewById(R.id.tvNomPaquetItem);
            tvNombreCarte = itemView.findViewById(R.id.tvNbCartesItem);
            tvScore = itemView.findViewById(R.id.tvScoreItem);
        }
    }

    // 1. Créer une ligne vide à partir de item_paquet.xml
    @NonNull
    @Override
    public PaquetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vue = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_paquet, parent, false);
        return new PaquetViewHolder(vue);
    }

    // 2. Remplir la ligne n° position avec le paquet n° position
    @Override
    public void onBindViewHolder(@NonNull PaquetViewHolder holder, int position) {
        Paquet paquet = paquets.get(position);
        Context context = holder.itemView.getContext();
        int nbCartes = paquet.getCartes().size();

        holder.tvNom.setText(paquet.getNom());
        holder.tvNombreCarte.setText(context.getString(R.string.nombre_cartes, nbCartes));

        // Meilleur score enregistré par la révision (-1 = jamais révisé)
        int meilleur = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                .getInt("meilleur_" + paquet.getNom(), -1);
        if (meilleur == -1) {
            holder.tvScore.setText(R.string.paquet_nouveau);
        } else {
            holder.tvScore.setText(context.getString(R.string.meilleur_score, meilleur, nbCartes));
        }

        // Au clic : on ouvre la révision de ce paquet
        holder.itemView.setOnClickListener(v -> ouvrirRevision(context, paquet));
    }

    // L'Intent ne transporte pas d'objets Carte : on fait 2 tableaux de textes
    private void ouvrirRevision(Context context, Paquet paquet) {
        ArrayList<Carte> cartes = paquet.getCartes();
        String[] questions = new String[cartes.size()];
        String[] reponses = new String[cartes.size()];
        for (int i = 0; i < cartes.size(); i++) {
            questions[i] = cartes.get(i).getQuestion();
            reponses[i] = cartes.get(i).getReponse();
        }

        Intent intent = new Intent(context, RevisionActivity.class);
        intent.putExtra(RevisionActivity.EXTRA_NOM, paquet.getNom());
        intent.putExtra(RevisionActivity.EXTRA_QUESTIONS, questions);
        intent.putExtra(RevisionActivity.EXTRA_REPONSES, reponses);
        context.startActivity(intent);
    }

    // 3. Nombre de lignes de la liste
    @Override
    public int getItemCount() {
        return paquets.size();
    }
}
