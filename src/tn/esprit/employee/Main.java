package tn.esprit.employee;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(101, "Ben Salah", "Ahmed", "Informatique", 2);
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
    }
}

