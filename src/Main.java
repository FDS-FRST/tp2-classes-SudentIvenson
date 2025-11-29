public class Main {
    public static void main(String[] args) {

        // 1ere instance → constructeur par défaut
        Quadrilatere q1 = new Quadrilatere();

        // 2ème instance → constructeur avec paramètres
        Quadrilatere q2 = new Quadrilatere(5.0, 3.0);

        // Affichage des résultats
        System.out.println("Quadrilatère 1 (par défaut)");
        q1.afficher();

        System.out.println("Quadrilatère 2 (paramètres)");
        q2.afficher();
    }
}
