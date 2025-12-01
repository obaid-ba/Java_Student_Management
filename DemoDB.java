package Atelier08;
import java.sql.*;

public class DemoDB {
	public static void main(String[] args) {
		try {
			String url = "jdbc:mysql://localhost/javadb";
			String login = "root";
			String passwd = "";

			Connection cnx=null;

			Class.forName("com.mysql.cj.jdbc.Driver");

			cnx=DriverManager.getConnection(url,login, passwd);

			Statement st=cnx.createStatement();

			ResultSet rs=st.executeQuery("select * from etudiant");

			while(rs.next()) {
				System.out.println(rs.getString("cin")+ " " + rs.getString(2) + " " + rs.getString(3));
			}
			PreparedStatement pst = cnx.prepareStatement("select * from Etudiant where nom=? and prenom=?");
			pst.setString(1,"ben ali");
			pst.setString(2, "obaid allah");
			ResultSet  rs2=pst.executeQuery();
			System.out.println("\n===== Recherche d'étudiant =====");
			if(rs2.next()) {
                System.out.println("Étudiant trouvé:");
                System.out.println("CIN: " + rs2.getString("cin"));
                System.out.println("Nom: " + rs2.getString("nom"));
                System.out.println("Prénom: " + rs2.getString("prenom"));
            } else {
                System.out.println("Aucun étudiant trouvé avec ces critères.");
            }
			rs2.close();
			cnx.close();
			st.close();
			rs.close();
			}catch(SQLException | ClassNotFoundException e){
				System.out.println(e.getMessage());
			}
		}
	}

