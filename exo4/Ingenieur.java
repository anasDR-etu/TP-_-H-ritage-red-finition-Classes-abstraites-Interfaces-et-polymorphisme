package exo4;

public class Ingenieur extends Employe {
    private String specialite;

    public Ingenieur(String nom, String prenom, String email, String telephone, double salaire, String specialite) {
        super(nom, prenom, email, telephone, salaire);
        this.specialite = specialite;
    }

    // Redéfinition avec augmentation de 15% 
    @Override
    public double calculerSalire() {
        return salaire * 1.15;
    }

    public String getSpecialite() {
        return specialite;
    }
}
