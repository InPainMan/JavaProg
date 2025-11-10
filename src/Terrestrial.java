package tn.esprit.gestionzoo.entities;

public class Terrestrial extends Animal implements Omnivore<Food> {
    private int nbrLegs;

    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) {
        super(family, name, age, isMammal); // ✅ Appel du bon constructeur
        this.nbrLegs = nbrLegs;
    }

    public int getNbrLegs() {
        return nbrLegs;
    }

    public void setNbrLegs(int nbrLegs) {
        this.nbrLegs = nbrLegs;
    }

    @Override
    public String toString() {
        return super.toString() + ", Nombre de pattes: " + nbrLegs;
    }

    // 🔹 Implementation of Omnivore interface (Instruction 37)
    @Override
    public void eatMeat(Food meat) {
        System.out.println("🐾 " + getName() + " is eating meat: " + meat);
    }

    @Override
    public void eatPlant(Food plant) {
        System.out.println("🌿 " + getName() + " is eating plants: " + plant);
    }

    @Override
    public void eatPlantAndMeat(Food food) {
        System.out.println("🍽️ " + getName() + " is eating both plants and meat: " + food);
    }
}