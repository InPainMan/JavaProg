package tn.esprit.gestionzoo.entities;

public abstract class Aquatic extends Animal { // 🔹 Classe abstraite
    protected String habitat;

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    // 🔹 Méthode abstraite : doit être redéfinie par toutes les classes filles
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
}
