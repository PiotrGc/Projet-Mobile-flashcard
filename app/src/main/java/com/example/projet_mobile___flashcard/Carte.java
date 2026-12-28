package com.example.projet_mobile___flashcard;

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
}
