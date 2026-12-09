public class MainClass {

    public static void main(String[] args) {

        // Question 2 : décommenter la ligne suivante provoque une erreur de compilation :
        // "Vehicule is abstract; cannot be instantiated"
        // Vehicule v = new Vehicule("123 TU 4567", "Renault");

        Vehicule[] flotte = new Vehicule[4];
        flotte[0] = new Voiture("123 TU 4567", "Renault", 5);
        flotte[1] = new Moto("456 TU 8910", "Yamaha", 600);
        flotte[2] = new Camion("789 TU 1112", "Isuzu", 2000);
        flotte[3] = new Voiture("321 TU 9876", "Peugeot", 4);

        int nbJours = 5;
        double total = 0;

        System.out.println("===== Factures =====");
        for (Vehicule v : flotte) {
            v.afficherFacture(nbJours);   // liaison dynamique
            total += v.calculerCoutLocation(nbJours);
            System.out.println();
        }

        System.out.println("Coût total de la flotte pour " + nbJours + " jours : " + total + " DT");
        System.out.println("Nombre de véhicules créés : " + Vehicule.nbVehicules);

        // Question 11 : peutTransporter n'existe que dans VehiculeUtilitaire
        // => il faut tester le type réel (instanceof) puis faire un cast.
        System.out.println("\n===== Test peutTransporter(500) =====");
        for (int i = 0; i < flotte.length; i++) {
            if (flotte[i] instanceof Camion) {
                Camion c = (Camion) flotte[i];
                System.out.println(c.toString() + " peut transporter 500 kg ? "
                        + c.peutTransporter(500));
            }
        }
    }
}
