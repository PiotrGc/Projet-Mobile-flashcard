package com.example.projet_mobile___flashcard;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

// Sauvegarde des cartes ajoutées
public class Stockage {
    private static final String PREFS = "app_prefs";
    private static final String CLE_CARTES = "cartes";

    public static void ajouter(Context context, String nomPaquet, Carte carte) {
        JSONArray tableau = lire(context);
        JSONObject objet = new JSONObject();
        try {
            objet.put("paquet", nomPaquet);
            objet.put("question", carte.getQuestion());
            objet.put("reponse", carte.getReponse());
        } catch (JSONException e) {
            return;
        }
        tableau.put(objet);
        enregistrer(context, tableau);
    }

    // Remet les cartes sauvegardées dans leurs paquets
    public static void chargerDans(Context context, ArrayList<Paquet> paquets) {
        JSONArray tableau = lire(context);
        try {
            for (int i = 0; i < tableau.length(); i++) {
                JSONObject objet = tableau.getJSONObject(i);
                String nomPaquet = objet.getString("paquet");
                Carte carte = new Carte(objet.getString("question"), objet.getString("reponse"));
                for (Paquet unPaquet : paquets) {
                    if (unPaquet.getNom().equals(nomPaquet)) {
                        unPaquet.getCartes().add(carte);
                    }
                }
            }
        } catch (JSONException e) {
            return;
        }
    }

    private static JSONArray lire(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String json = prefs.getString(CLE_CARTES, "[]");
        try {
            return new JSONArray(json);
        } catch (JSONException e) {
            return new JSONArray();
        }
    }

    private static void enregistrer(Context context, JSONArray tableau) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        prefs.edit().putString(CLE_CARTES, tableau.toString()).apply();
    }
}