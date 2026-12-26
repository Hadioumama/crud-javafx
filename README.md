# Gestion des étudiants
 
Application de bureau simple en JavaFX qui permet de gérer une liste d’étudiants (CRUD).
 
## Fonctionnalités
 
- **Ajouter** un étudiant (CNE, nom, prénom, email)
- **Afficher** les étudiants dans un tableau
- **Modifier** l’étudiant sélectionné
- **Supprimer** l’étudiant sélectionné
 
Les données sont gardées en mémoire : elles sont perdues à la fermeture de l’application.
 
## Technologies
 
- Java 21
- JavaFX 21
- Maven
 
## Structure du projet
 
Les fichiers se trouvent dans `src/main/java/gest_etudiant/`.
 
| Fichier | Rôle |
|---|---|
| `Etudiant.java` | Modèle représentant un étudiant |
| `Afficher.java` | Création du tableau |
| `Ajouter.java` | Ajout d’un étudiant |
| `Modifier.java` | Modification d’un étudiant |
| `Supprimer.java` | Suppression d’un étudiant |
| `Main.java` | Interface et lancement de l’application |
 
## Lancer l’application
 
Prérequis : JDK 21, Maven et une connexion Internet au premier lancement.
 
```
mvn clean javafx:run
```
 
## Utilisation
 
1. Remplissez les quatre champs, puis cliquez sur **Ajouter**.
2. Cliquez sur une ligne, changez les valeurs, puis cliquez sur **Modifier**.
3. Sélectionnez une ligne, puis cliquez sur **Supprimer**.
 
