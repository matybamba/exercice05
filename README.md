Exercice 05 – Pièces d’échecs en Java
Objectif du projet
Ce projet a pour but de mettre en pratique les notions de programmation orientée objet (POO) en Java.
À travers la modélisation de pièces d’échecs, on apprend à utiliser :

Les classes et leurs attributs

L’héritage entre classes

La redéfinition de méthodes

Le principe de polymorphisme

Explication des classes
1. Position
La classe Position représente une case de l’échiquier.
Elle contient deux attributs principaux :

row : la ligne

column : la colonne

Chaque pièce utilise une Position pour savoir où elle se trouve sur l’échiquier et pour vérifier si un déplacement est valide.

2. Piece
Piece est une classe abstraite.
Elle définit la base commune à toutes les pièces :

Un attribut position qui indique la case actuelle de la pièce.

Une méthode abstraite isValidMove(Position newPosition) que chaque pièce doit redéfinir selon ses propres règles de déplacement.

Cette classe ne peut pas être instanciée directement, mais elle sert de modèle pour les autres.

3. Rook (Tour)
La classe Rook hérite de Piece.
Elle redéfinit la méthode isValidMove pour valider les déplacements :

Horizontaux (même ligne, colonne différente)

Verticaux (même colonne, ligne différente)

En résumé, la Tour se déplace en ligne droite.

4. Bishop (Fou)
La classe Bishop hérite aussi de Piece.
Elle redéfinit isValidMove pour valider les déplacements :

Diagonaux (la différence entre les lignes est égale à la différence entre les colonnes)

Le Fou se déplace uniquement en diagonale.

5. Queen (Reine)
La classe Queen combine les règles de la Tour et du Fou.
Elle redéfinit isValidMove pour valider les déplacements :

Horizontaux et verticaux (comme la Tour)

Diagonaux (comme le Fou)

La Reine est donc la pièce la plus puissante, car elle peut se déplacer dans toutes ces directions.
