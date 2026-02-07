package exo4;

public class GestionSalairesApp {
    public static void main(String[] args) {
        // Instanciation d'un ingénieur 
        Ingenieur ing = new Ingenieur("Alami", "Sami", "sami@dev.ma", "0612345678", 12000, "Développement Mobile");

        // Instanciation d'un manager 
        Manager man = new Manager("Benani", "Houda", "houda@dev.ma", "0687654321", 18000, "Ressources Humaines");

        // Affichage des informations
        System.out.println("--- Informations de l'Ingénieur ---");
        System.out.println("Nom: " + ing.nom + " " + ing.prenom);
        System.out.println("Salaire initial: " + ing.salaire + " DH");
        System.out.println("Salaire après augmentation (15%): " + ing.calculerSalire() + " DH");
        System.out.println("Spécialité: " + ing.getSpecialite());

        System.out.println("\n--- Informations du Manager ---");
        System.out.println("Nom: " + man.nom + " " + man.prenom);
        System.out.println("Salaire initial: " + man.salaire + " DH");
        System.out.println("Salaire après augmentation (20%): " + man.calculerSalire() + " DH");
        System.out.println("Service: " + man.getService());
    }
}
