package tn.esprit.employee;

import java.util.TreeMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("BIENVENUE DANS LE PROJET DE GESTION");
        System.out.println("=".repeat(60));

        executerProsit11();

        executerProsit12();
    }

    private static void executerProsit11() {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("PROSIT 11 - GESTION DES EMPLOYÉS");
        System.out.println("=".repeat(30));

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

        System.out.println("\n\n=== TESTING LHASHMAP ===");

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
        System.out.println("\nAdd affectations :");
        affectations.ajouterEmployeDepartement(e1, d1);
        affectations.ajouterEmployeDepartement(e2, d2);
        affectations.ajouterEmployeDepartement(e3, d3);

        // Test: ajouter le même employé dans un autre département
        System.out.println("\nTrying to do réaffectation de e1:");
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

        System.out.println("\n✓ Old But Gold");
    }

    private static void executerProsit12() {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("PROSIT 12 - INTERFACE MANAGEMENT");
        System.out.println("=".repeat(30));

        // Création des étudiants
        System.out.println("\n1. Création de la liste d'étudiants:");
        java.util.List<Etudiant> etudiants = new java.util.ArrayList<>();
        etudiants.add(new Etudiant(3, "Ali", 22));
        etudiants.add(new Etudiant(1, "Sami", 20));
        etudiants.add(new Etudiant(2, "Nour", 25));
        etudiants.add(new Etudiant(4, "Ahmed", 19));
        etudiants.add(new Etudiant(5, "Hana", 23));

        System.out.println("   Étudiants créés: " + etudiants.size());

        // Création de l'objet StudentManagement
        StudentManagement management = new StudentManagement();

        System.out.println("\n2. Affichage de tous les étudiants:");
        management.displayStudents(etudiants, e -> System.out.println("   - " + e));

        System.out.println("\n3. Étudiants de plus de 21 ans:");
        management.displayStudentsByFilter(etudiants,
                e -> e.getAge() > 21,
                e -> System.out.println("   - " + e.getNom() + " (" + e.getAge() + " ans)"));

        System.out.println("\n4. Liste des noms des étudiants:");
        String noms = management.returnStudentsNames(etudiants, Etudiant::getNom);
        System.out.println("   Noms: " + noms);

        System.out.println("\n5. Création d'un nouvel étudiant:");
        Etudiant nouvelEtudiant = management.createStudent(() -> new Etudiant(6, "Rania", 21));
        System.out.println("   Étudiant créé: " + nouvelEtudiant);
        etudiants.add(nouvelEtudiant);

        System.out.println("\n6. Tri des étudiants par ID:");
        java.util.List<Etudiant> etudiantsTries = management.sortStudentsById(etudiants,
                java.util.Comparator.comparingInt(Etudiant::getId));
        etudiantsTries.forEach(e -> System.out.println("   - " + e));

        System.out.println("\n7. Utilisation du Stream:");
        System.out.println("   Jeunes étudiants (< 22 ans):");
        management.convertToStream(etudiants)
                .filter(e -> e.getAge() < 22)
                .forEach(e -> System.out.println("     - " + e.getNom() + " (" + e.getAge() + " ans)"));

        System.out.println("\n8. Statistiques des étudiants:");
        double moyenneAge = management.convertToStream(etudiants)
                .mapToInt(Etudiant::getAge)
                .average()
                .orElse(0.0);
        System.out.println("   Âge moyen: " + String.format("%.1f", moyenneAge) + " ans");

        long nombreEtudiants = management.convertToStream(etudiants).count();
        System.out.println("   Nombre total d'étudiants: " + nombreEtudiants);

        System.out.println("\n✓ PROSIT 12 TERMINÉ AVEC SUCCÈS");
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROJET COMPLÈTEMENT EXÉCUTÉ");
        System.out.println("=".repeat(60));
    }
}