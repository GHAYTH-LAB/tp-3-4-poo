public class MainClass {

    public static void main(String[] args) {

        Etagere etagere = new Etagere();

        try {
            etagere.ajouteLivre(new Livre("Java pour les nuls"));
            etagere.ajouteLivre(new Livre("Clean Code"));
            etagere.ajouteLivre(new Livre("Design Patterns"));   // l'étagère est déjà pleine
            System.out.println("Ce message ne s'affichera pas.");
        } catch (EtagerePleineException e) {
            System.out.println("Impossible d'ajouter ce livre : " + e.getMessage());
        }

        System.out.println("Le programme est terminé.");
    }
}
