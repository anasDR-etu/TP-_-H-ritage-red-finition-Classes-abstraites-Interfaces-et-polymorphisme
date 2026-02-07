package exo3;

public class Vehicule {
    protected String nom;
    protected double prix;

    public Vehicule(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    // Affiche un son générique
    public void emettreSon() {
        System.out.println("Le véhicule émet un son inconnu.");
    }

    // Affiche les informations de base
    public void afficherInformations() {
        System.out.print("Nom: " + nom + ", Prix: " + prix + " DH");
    }
}
