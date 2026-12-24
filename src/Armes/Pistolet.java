package Armes;

/**
 *
 * @author ideco
 */
public class Pistolet extends Arme {
        private final int finesse;
    
        public Pistolet(String nom, int attaque, int finesse){
            super(nom,attaque);
            this.finesse=Math.max(1,Math.min(99,finesse));
        }
    public int getFinesse(){
        return finesse;
    }
    
    @Override
    public String toString(){
        return super.toString()+",finesse="+finesse;
}
    
}
