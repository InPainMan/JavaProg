package tn.esprit.gestionzoo.entities;

public class Dolphin extends Aquatic {
    private float swimmingSpeed;

    public Dolphin(){}
    public Dolphin(String f,String n,int a,boolean m,String h,float s){
        super(f,n,a,m,h);  this.swimmingSpeed=s;
    }

    public float getSwimmingSpeed(){ return swimmingSpeed; }
    public void  setSwimmingSpeed(float s){ this.swimmingSpeed=s; }

    @Override
    public String toString(){
        return super.toString() + ", swimmingSpeed=" + swimmingSpeed;
    }

    @Override
    public void swim(){
        System.out.println("This dolphin is swimming.");
    }
}