package tn.esprit.gestionzoo.entities;

public class Penguin extends Aquatic {
    private float swimmingDepth;

    public Penguin(){}
    public Penguin(String f,String n,int a,boolean m,String h,float d){
        super(f,n,a,m,h);  this.swimmingDepth=d;
    }

    public float getSwimmingDepth(){ return swimmingDepth; }
    public void  setSwimmingDepth(float d){ this.swimmingDepth=d; }

    @Override
    public String toString(){
        return super.toString() + ", swimmingDepth=" + swimmingDepth;
    }
}