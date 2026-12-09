// Camion est concrète : elle implémente les DEUX méthodes abstraites de Vehicule
// (calculerCoutLocation et afficherDetails), qui n'étaient pas implémentées plus haut.
public class Camion extends VehiculeUtilitaire {

    public Camion(String immatriculation, String marque, double chargeMaxKg) {
        super(immatriculation, marque, chargeMaxKg);
    }

    @Override
    public double calculerCoutLocation(int nbJours) {
        return (120 + 0.05 * chargeMaxKg) * nbJours;
    }

    @Override
    public void afficherDetails() {
        System.out.println("[Camion] " + toString() + ", Charge max : " + chargeMaxKg + " kg");
    }
}
