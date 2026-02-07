package exo7;


public class PayPal extends Paiement {
    private String email;

    public PayPal(String numTransaction, String email) {
        super(numTransaction);
        this.email = email;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement de " + montant + " € effectué via PayPal (Compte: " + email + ").");
        System.out.println("Transaction ID : " + numTransaction);
    }
}
