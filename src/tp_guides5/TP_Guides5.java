package tp_guides5;
import arme.Arme;
import arme.Baguette;
import arme.Pistolet;

import personnages.Personnages;
import personnages.Chevalier;
import personnages.Princesse;

/**
 *
 * @author ideco
 */
public class TP_Guides5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // Creation des deux armes
        Baguette baguette = new Baguette("Baguette magique", 100);
        Pistolet pistolet = new Pistolet("Pistolet laser", 50);

        // Creation des deux personnages
        Princesse princesse = new Princesse("Elsa");
        Chevalier chevalier = new Chevalier("Arthur");

        
        princesse.setArme(baguette);
        chevalier.setArme(pistolet);

        
        princesse.afficher();

        System.out.println();

        chevalier.afficher();
    }       
    
    
}
