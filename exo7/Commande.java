package exo7;

public class Commande {
    private double montantCommande;
    private Paiement moyenPaiement; // Utilisation du type parent (Polymorphisme)

    public Commande(double montantCommande, Paiement moyenPaiement) {
        this.montantCommande = montantCommande;
        this.moyenPaiement = moyenPaiement;
    }

    public void processPayment() {
        // Appelle la méthode spécifique de l'objet réel lors de l'exécution
        moyenPaiement.effectuerPaiement(montantCommande);
    }
}
