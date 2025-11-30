package tn.esprit.employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SocieteArrayList implements IGestion<Employe> {
    private ArrayList<Employe> listeEmployes = new ArrayList();

    public void ajouterEmploye(Employe e) {
        this.listeEmployes.add(e);
    }

    public boolean rechercherEmploye(String nom) {
        for(Employe e : this.listeEmployes) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    public boolean rechercherEmploye(Employe e) {
        return this.listeEmployes.contains(e);
    }

    public void supprimerEmploye(Employe e) {
        this.listeEmployes.remove(e);
    }

    public void displayEmploye() {
        for(Employe e : this.listeEmployes) {
            System.out.println(e);
        }
    }

    public void trierEmployeParId() {
        Collections.sort(this.listeEmployes);
    }

    public void trierEmployeParNomDépartementEtGrade() {
        // CORRECTION : Utiliser getNomDepartement() au lieu de getDepartment()
        Collections.sort(this.listeEmployes,
                Comparator.comparing(Employe::getNom)
                        .thenComparing(Employe::getNomDepartement)  // ← CORRIGÉ ICI
                        .thenComparingInt(Employe::getGrade));
    }
}