class Animal {
    String family;
    String name;
    int age;
    boolean isMammal;

    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    @Override
    public String toString() {
        return "Animal [family=" + family + ", name=" + name +
                ", age=" + age + ", isMammal=" + isMammal + "]";
    }
}

class Zoo {
    Animal[] animals;
    String name;
    String city;
    int nbrCages;
    int count = 0;

    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.animals = new Animal[25]; // fixed max capacity
        this.city = city;
        this.nbrCages = nbrCages;
    }

    public void displayZoo() {
        System.out.println("Zoo: " + name + ", Ville: " + city + ", Cages: " + nbrCages);
    }


    public boolean addAnimal(Animal animal) {
        if (isZooFull()) return false;
        if (searchAnimal(animal) != -1) return false;
        animals[count++] = animal;
        return true;
    }

    // helper: check if zoo is full
    public boolean isZooFull() {
        return count >= animals.length;
    }

    // helper: search by name
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < count; i++) {
            if (animals[i].name.equalsIgnoreCase(animal.name)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        return "Zoo [name=" + name + ", city=" + city + ", cages=" + nbrCages + "]";
    }
}

public class zoomgn {
    public static void main(String[] args) {
        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal tiger = new Animal("Felidae", "Tiger", 4, true);

        Zoo myZoo = new Zoo("Belvedere Zoo", "Tunis", 25);

        myZoo.displayZoo();
        System.out.println(myZoo);
        System.out.println(lion);


        System.out.println("Add Lion: " + myZoo.addAnimal(lion));
        System.out.println("Add Tiger: " + myZoo.addAnimal(tiger));
        System.out.println("Add Lion again: " + myZoo.addAnimal(lion)); // should return false
    }
}