# Tests - FlashRévise

Testeur : Minh. Appareil : émulateur Android .
À remplir avec ce qui est vraiment constaté : `OK` ou `KO`, et une remarque si KO.

## Écran principal (liste)

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 1 | Au lancement, 5 paquets sont affichés avec leur nombre de cartes | [OK / KO] | |
| 2 | Un paquet jamais révisé affiche « Nouveau » | [OK / KO] | |
| 3 | Un clic sur 3 paquets différents ouvre à chaque fois sa révision | [OK / KO] | |
| 4 | Le bouton « + Ajouter une carte » ouvre le formulaire | [OK / KO] | |

## Écran de révision

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 5 | La question, le compteur « Carte x sur n » et le score s'affichent | [OK / KO] | |
| 6 | Valider avec un champ vide affiche un message d'erreur | [OK / KO] | |
| 7 | Une bonne réponse affiche « Bonne réponse » et le score augmente | [OK / KO] | |
| 8 | Une mauvaise réponse affiche la bonne réponse, le score ne bouge pas | [OK / KO] | |
| 9 | Majuscules ignorées (« EXTENDS » est accepté) | [OK / KO] | |
| 10 | Sur la dernière carte, le bouton devient « Voir le score » | [OK / KO] | |
| 11 | L'écran de fin affiche « Votre score : x sur n » puis « Retour à la liste » | [OK / KO] | |
| 12 | Une carte ne peut pas être comptée deux fois (cliquer plusieurs fois sur le bouton) | [OK / KO] | |
| 13 | Retour à la liste : le paquet affiche son score à la place de « Nouveau » | [OK / KO] | |
| 14 | Une 2e révision moins bonne ne remplace pas le meilleur score | [OK / KO] | |

## Formulaire d'ajout

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 15 | Question vide : message d'erreur, rien n'est enregistré | [OK / KO] | |
| 16 | Réponse vide : message d'erreur, rien n'est enregistré | [OK / KO] | |
| 17 | Tout rempli : message de confirmation et retour à la liste | [OK / KO] | |
| 18 | Le nombre de cartes du paquet choisi augmente | [OK / KO] | |
| 19 | La carte ajoutée apparaît dans la révision du paquet | [OK / KO] | |

## Sauvegarde

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 20 | Fermer l'application depuis les applications récentes, la relancer : les scores sont toujours là | [OK / KO] | |
| 21 | Même test : les cartes ajoutées sont toujours là | [OK / KO] | |

## Rotation de l'écran

| N° | Test | Résultat | Remarque |
|---|---|---|---|
| 22 | Liste en paysage : tout est visible, le bouton d'ajout est accessible | [OK / KO] | |
| 23 | Révision, au milieu d'une série : même carte et même score après rotation | [OK / KO] | |
| 24 | Révision, après une réponse validée : le message et le bouton sont conservés | [OK / KO] | |
| 25 | Révision, sur l'écran de fin : le score final est conservé | [OK / KO] | |
| 26 | Révision en paysage : le bouton est visible ou accessible | [OK / KO] | |
| 27 | Formulaire en paysage : le bouton « Enregistrer la carte » est accessible | [OK / KO] | |
| 28 | Formulaire : le texte déjà saisi est conservé après rotation | [OK / KO] | |

## Problèmes trouvés

| Écran | Ce que j'ai fait | Ce qui s'est passé | Corrigé ? |
|---|---|---|---|
|  | | | |