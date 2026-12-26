package gest_etudiant;

//class etudiant
public class Etudiant {
    private String nom;
    private String email;
    private String cne;
    private String prenom;

    public Etudiant(String nom, String email, String prenom, String cne) {
        this.nom = nom;
        this.email = email;
        this.prenom = prenom;
        this.cne = cne;
    }

    // Lecture des valeurs
    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getcne() { return cne; }
    public String getprenom() { return prenom; }

    // Modification des valeurs
    public void setNom(String nom) { this.nom = nom; }
    public void setEmail(String email) { this.email = email; }
    public void setcne(String email) { this.cne = cne; }
    public void setprenom(String email) { this.prenom = prenom; }

}