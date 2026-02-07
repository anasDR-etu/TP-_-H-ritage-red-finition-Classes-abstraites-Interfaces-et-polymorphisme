package exo4;

public class Manager extends Employe {
    private String service;

    public Manager(String nom, String prenom, String email, String telephone, double salaire, String service) {
        super(nom, prenom, email, telephone, salaire);
        this.service = service;
    }

    // Redéfinition avec augmentation de 20% 
    @Override
    public double calculerSalire() {
        return salaire * 1.20;
    }

    public String getService() {
        return service;
    }
}
