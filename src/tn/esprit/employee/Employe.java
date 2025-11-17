package tn.esprit.employee;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.util.Objects;

public class Employe implements Comparable<Employe> {
    private int id;
    private String nom;
    private String prenom;
    private String departement;
    private int grade;

    public Employe() {
    }

    public Employe(int id, String nom, String prenom, String departement, int grade) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.departement = departement;
        this.grade = grade;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getDepartement() {
        return this.departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public int getGrade() {
        return this.grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (!(o instanceof Employe)) {
            return false;
        } else {
            Employe employe = (Employe)o;
            return this.id == employe.id && Objects.equals(this.nom, employe.nom);
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.id, this.nom});
    }

    public String toString() {
        return "Employe{id=" + this.id + ", nom='" + this.nom + "', prenom='" + this.prenom + "', departement='" + this.departement + "', grade=" + this.grade + "}";
    }

    public int compareTo(Employe other) {
        return Integer.compare(this.id, other.id);
    }
}
