package tn.esprit.gestionzoo.entities;

public abstract class Aquatic extends Animal implements Carnivore<Food> {
    protected String habitat;

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    public abstract void swim();

    public String getHabitat() {
        return habitat;
    }

    @Override
    public String toString() {
        return super.toString() + ", Habitat: " + habitat;
    }

    // 🔹 Instruction 31 : Redéfinition de equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Aquatic)) return false;

        Aquatic other = (Aquatic) obj;
        return this.getName().equalsIgnoreCase(other.getName())   // ✅ utilise getName()
                && this.getAge() == other.getAge()                // ✅ utilise getAge()
                && this.habitat.equalsIgnoreCase(other.getHabitat());
    }

    @Override
    public void eatMeat(Food meat) {
        System.out.println("🐟 " + getName() + " is eating meat: " + meat);
    }
}