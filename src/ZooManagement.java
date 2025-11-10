package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;
import tn.esprit.gestionzoo.exceptions.*;

public class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Belvedere", "Tunis");

        Animal a1 = new Animal("Felin", "Lion", 5, true);
        Animal a2 = new Animal("Felin", "Tigre", 4, true);
        Animal a3 = new Animal("Pachyderme", "Elephant", 10, true);
        Animal a4 = new Animal("Felin", "Panthere", 3, true);
        Animal a5 = new Animal("Felin", "Chat", -2, true); // âge invalide

        try {
            zoo.addAnimal(a1);
            zoo.addAnimal(a2);
            zoo.addAnimal(a3);
            zoo.addAnimal(a4); // 🔥 provoque ZooFullException
            zoo.addAnimal(a5); // 🔥 provoque InvalidAgeException
        } catch (ZooFullException e) {
            System.out.println("⚠️ Erreur : " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("🚫 Erreur : " + e.getMessage());
        } finally {
            System.out.println("\n🐾 Liste finale des animaux :");
            zoo.displayAnimals();
        }
    }
}
