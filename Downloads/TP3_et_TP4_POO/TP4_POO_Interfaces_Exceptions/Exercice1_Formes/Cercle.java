public class Cercle implements Forme {

    private double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }

    // Une méthode d'interface est publique : on garde donc public ici.
    @Override
    public double surface() {
        return PI * rayon * rayon;
    }

    @Override
    public double perimetre() {
        return 2 * PI * rayon;
    }
}
