package gest_etudiant;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main {
    public static class Vue extends Application {
        @Override
        public void start(Stage stage) {
            // Formulaire
            TextField cne = new TextField();
            TextField nom = new TextField();
            TextField prenom = new TextField();
            TextField email = new TextField();

            GridPane formulaire = new GridPane();
            formulaire.setHgap(10);
            formulaire.setVgap(10);
            formulaire.addRow(0, new Label("CNE :"), cne);
            formulaire.addRow(1, new Label("Nom :"), nom);
            formulaire.addRow(2, new Label("Prénom :"), prenom);
            formulaire.addRow(3, new Label("Email :"), email);

            // Tableau
            TableView<Etudiant> table = Afficher.creerTableau();

            // Boutons reliés aux traitements
            Button ajouter = new Button("Ajouter");
            Button modifier = new Button("Modifier");
            Button supprimer = new Button("Supprimer");
            ajouter.setOnAction(e -> Ajouter.executer(table, cne, nom, prenom, email));
            modifier.setOnAction(e -> Modifier.executer(table, cne, nom, prenom, email));
            supprimer.setOnAction(e -> Supprimer.executer(table));

            // Clic sur une ligne : remplit le formulaire
            table.getSelectionModel().selectedItemProperty().addListener((obs, ancien, choisi) -> {
                if (choisi != null) {
                    cne.setText(choisi.getcne());
                    nom.setText(choisi.getNom());
                    prenom.setText(choisi.getprenom());
                    email.setText(choisi.getEmail());
                }
            });

            // Assemblage et affichage
            VBox racine = new VBox(10, formulaire, new HBox(10, ajouter, modifier, supprimer), table);
            racine.setStyle("-fx-padding: 15;");
            stage.setTitle("Gestion des étudiants");
            stage.setScene(new Scene(racine, 600, 480));
            stage.show();
        }
    }

    public static void main(String[] args) {
        Application.launch(Vue.class, args);
    }
}