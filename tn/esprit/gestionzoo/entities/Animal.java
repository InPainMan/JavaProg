package tn.esprit.gestionzoo.entities;

public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean isMammal;

    public Animal(String family, String name, int age, boolean isMammal) {
        setFamily(family);
        setName(name);
        setAge(age);
        this.isMammal = isMammal;
    }

    public String getFamily()            { return family; }
    public void   setFamily(String f)    { this.family = f; }

    public String getName()              { return name; }
    public void   setName(String n)      { this.name = n; }

    public int  getAge()                 { return age; }
    public void setAge(int a) {
        if (a < 0) throw new IllegalArgumentException("Age cannot be negative");
        this.age = a;
    }

    public boolean isMammal()            { return isMammal; }
    public void    setMammal(boolean m)  { this.isMammal = m; }

    @Override
    public String toString() {
        return "Animal [family=" + family + ", name=" + name +
                ", age=" + age + ", isMammal=" + isMammal + "]";
    }
}