package exo7;

public abstract class Paiement {
    protected String numTransaction;

    public Paiement(String numTransaction) {
        this.numTransaction = numTransaction;
    }

    // Méthode abstraite à implémenter par les classes dérivées 
    public abstract void effectuerPaiement(double montant);
}
