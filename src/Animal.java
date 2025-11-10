package tn.esprit.gestionzoo.entities;

public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean isMammal;

    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    // ✅ Getters
    public String getName() { return name; }
    public String getFamily() { return family; }
    public int getAge() { return age; }
    public boolean isMammal() { return isMammal; }

    @Override
    public String toString() {
        return "Animal [Name: " + name + ", Family: " + family + ", Age: " + age + ", IsMammal: " + isMammal + "]";
    }
}
