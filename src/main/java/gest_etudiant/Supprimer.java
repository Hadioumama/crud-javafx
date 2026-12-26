package gest_etudiant;

import javafx.scene.control.*;

public class Supprimer {
    public static void executer(TableView<Etudiant> table) {
        Etudiant choisi = table.getSelectionModel().getSelectedItem();
        if (choisi != null) table.getItems().remove(choisi);
    }
}