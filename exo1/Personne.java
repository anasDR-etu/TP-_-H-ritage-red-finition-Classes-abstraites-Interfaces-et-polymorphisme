package exo1;

public class Personne {
    private String nom, prenom, email, tel; 
    private int age; 

    public Personne(String nom, String prenom, String email, String tel, int age) { 
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.tel = tel;
        this.age = age;
    }

    @Override
    public String toString() { 
        return "Nom: " + nom + ", Prenom: " + prenom + ", Email: " + email + ", Tel: " + tel + ", Age: " + age;
    }
}
