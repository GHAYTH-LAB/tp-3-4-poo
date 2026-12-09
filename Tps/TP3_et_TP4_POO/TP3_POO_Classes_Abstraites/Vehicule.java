public abstract class Vehicule {

    protected String immatriculation;
    protected String marque;

    // Compteur partagé par tous les véhicules créés
    public static int nbVehicules = 0;

    // Une classe abstraite peut avoir un constructeur : il est appelé par super(...)
    // depuis les constructeurs des sous-classes.
    public Vehicule(String immatriculation, String marque) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        nbVehicules++;
    }

    @Override
    public String toString() {
        return "Immatriculation : " + immatriculation + ", Marque : " + marque;
    }

    // Méthodes abstraites : le contrat que chaque sous-classe concrète doit remplir
    public abstract double calculerCoutLocation(int nbJours);

    public abstract void afficherDetails();

    // Méthode concrète qui s'appuie sur les méthodes abstraites (patron de méthode)
    public void afficherFacture(int nbJours) {
        afficherDetails();
        System.out.println("Coût total pour " + nbJours + " jour(s) : "
                + calculerCoutLocation(nbJours) + " DT");
    }
}
