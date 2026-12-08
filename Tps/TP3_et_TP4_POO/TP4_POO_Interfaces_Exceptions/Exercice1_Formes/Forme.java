public interface Forme {

    // Dans une interface, cette constante est automatiquement public static final.
    double PI = 3.14159;

    // Ces méthodes sont automatiquement public abstract.
    double surface();

    double perimetre();

    // Cercle et Rectangle peuvent utiliser cette méthode sans la redéfinir.
    default void afficherInfos() {
        System.out.println("Surface : " + surface() + " ; périmètre : " + perimetre());
    }
}
