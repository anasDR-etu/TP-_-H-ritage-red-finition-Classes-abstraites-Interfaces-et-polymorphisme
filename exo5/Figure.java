package exo5;

public abstract class Figure {
    protected String nom;

    public Figure(String nom) {
        this.nom = nom;
    }

    // Méthodes abstraites à implémenter par les sous-classes
    public abstract double calculerAire();
    public abstract double calculerPerimetre();

    // Méthode concrète pour afficher les informations
    public void afficherDetails() {
        System.out.println("Figure : " + nom); 
        System.out.println("Aire : " + calculerAire()); 
        System.out.println("Périmètre : " + calculerPerimetre()); 
        System.out.println("---------------------------");
    }
}
