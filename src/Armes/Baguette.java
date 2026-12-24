package Armes;

/**
 *
 * @author ideco
 */
public class Baguette extends Arme {
        private int age;
        public Baguette(String nom,int attaque,int age){
            super(nom,attaque);
            this.age=Math.max(1,Math.min(99,age));
        }
    public int getage(){return age;}
    @Override
    public String toString(){
    return super.toString()+",age="+age;
}

    public int getAge() {
       return age;
    }
    
}
