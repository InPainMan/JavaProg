package tn.esprit.employee;

import java.util.TreeMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Tests existants
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(101, "Ben Salah", "Ahmed", "IT", 2);
        Employe e2 = new Employe(102, "Hassine", "Sami", "Finance", 1);
        Employe e3 = new Employe(103, "Ben Salah", "Amine", "RH", 3);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println("Liste des employés :");
        societe.displayEmploye();

        System.out.println("\nRecherche par nom 'Hassine' : " + societe.rechercherEmploye("Hassine"));

        System.out.println("\nTri par ID :");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\nTri par Nom, Département et Grade :");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        // Nouveaux tests pour Prosit 11
        System.out.println("\n\n=== TESTS PROSIT 11 ===");

        AffectationHashMap affectations = new AffectationHashMap();

        Departement d1 = new Departement(1, "Informatique");
        Departement d2 = new Departement(2, "Finance");
        Departement d3 = new Departement(3, "RH");

        // Clarification des employés
        System.out.println("\nDétail des employés créés :");
        System.out.println("e1: " + e1.getNom() + " " + e1.getPrenom() + " (ID: " + e1.getId() + ")");
        System.out.println("e2: " + e2.getNom() + " " + e2.getPrenom() + " (ID: " + e2.getId() + ")");
        System.out.println("e3: " + e3.getNom() + " " + e3.getPrenom() + " (ID: " + e3.getId() + ")");

        // Ajout des affectations
        System.out.println("\nAjout des affectations :");
        affectations.ajouterEmployeDepartement(e1, d1);
        affectations.ajouterEmployeDepartement(e2, d2);
        affectations.ajouterEmployeDepartement(e3, d3);

        // Test: ajouter le même employé dans un autre département
        System.out.println("\nTentative de réaffectation de e1 (Ben Salah Ahmed):");
        affectations.ajouterEmployeDepartement(e1, d2);

        System.out.println("\nAffichage des employés et départements:");
        affectations.afficherEmployesEtDepartements();

        System.out.println("\nListe des employés:");
        affectations.afficherEmployes();

        System.out.println("\nListe des départements:");
        affectations.afficherDepartements();

        System.out.println("\nRecherche employé e1: " + affectations.rechercherEmploye(e1));
        System.out.println("Recherche département Finance: " + affectations.rechercherDepartement(d2));

        // Test d'égalité pour clarification
        System.out.println("\nTest d'égalité entre e1 et e3: " + e1.equals(e3));

        System.out.println("\nTri des employés par ID:");
        TreeMap<Employe, Departement> sortedMap = affectations.trierMap();
        for (Map.Entry<Employe, Departement> entry : sortedMap.entrySet()) {
            Employe emp = entry.getKey();
            Departement dep = entry.getValue();
            System.out.println(emp.getId() + " - " + emp.getNom() + " " + emp.getPrenom() + " -> " + dep.getNom());
        }
    }
}