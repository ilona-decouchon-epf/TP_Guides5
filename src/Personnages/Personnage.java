/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Personnages;

/**
 *
 * @author ideco
 */
public class Personnage {
     private String prenom;
    private int niveauVie;
    
    public Personnage (String prenom, int niveauVie){
        this.prenom = prenom;
        this.niveauVie = niveauVie;
    }
    
    public String getNom(){
        return prenom;
    }
    public int niveauAttaque(){
        return niveauVie;
    }
    
    @Override
    public String toString(){
        return prenom + "(vie="+niveauVie+")";
    }
    
}
