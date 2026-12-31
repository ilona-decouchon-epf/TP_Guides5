package arme;

/**
 *
 * @author ideco
 */
public abstract class Arme {
    private String nom;
    private int dureeVie;

    public Arme(String nom, int dureeVie) {
        this.nom = nom;
        this.dureeVie = dureeVie;
    }

    public String getNom() {
        return nom;
    }

    public int getDureeVie() {
        return dureeVie;
    }
    
}
