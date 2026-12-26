package gest_etudiant;

import javafx.scene.control.*;

public class Modifier {
    public static void executer(TableView<Etudiant> table, TextField cne, TextField nom,
                                TextField prenom, TextField email) {
        Etudiant choisi = table.getSelectionModel().getSelectedItem();
        if (choisi == null || cne.getText().isBlank() || nom.getText().isBlank()
                || prenom.getText().isBlank() || email.getText().isBlank()) return;

        choisi.setcne(cne.getText());
        choisi.setNom(nom.getText());
        choisi.setprenom(prenom.getText());
        choisi.setEmail(email.getText());
        table.refresh(); // actualise l'affichage
    }
}