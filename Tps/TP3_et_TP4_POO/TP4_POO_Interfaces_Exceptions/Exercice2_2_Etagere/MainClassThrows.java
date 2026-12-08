public class MainClassThrows {

    public static void main(String[] args) throws EtagerePleineException {
        Etagere etagere = new Etagere();
        etagere.ajouteLivre(new Livre("Java pour les nuls"));
        etagere.ajouteLivre(new Livre("Clean Code"));
        etagere.ajouteLivre(new Livre("Design Patterns"));
        System.out.println("Ce message ne s'affichera pas.");
    }
}
