/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personnages;
import arme.Arme;

/**
 *
 * @author ideco
 */
public class Personnages {
    private String nom;
    private Arme arme;

    public Personnages(String nom) {
        this.nom = nom;
        this.arme = null;
    }

    public void setArme(Arme arme) {
        this.arme = arme;
    }

    public void afficher() {
        System.out.println("Personnage : " + nom);

        if (arme != null) {
            System.out.println("Arme : " + arme.getNom());
            System.out.println("Duree de vie : " + arme.getDureeVie());
        } else {
            System.out.println("Aucune arme");
        }
    }
}
