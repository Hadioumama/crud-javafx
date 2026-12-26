package gest_etudiant;

import javafx.scene.control.*;

public class Ajouter {
    public static void executer(TableView<Etudiant> table, TextField cne, TextField nom,
                                TextField prenom, TextField email) {
        // Refuse les champs vides
        if (cne.getText().isBlank() || nom.getText().isBlank()
                || prenom.getText().isBlank() || email.getText().isBlank()) return;

        // Ordre du constructeur : nom, email, prenom, cne
        table.getItems().add(new Etudiant(nom.getText(), email.getText(),
                                          prenom.getText(), cne.getText()));
        cne.clear();
        nom.clear();
        prenom.clear();
        email.clear();
    }
}