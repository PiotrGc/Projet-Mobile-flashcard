# Tests - FlashRévise

Testeur : Rabah, le 1er janvier 2027. Appareil : émulateur Pixel 7, API 37.2.
À remplir avec ce qui est vraiment constaté : `OK` ou `KO`, et une remarque si KO.

## Écran principal (liste)

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 1 | Au lancement, 5 paquets sont affichés avec leur nombre de cartes | OK | |
| 2 | Un paquet jamais révisé affiche « Nouveau » | OK | |
| 3 | Un clic sur 3 paquets différents ouvre à chaque fois sa révision | OK | |
| 4 | Le bouton « + Ajouter une carte » ouvre le formulaire | OK | |

## Écran de révision

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 5 | La question, le compteur « Carte x sur n » et le score s'affichent | OK | |
| 6 | Valider avec un champ vide affiche un message d'erreur | OK | |
| 7 | Une bonne réponse affiche « Bonne réponse » et le score augmente | OK | |
| 8 | Une mauvaise réponse affiche la bonne réponse, le score ne bouge pas | OK | |
| 9 | Majuscules ignorées (« EXTENDS » est accepté) | OK | |
| 10 | Sur la dernière carte, le bouton devient « Voir le score » | OK | |
| 11 | L'écran de fin affiche « Votre score : x sur n » puis « Retour à la liste » | OK | |
| 12 | Une carte ne peut pas être comptée deux fois (cliquer plusieurs fois sur le bouton) | OK | |
| 13 | Retour à la liste : le paquet affiche son score à la place de « Nouveau » | OK | |
| 14 | Une 2e révision moins bonne ne remplace pas le meilleur score | OK | |

## Formulaire d'ajout

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 15 | Question vide : message d'erreur, rien n'est enregistré | OK | |
| 16 | Réponse vide : message d'erreur, rien n'est enregistré | OK | |
| 17 | Tout rempli : message de confirmation et retour à la liste | OK | |
| 18 | Le nombre de cartes du paquet choisi augmente | OK | |
| 19 | La carte ajoutée apparaît dans la révision du paquet | OK | |

## Sauvegarde

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 20 | Fermer l'application depuis les applications récentes, la relancer : les scores sont toujours là | OK | |
| 21 | Même test : les cartes ajoutées sont toujours là | OK | |

## Rotation de l'écran

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 22 | Liste en paysage : tout est visible, le bouton d'ajout est accessible | OK | |
| 23 | Révision, au milieu d'une série : même carte et même score après rotation | OK | |
| 24 | Révision, après une réponse validée : le message et le bouton sont conservés | OK | |
| 25 | Révision, sur l'écran de fin : le score final est conservé | OK | |
| 26 | Révision en paysage : le bouton est visible ou accessible | OK | |
| 27 | Formulaire en paysage : le bouton « Enregistrer la carte » est accessible | OK | |
| 28 | Formulaire : le texte déjà saisi est conservé après rotation | OK | |

## Problèmes trouvés

| Écran | Ce que j'ai fait | Ce qui s'est passé | Corrigé ? |
|---|---|---|---|
| Aucun | | | |