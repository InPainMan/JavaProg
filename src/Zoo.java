package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.exceptions.ZooFullException;
import tn.esprit.gestionzoo.exceptions.InvalidAgeException;

public class Zoo {
    private String name;
    private String city;
    private Animal[] animals;
    private int count;

    public static final int NBR_CAGES = 3; // 🔹 Instruction 33 : réduit à 3

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.count = 0;
    }

    // 🔹 Nouvelle version avec exceptions
    public void addAnimal(Animal animal) throws ZooFullException, InvalidAgeException {

        if (animal.getAge() < 0) {
            throw new InvalidAgeException("Âge invalide pour l'animal " + animal.getName());
        }

        if (count >= NBR_CAGES) {
            throw new ZooFullException("❌ Le zoo est plein, impossible d'ajouter : " + animal.getName());
        }

        animals[count++] = animal;
        System.out.println("✅ " + animal.getName() + " ajouté avec succès !");
        System.out.println("🐾 Nombre d'animaux actuels : " + count);
    }

    public void displayAnimals() {
        System.out.println("Animaux du zoo " + name + " :");
        for (int i = 0; i < count; i++) {
            System.out.println("- " + animals[i].getName());
        }
    }
}
