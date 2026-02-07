package exo5;

public class TestFigures {
    public static void main(String[] args) {
        // Création des objets de différentes figures géométriques 
        Figure monCercle = new Cercle("Cercle A", 5.0);
        Figure monRectangle = new Rectangle("Rectangle B", 4.0, 10.0);

        // Affichage des détails via la méthode de la classe de base 
        monCercle.afficherDetails();
        monRectangle.afficherDetails();
    }
}
