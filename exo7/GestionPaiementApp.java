package exo7;

public class GestionPaiementApp {
    public static void main(String[] args) {
        // Création des moyens de paiement
        Paiement carte = new CarteCredit("TXN-2025-001", "4500-1234-5678-9012");
        Paiement paypal = new PayPal("TXN-2025-002", "client@exemple.com");

        // Création des commandes avec différents moyens de paiement 
        Commande commande1 = new Commande(150.75, carte);
        Commande commande2 = new Commande(45.00, paypal);

        // Traitement des paiements
        System.out.println("--- Traitement Commande 1 ---");
        commande1.processPayment();

        System.out.println("\n--- Traitement Commande 2 ---");
        commande2.processPayment();
    }
}
