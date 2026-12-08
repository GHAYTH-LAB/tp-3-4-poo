public class Etagere {

    public static final int CAPACITE_MAX = 2;

    private Livre[] livres = new Livre[CAPACITE_MAX];
    private int compteur = 0;

    public void ajouteLivre(Livre livre) throws EtagerePleineException {
        if (compteur >= CAPACITE_MAX) {
            throw new EtagerePleineException(
                    "Etagère pleine : impossible d'ajouter le livre \"" + livre.getTitre() + "\"");
        }
        livres[compteur++] = livre;
        System.out.println("Le livre « " + livre.getTitre() + " » a trouvé sa place.");
    }
}
