package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class Main {
    public static void main(String[] args) {
        Animal lion  = new Animal("Felidae", "Lion",  5, true);
        Animal tiger = new Animal("Felidae", "Tiger", 4, true);

        Zoo myZoo = new Zoo("Belvedere Zoo", "Tunis", 25);

        myZoo.displayZoo();
        System.out.println(myZoo);
        System.out.println(lion);

        System.out.println("Add Lion: "        + myZoo.addAnimal(lion));
        System.out.println("Add Tiger: "       + myZoo.addAnimal(tiger));
        System.out.println("Add Lion again: "  + myZoo.addAnimal(lion));
    }
}