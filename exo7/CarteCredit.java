package exo7;

public class CarteCredit extends Paiement {
    private String numeroCarte;

    public CarteCredit(String numTransaction, String numeroCarte) {
        super(numTransaction);
        this.numeroCarte = numeroCarte;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement de " + montant + " € effectué par Carte de Crédit (" + numeroCarte + ").");
        System.out.println("Transaction ID : " + numTransaction);
    }
}
