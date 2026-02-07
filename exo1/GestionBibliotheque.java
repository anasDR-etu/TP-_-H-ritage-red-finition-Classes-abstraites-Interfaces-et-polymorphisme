package exo1;
public class GestionBibliotheque {
    public static void main(String[] args) {
       
        Adherent adh = new Adherent("Doe", "John", "john@mail.com", "0601020304", 25, "AD-999");
        

        Auteur aut = new Auteur("LALO", "SALAMANCA", "lalo@salamanco.mex", "N/A", 83, "AUT-501");
        Livre livre = new Livre(152468, "LA VIDA", aut);
   
        System.out.println("--- Adherent Info ---");
        System.out.println(adh.toString());
        
        System.out.println("\n--- Book Info ---");
        System.out.println(livre.toString());
    }
}
