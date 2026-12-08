package com.example.projet_mobile___flashcard;

import java.util.ArrayList;

/**
 * Une carte de révision : une question et sa réponse.
 */
public class Carte {
    private final String question;
    private final String reponse;

    public Carte(String question, String reponse) {
        this.question = question;
        this.reponse = reponse;
    }

    public String getQuestion() {
        return question;
    }

    public String getReponse() {
        return reponse;
    }

    /**
     * Crée 5 cartes d'exemple. Servira à remplir le RecyclerView en séance 2.
     */
    public static ArrayList<Carte> creerExemples() {
        ArrayList<Carte> cartes = new ArrayList<>();
        cartes.add(new Carte("Quel mot-clé permet à une classe d'hériter d'une autre classe ?", "extends"));
        cartes.add(new Carte("Quel mot-clé crée un nouvel objet ?", "new"));
        cartes.add(new Carte("Comment traduit-on « chat » en anglais ?", "cat"));
        cartes.add(new Carte("Qui a peint La Joconde ?", "Léonard de Vinci"));
        cartes.add(new Carte("Combien de couches compte le modèle OSI ?", "7"));
        return cartes;
    }
}
