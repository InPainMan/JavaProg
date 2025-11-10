package tn.esprit.gestionzoo.entities;

public class Penguin extends Aquatic {
    private float swimmingDepth;

    public Penguin(String family, String name, int age, boolean isMammal, String habitat, float swimmingDepth) {
        super(family, name, age, isMammal, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    public float getSwimmingDepth() {
        return swimmingDepth;
    }

    @Override
    public void swim() {
        System.out.println("🐧 Le pingouin " + getName() + " plonge jusqu'à " + swimmingDepth + " mètres !");
    }

    @Override
    public void eatMeat(Food meat) {
        System.out.println("🐧 " + getName() + " the penguin is eating fish: " + meat);
    }
}