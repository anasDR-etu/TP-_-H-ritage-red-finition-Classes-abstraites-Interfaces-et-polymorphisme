package exo4;

public abstract class Employe {
    // Attributs de base
    protected String nom;
    protected String prenom;
    protected String email;
    protected String telephone;
    protected double salaire;

    // Constructeur sans paramètres
    public Employe() {
    }

    // Constructeur avec paramètres
    public Employe(String nom, String prenom, String email, String telephone, double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.salaire = salaire;
    }

    // Méthode abstraite pour le calcul du salaire
    public abstract double calculerSalire();
}
