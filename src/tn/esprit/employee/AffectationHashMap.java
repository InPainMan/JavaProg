package tn.esprit.employee;

import java.util.*;

public class AffectationHashMap {
    private final HashMap<Employe, Departement> affectations;

    public AffectationHashMap() {
        this.affectations = new HashMap<>();
    }

    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (!affectations.containsKey(e)) {
            affectations.put(e, d);
            System.out.println("Employé " + e.getNom() + " affecté au département " + d.getNom());
        } else {
            System.out.println("L'employé " + e.getNom() + " est déjà affecté à un département");
        }
    }

    public void afficherEmployesEtDepartements() {
        affectations.forEach((emp, dep) ->
                System.out.println(emp.getNom() + " -> " + dep.getNom()));
    }

    public void supprimerEmploye(Employe e) {
        if (affectations.remove(e) != null) {
            System.out.println("Employé " + e.getNom() + " supprimé");
        } else {
            System.out.println("Employé non trouvé");
        }
    }

    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e) && affectations.get(e).equals(d)) {
            affectations.remove(e);
            System.out.println("Employé " + e.getNom() + " supprimé du département " + d.getNom());
        } else {
            System.out.println("Association employé-département non trouvée");
        }
    }

    public void afficherEmployes() {
        affectations.keySet().forEach(System.out::println);
    }

    public void afficherDepartements() {
        affectations.values().forEach(System.out::println);
    }

    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }

    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(affectations);
    }
}