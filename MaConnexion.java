package Atelier08;
import java.sql.*;

import java.sql.SQLException;

public class MaConnexion {
	private String url;
	private String login;
	private String passwd;
	private Connection cnx;
	private Statement st;
	private ResultSet rs;
	public MaConnexion() {
        this.url = "jdbc:mysql://localhost/javadb";
        this.login = "root";
        this.passwd = "";
        this.cnx = null;
        this.st = null;
        this.rs = null;
	}
	public Statement getStatement() {
		return st;
	}
	public ResultSet getResultSet() {
		return rs;
	}
	public void seConnecter() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cnx = DriverManager.getConnection(url,login,passwd);
			st = cnx.createStatement();
		}catch(SQLException | ClassNotFoundException e) {
			System.out.println("Driver non trouvé: " + e.getMessage());
		}
	}
	public void liberer() {
        try {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (cnx != null) cnx.close();
            System.out.println("Ressources libérées!");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la libération: " + e.getMessage());
        }
	}
	public Connection getConnection() {
        return cnx;
    }
}











