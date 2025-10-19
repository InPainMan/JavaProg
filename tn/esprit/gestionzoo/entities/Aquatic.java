package tn.esprit.gestionzoo.entities;

public class Aquatic extends Animal {
    private String habitat;

    public Aquatic(){}
    public Aquatic(String f,String n,int a,boolean m,String h){
        super(f,n,a,m);   this.habitat=h;
    }

    public String getHabitat(){ return habitat; }
    public void   setHabitat(String h){ this.habitat=h; }

    @Override
    public String toString(){
        return super.toString() + ", habitat=" + habitat;
    }

    public void swim(){
        System.out.println("This aquatic animal is swimming.");
    }
}