package exo6;

public class Utilisateur {
    private String nom;

    public Utilisateur(String nom) {
        this.nom = nom;
    }

    public void emprunterObjet(Empruntable objet) {
        System.out.print(nom + " tente d'emprunter : ");
        objet.emprunter(); 
    }
}
