package Atelier08;
import java.sql.*;
import java.util.ArrayList;

public class GestionEtudiants {
	private MaConnexion maConnexion;
	
	public GestionEtudiants(){
		maConnexion = new MaConnexion();
	}
	public void inserer(Etudiant e) {
		maConnexion.seConnecter();
		try	{
			String req = "INSERT INTO etudiant (cin, nom, prenom,codeGroupe) VALUES (?, ?, ?,?)";
			PreparedStatement pst = maConnexion.getConnection().prepareStatement(req);
			pst.setInt(1, e.cin);
			pst.setString(2,e.nom);
			pst.setString(3,e.prenom);
			pst.setString(4,e.codeGroupe);
			int res = pst.executeUpdate();
			if(res >0){
				System.out.println("Étudiant ajouté avec succès!");
			}
			pst.close();
		}catch(SQLException ex) {
			System.out.println("Erreur lors de l'insertion: " + ex.getMessage());
		}

	}
	public void supprimer(int cin) {
		maConnexion.seConnecter();
		try {
			String req = "DELETE FROM etudiant WHERE cin = ?";
			PreparedStatement pst = maConnexion.getConnection().prepareStatement(req);
			pst.setInt(1, cin);
			int res = pst.executeUpdate();
            if (res > 0) {
                System.out.println("Étudiant supprimé avec succès!");
            } else {
                System.out.println("Aucun étudiant trouvé avec ce CIN.");
            }
            pst.close();
		}catch(SQLException ex) {
			System.out.println("Erreur lors de la suppression: " + ex.getMessage());
		}finally {
            maConnexion.liberer();
        }
	}
	public void modifier(int cin,String nom, String prenom, String groupe) {
		maConnexion.seConnecter();
		try {
			String req = "UPDATE etudiant SET nom = ?,prenom = ?, codeGroupe = ? WHERE cin = ?";
			PreparedStatement pst = maConnexion.getConnection().prepareStatement(req);
			pst.setString(1, nom);
			pst.setString(2, prenom);
			pst.setString(3, groupe);
            pst.setInt(4, cin);
            int result = pst.executeUpdate();
            if (result > 0) {
                System.out.println("Étudiant modifié avec succès!");
            } else {
                System.out.println("Aucun étudiant trouvé avec ce CIN.");
            }
            pst.close();
		}catch(SQLException ex) {
			System.out.println("Erreur lors de la modification: " + ex.getMessage());
		}finally {
            maConnexion.liberer();
        }
	}
    public Etudiant trouverParCin(int cin) {
        Etudiant etudiant = null;
        maConnexion.seConnecter();
        try {
            String requete = "SELECT * FROM etudiant WHERE cin = ?";
            PreparedStatement pst = maConnexion.getConnection().prepareStatement(requete);
            pst.setInt(1, cin);
            
            ResultSet rs = pst.executeQuery();
            if(rs.next()) {
            		etudiant = new Etudiant(rs.getInt("cin"),rs.getString("nom"),rs.getString("prenom"),rs.getString("codeGroupe"));
//            		etudiant.cin = ;
//            		etudiant.nom =rs.getString("nom");
//            		etudiant.prenom = rs.getString("prenom");
            }else {
            		System.out.println("Aucun étudiant trouvé avec ce CIN.");
            }
            rs.close();
            pst.close();
        } catch (SQLException ex) {
            System.out.println("Erreur lors de la recherche: " + ex.getMessage());
        } finally {
            maConnexion.liberer();
        }
        return etudiant;
    }
    public void listerEtudiants() {
    		maConnexion.seConnecter();
            try {
                String requete = "SELECT * FROM etudiant";
                ResultSet rs = maConnexion.getStatement().executeQuery(requete);
                
                System.out.println("\n===== Liste des étudiants =====");
                System.out.println("CIN | Nom | Prénom | class");
                System.out.println("--------------------------------");
                while(rs.next()) {
                		System.out.println(rs.getString("cin")+ " " + rs.getString(2) + " " + rs.getString(3)+" "+rs.getString(4));
                }

                System.out.println("================================\n");
                
                rs.close();
            } catch (SQLException ex) {
                System.out.println("Erreur lors du listage: " + ex.getMessage());
            } finally {
                maConnexion.liberer();
            }
    }
    public ArrayList<Etudiant> getSesEtudiants(String code){
    		ArrayList<Etudiant> etudiants = new ArrayList<>();
    		maConnexion.seConnecter();
    		try {
    			String requete = "SELECT * FROM etudiant WHERE codeGroupe = ?";
    			PreparedStatement pst = maConnexion.getConnection().prepareStatement(requete);
    			pst.setString(1, code);
    			ResultSet res = pst.executeQuery();
    			while(res.next()) {
    				Etudiant e = new Etudiant(res.getInt("cin"),res.getString("nom"),res.getString("prenom"),res.getString("codeGroupe"));
    				etudiants.add(e);
    			}
    			res.close();
    			pst.close();
    		}catch(SQLException ex) {
    			System.out.println("Erreur lors de la récupération des étudiants: " + ex.getMessage());
    		}finally {
            maConnexion.liberer();
        }
    		return etudiants;
    }
    public void afficherRegistre(String code ) {
    		maConnexion.seConnecter();
    		try {
    			String req = "SELECT * FROM groupe WHERE code = ?";
    			PreparedStatement pstGroupe = maConnexion.getConnection().prepareStatement(req);
    			pstGroupe.setString(1,code);
    			ResultSet res = pstGroupe.executeQuery();
    			if(res.next()) {
    				Groupe groupe = new Groupe(res.getString("code"), res.getString("intitule"));
    				System.out.println("\n===== Registre du Groupe =====");
                System.out.println(groupe.toString());
                System.out.println("--------------------------------");
                System.out.println("CIN | Nom | Prénom");
                System.out.println("--------------------------------");
                ArrayList<Etudiant> etudiants = getSesEtudiants(code);
                if (etudiants.isEmpty()) {
                    System.out.println("Aucun étudiant dans ce groupe.");
                } else {
                    for (Etudiant e : etudiants) {
                        System.out.println(e.toString());
                    }
                }
                System.out.println("================================");
    			}else {
    				System.out.println("Aucun groupe trouvé avec ce code.");
    			}
    			res.close();
    			pstGroupe.close();
    		}catch(SQLException ex) {
    			System.out.println("Erreur lors de l'affichage du registre: " + ex.getMessage());
    		}finally {
    			maConnexion.liberer();
        }
    }
    public ArrayList<Groupe> listerGroupes() {
    		ArrayList<Groupe> groupes = new ArrayList<>();
        maConnexion.seConnecter();
        try {
            String requete = "SELECT * FROM groupe ORDER BY code";
            ResultSet rs = maConnexion.getStatement().executeQuery(requete);
            
            while (rs.next()) {
                Groupe g = new Groupe(rs.getString("code"),rs.getString("intitule"));
                groupes.add(g);
            }
            rs.close();
        } catch (SQLException ex) {
            System.out.println("✗ Erreur lors de la récupération des groupes: " + ex.getMessage());
        } finally {
            maConnexion.liberer();
        }
        return groupes;
    }
}
