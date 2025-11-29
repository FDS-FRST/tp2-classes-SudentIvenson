public class Quadrilatere {

    // --- Attributs ---
    private double longueur;
    private double largeur;

    // --- Constructeur par défaut ---
    public Quadrilatere() {
        this.longueur = 1.0;  // valeur par défaut
        this.largeur = 1.0;   // valeur par défaut
    }

    // --- Constructeur avec paramètres ---
    public Quadrilatere(double longueur, double largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    // --- Méthode pour calculer la surface ---
    public double surface() {
        return longueur * largeur;
    }

    // --- Méthode pour calculer le périmètre ---
    public double perimetre() {
        return 2 * (longueur + largeur);
    }

    // --- Méthode d'affichage ---
    public void afficher() {
        System.out.println("Longueur : " + longueur);
        System.out.println("Largeur  : " + largeur);
        System.out.println("Surface  : " + surface());
        System.out.println("Périmètre: " + perimetre());
        System.out.println("--------------------------------------");
    }
}
