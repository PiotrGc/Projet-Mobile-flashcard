package com.example.projet_mobile___flashcard;

import java.util.ArrayList;

public class Paquet {
    private final String nom;
    private final ArrayList<Carte> cartes;

    public Paquet(String nom, ArrayList<Carte> cartes) {
        this.nom = nom;
        this.cartes = cartes;
    }

    public String getNom() {
        return nom;
    }

    public ArrayList<Carte> getCartes() {
        return cartes;
    }

    // Paquets de départ de l'application
    public static ArrayList<Paquet> creerExemples() {
        ArrayList<Carte> cartesJava = new ArrayList<>();
        cartesJava.add(new Carte("Quel mot-clé permet à une classe d'hériter d'une autre classe ?", "extends"));
        cartesJava.add(new Carte("Quel mot-clé crée un nouvel objet ?", "new"));

        ArrayList<Carte> cartesAnglais = new ArrayList<>();
        cartesAnglais.add(new Carte("Comment traduit-on « chat » en anglais ?", "cat"));
        cartesAnglais.add(new Carte("Comment traduit-on « maison » en anglais ?", "house"));

        ArrayList<Carte> cartesArt = new ArrayList<>();
        cartesArt.add(new Carte("Qui a peint La Joconde ?", "Léonard de Vinci"));
        cartesArt.add(new Carte("Qui a peint Guernica ?", "Picasso"));

        ArrayList<Carte> cartesReseaux = new ArrayList<>();
        cartesReseaux.add(new Carte("Combien de couches compte le modèle OSI ?", "7"));
        cartesReseaux.add(new Carte("Quel est le numéro de la couche réseau ?", "3"));

        ArrayList<Carte> cartesPython = new ArrayList<>();
        cartesPython.add(new Carte("Quel mot-clé permet de créer une fonction ?", "def"));
        cartesPython.add(new Carte("Quelle fonction affiche un texte ?", "print"));

        ArrayList<Paquet> paquets = new ArrayList<>();
        paquets.add(new Paquet("Java : bases de la POO", cartesJava));
        paquets.add(new Paquet("Anglais : vocabulaire", cartesAnglais));
        paquets.add(new Paquet("Histoire de l'art", cartesArt));
        paquets.add(new Paquet("Réseaux : modèle OSI", cartesReseaux));
        paquets.add(new Paquet("Python : les bases", cartesPython));
        return paquets;
    }
}
