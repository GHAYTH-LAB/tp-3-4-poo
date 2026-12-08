public class MainClass {

    public static void main(String[] args) {

        // Partie A : pour voir une exception sans la gérer, décommentez
        // une seule ligne à la fois :
        //
        // int a = 10 / 0;                       // java.lang.ArithmeticException
        // int[] t = new int[3]; t[3] = 5;       // java.lang.ArrayIndexOutOfBoundsException
        // int n = Integer.parseInt("12a");      // java.lang.NumberFormatException
        // String s = null; s.length();          // java.lang.NullPointerException

        // Partie B : chaque erreur est interceptée pour laisser le programme continuer.
        try {
            int a = 10 / 0;
            System.out.println(a);   // jamais exécutée
        } catch (ArithmeticException e) {
            System.out.println("On ne peut pas diviser par zéro (" + e.getMessage() + ")");
        } finally {
            System.out.println("Cette tentative est terminée.");
        }

        try {
            int[] t = new int[3];
            t[3] = 5;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Cet indice dépasse la taille du tableau (" + e.getMessage() + ")");
        } finally {
            System.out.println("Cette tentative est terminée.");
        }

        try {
            int n = Integer.parseInt("12a");
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("Cette valeur ne peut pas être convertie en entier (" + e.getMessage() + ")");
        } finally {
            System.out.println("Cette tentative est terminée.");
        }

        try {
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("Impossible d'appeler une méthode sur une référence null.");
        } finally {
            System.out.println("Cette tentative est terminée.");
        }

        // Partie C : le catch général vient après le catch plus précis.
        try {
            int[] t = new int[3];
            t[3] = 5;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Le tableau n'a pas d'indice 3.");
        } catch (Exception e) {
            System.out.println("Une autre erreur s'est produite : " + e);
        } finally {
            System.out.println("Cette tentative est terminée.");
        }

        System.out.println("Le programme a pu continuer après les erreurs.");
    }
}
