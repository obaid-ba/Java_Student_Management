package Atelier08;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.util.ArrayList;
import java.sql.*;
public class TestGestionEtudiants {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		GestionEtudiants gestion = new GestionEtudiants();
		int choix;
		do {
			afficherMenu();
			System.out.print("Entrer votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();
			switch (choix) {
			
             case 1:
                 ajouterEtudiant(scanner, gestion);
                 break;
                 
             case 2: 
                 modifierEtudiant(scanner, gestion);
                 break;
                 
             case 3:
                 chercherEtudiant(scanner, gestion);
                 break;
                 
             case 4: 
                 gestion.listerEtudiants();
                 break;
                 
             case 5: 
                 supprimerEtudiant(scanner, gestion);
                 break; 
             case 6: 
                 afficherRegistre(scanner, gestion);
                 break;
             case 7:
                 System.out.println("Au revoir!");
                 break;
                 
             default:
                 System.out.println("Choix invalide. Veuillez réessayer.");
         }
		if(choix != 7) {
			System.out.println("\nAppuyez sur Entrée pour continuer...");
            scanner.nextLine();
		}
		}while(choix != 7);
		scanner.close();
	}
    private static void afficherMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║    GESTION DES ÉTUDIANTS - MENU       ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Ajouter étudiant");
        System.out.println("2. Modifier étudiant");
        System.out.println("3. Chercher étudiant");
        System.out.println("4. Lister les étudiants");
        System.out.println("5. Supprimer étudiant");
        System.out.println("6. Afficher Registre");
        System.out.println("7. Quitter");
        System.out.println("════════════════════════════════════════");
    }
    private static void ajouterEtudiant(Scanner scanner, GestionEtudiants gestion) {
        System.out.println("\n--- Ajouter un étudiant ---");
        System.out.print("CIN : ");
        int cin = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine();
        
        System.out.println("\n📌 Groupes disponibles :");
        System.out.println("─────────────────────────────────────────");
        ArrayList<Groupe> groupes = gestion.listerGroupes();
        for(int i = 0; i < groupes.size(); i++) {
        		System.out.println(i+1+"-"+groupes.get(i).toString());
        }
        System.out.print("choisir un numero: ");
        int pos = scanner.nextInt();
        System.out.print(groupes.get(pos-1).getCode());
        Etudiant etudiant = new Etudiant(cin, nom,prenom,groupes.get(pos-1).getCode());
        gestion.inserer(etudiant);
    }
    
    private static void modifierEtudiant(Scanner scanner, GestionEtudiants gestion) {
        System.out.println("\n--- Modifier un étudiant ---");
        System.out.print("CIN de l'étudiant à modifier : ");
        int cin = scanner.nextInt();
        scanner.nextLine();
        Etudiant etudiant = gestion.trouverParCin(cin);
        if (etudiant != null) {
            System.out.println("Étudiant trouvé :");
            System.out.printf("%d | %s | %s | %s \n",etudiant.cin,etudiant.nom,etudiant.prenom,etudiant.codeGroupe);
        }
        
        System.out.println("Nouveau nom : ");
        String nom = scanner.nextLine();
        System.out.println("Nouveau prenom : ");
        String prenom = scanner.nextLine();
        System.out.println("\n📌 Groupes disponibles :");
        System.out.println("─────────────────────────────────────────");
        ArrayList<Groupe> groupes = gestion.listerGroupes();
        for(int i = 0; i < groupes.size(); i++) {
        		System.out.println(i+1+"-"+groupes.get(i).toString());
        }
        System.out.print("choisir un numero: ");
        int pos = scanner.nextInt();
        
        gestion.modifier(cin, nom,prenom,groupes.get(pos-1).getCode());
        Etudiant etudiantN = gestion.trouverParCin(cin);
        System.out.printf("%d | %s | %s | %s \n",etudiantN.cin,etudiantN.nom,etudiantN.prenom,etudiantN.codeGroupe);
    }
    
    private static void chercherEtudiant(Scanner scanner, GestionEtudiants gestion) {
        System.out.println("\n--- Chercher un étudiant ---");
        System.out.print("CIN de l'étudiant : ");
        int cin = scanner.nextInt();
        scanner.nextLine();
        
        Etudiant etudiant = gestion.trouverParCin(cin);
        if (etudiant != null) {
            System.out.println("Étudiant trouvé :");
            System.out.printf("%d | %s | %s | %s",etudiant.cin,etudiant.nom,etudiant.prenom,etudiant.codeGroupe);
        }
    }
    
    private static void supprimerEtudiant(Scanner scanner, GestionEtudiants gestion) {
        System.out.println("\n--- Supprimer un étudiant ---");
        System.out.print("CIN de l'étudiant à supprimer : ");
        int cin = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Êtes-vous sûr ? (O/N) : ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("O") || confirmation.equalsIgnoreCase("Oui")) {
            gestion.supprimer(cin);
        } else {
            System.out.println("Suppression annulée.");
        }
    }
    private static void afficherRegistre(Scanner scanner, GestionEtudiants gestion) {
        System.out.println("\n--- Afficher Registre d'un Groupe ---");
        System.out.print("Code du groupe : ");
        String code = scanner.nextLine();
        
        gestion.afficherRegistre(code);
    }
    
}
