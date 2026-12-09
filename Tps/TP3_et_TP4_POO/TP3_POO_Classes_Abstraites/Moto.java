public class Moto extends Vehicule {

    private int cylindree;

    public Moto(String immatriculation, String marque, int cylindree) {
        super(immatriculation, marque);
        this.cylindree = cylindree;
    }

    @Override
    public double calculerCoutLocation(int nbJours) {
        return 50 * nbJours;
    }

    @Override
    public void afficherDetails() {
        System.out.println("[Moto] " + toString() + ", Cylindrée : " + cylindree + " cc");
    }
}
