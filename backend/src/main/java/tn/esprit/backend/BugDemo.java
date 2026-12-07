package tn.esprit.backend;

public class BugDemo {

    public int longueurTexte(String texte) {
        if (texte == null) {
            return 0;
        }
        return texte.length();
    }
}
