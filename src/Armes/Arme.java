package Armes;

/**
 *
 * @author ideco
 */
public abstract class Arme {
    private String nom;
    private int niveauAttaque;
    
    public Arme (String nom, int niveauAttaque){
        this.nom = nom;
        this.niveauAttaque = niveauAttaque;
    }
    
    public String getNom(){
        return nom;
    }
    public int niveauAttaque(){
        return niveauAttaque;
    }
    
    @Override
    public String toString(){
        return nom + "(attaque="+niveauAttaque+")";
    }
    
}
