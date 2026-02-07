package exo3;

public class TestVehicule {
    public static void main(String[] args) {
        // Création des objets 
        Voiture v = new Voiture("Golf", 250000, "Série 7", 2022);
        Moto m = new Moto("Kawasaki", 120000, "Ninja", 650);
        Avion a = new Avion("Boeing", 500000000, "Air France", 900);

        // Test de la méthode emettreSon() 
        System.out.println("--- Test des Sons ---");
        v.emettreSon();
        m.emettreSon();
        a.emettreSon();

        // Affichage des informations complètes
        System.out.println("\n--- Informations Détaillées ---");
        v.afficherInformations();
        m.afficherInformations();
        a.afficherInformations();
    }
}
