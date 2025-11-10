package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;
import tn.esprit.gestionzoo.exceptions.*;

public class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Belvedere", "Tunis");

        Animal a1 = new Animal("Felin", "Lion", 5, true);
        Animal a2 = new Animal("Felin", "Tigre", 4, true);

        Penguin penguin = new Penguin("Oiseau", "Pingouin", 3, true, "Arctique", 50.0f);
        Dolphin dolphin = new Dolphin("Cétacé", "Dauphin", 8, true, "Océan", 45.0f);
        Terrestrial bear = new Terrestrial("Ursidé", "Ours", 6, true, 4);

        try {
            zoo.addAnimal(a1);
            zoo.addAnimal(a2);
            zoo.addAnimal(penguin);
            zoo.addAnimal(dolphin);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("⚠️ Erreur : " + e.getMessage());
        } finally {
            System.out.println("\n🐾 Liste finale des animaux :");
            zoo.displayAnimals();
        }

        System.out.println("\n=== Testing Interface Methods ===");

        System.out.println("\n--- Penguin (Carnivore) ---");
        penguin.eatMeat(Food.MEAT);
        penguin.swim();

        System.out.println("\n--- Dolphin (Carnivore) ---");
        dolphin.eatMeat(Food.MEAT);
        dolphin.swim();

        System.out.println("\n--- Terrestrial (Omnivore) ---");
        bear.eatMeat(Food.MEAT);
        bear.eatPlant(Food.PLANT);
        bear.eatPlantAndMeat(Food.BOTH);
    }
}