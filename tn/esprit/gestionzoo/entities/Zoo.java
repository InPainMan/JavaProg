package tn.esprit.gestionzoo.entities;

public class Zoo {
    private Animal[] animals = new Animal[25];
    private String name;
    private String city;
    private int nbrCages;
    private int count = 0;

    public Zoo(String name, String city, int nbrCages) {
        setName(name);
        this.city = city;
        this.nbrCages = nbrCages;
    }

    public void displayZoo() {
        System.out.println("Zoo: " + name + ", Ville: " + city + ", Cages: " + nbrCages);
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull())            return false;
        if (searchAnimal(animal) != -1) return false;
        animals[count++] = animal;
        return true;
    }

    public boolean isZooFull() {
        return count >= animals.length;
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < count; i++) {
            if (animals[i].getName().equalsIgnoreCase(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        return "Zoo [name=" + name + ", city=" + city + ", cages=" + nbrCages + "]";
    }

    public String getName() { return name; }
    public void   setName(String n) {
        if (n == null || n.trim().isEmpty())
            throw new IllegalArgumentException("Zoo name must not be empty");
        this.name = n;
    }

    public String getCity()      { return city; }
    public void   setCity(String c) { this.city = c; }

    public int  getNbrCages()      { return nbrCages; }
    public void setNbrCages(int nc){ this.nbrCages = nc; }
}