public class MainClass {

    public static void main(String[] args) {

        // Impossible de créer une Forme directement : une interface ne s'instancie pas.

        Forme[] formes = new Forme[2];
        formes[0] = new Cercle(2);
        formes[1] = new Rectangle(3, 4);

        for (Forme f : formes) {
            f.afficherInfos();   // La bonne méthode s'applique selon la forme.
        }
    }
}
