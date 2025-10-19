package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {

        Aquatic  aqua  = new Aquatic("Fish", "GenericFish", 1, false, "Ocean");
        Dolphin  dol   = new Dolphin("Cetacea", "Flipper", 5, true, "Ocean", 37.5f);
        Penguin  pen   = new Penguin("Spheniscidae", "Rico", 3, true, "Antarctic", 200.0f);


        System.out.println(aqua);
        System.out.println(dol);
        System.out.println(pen);

        aqua.swim();
        dol.swim();
        pen.swim();
    }
}