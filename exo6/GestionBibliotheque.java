package exo6;

public class GestionBibliotheque { 
    public static void main(String[] args) {
        // Création des instances 
        Livre livre1 = new Livre("L'Étranger", "Albert Camus");
        DVD dvd1 = new DVD("Inception", "Christopher Nolan");
        Utilisateur user = new Utilisateur("Yassine");

        System.out.println("--- Début des opérations ---");
        
        // Emprunter des objets 
        user.emprunterObjet(livre1);
        user.emprunterObjet(dvd1);
        
        // Retourner un objet 
        System.out.println("\n--- Retour d'objet ---");
        livre1.retourner();
        
        // Vérification du nouvel état
        System.out.println("\n--- Nouvelle tentative ---");
        user.emprunterObjet(livre1);
    }
}
