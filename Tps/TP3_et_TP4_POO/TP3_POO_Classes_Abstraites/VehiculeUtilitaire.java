// Doit être abstraite : elle n'implémente aucune des deux méthodes abstraites héritées.
public abstract class VehiculeUtilitaire extends Vehicule {

    protected double chargeMaxKg;

    public VehiculeUtilitaire(String immatriculation, String marque, double chargeMaxKg) {
        super(immatriculation, marque);
        this.chargeMaxKg = chargeMaxKg;
    }

    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= chargeMaxKg;
    }
}
