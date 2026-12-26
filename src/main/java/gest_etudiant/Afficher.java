package gest_etudiant;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;
import java.util.function.Function;

public class Afficher {
    // Crée le tableau avec ses 4 colonnes
    public static TableView<Etudiant> creerTableau() {
        TableView<Etudiant> table = new TableView<>();
        table.getColumns().add(colonne("CNE", Etudiant::getcne));
        table.getColumns().add(colonne("Nom", Etudiant::getNom));
        table.getColumns().add(colonne("Prénom", Etudiant::getprenom));
        table.getColumns().add(colonne("Email", Etudiant::getEmail));
        return table;
    }

    // Crée une colonne 
    private static TableColumn<Etudiant, String> colonne(String titre, Function<Etudiant, String> valeur) {
        TableColumn<Etudiant, String> col = new TableColumn<>(titre);
        col.setCellValueFactory(c -> new SimpleStringProperty(valeur.apply(c.getValue())));
        col.setPrefWidth(140);
        return col;
    }
}