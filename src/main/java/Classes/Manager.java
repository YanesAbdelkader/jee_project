package Classes;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dao.Singleton;

public class Manager extends Utilisateur {

	public Manager(int id, String nom, String prenom, String username, String password) {
		super(id, nom, prenom, username, password);
	}
	public Manager(String nom, String prenom, String username, String password) {
		super(nom, prenom, username, password);
	}
	public Manager(String username, String password) {
		super(username,password);
	}
	public Manager() {
		// TODO Auto-generated constructor stub
	}
	public Manager connexion() {
		Manager V = new Manager(); 
		try {
	        String query = "SELECT * FROM manager WHERE username = ? AND password = ?";
	        PreparedStatement ps = Singleton.getCon().prepareStatement(query);
	        ps.setString(1, this.getUsername());
	        ps.setString(2, this.getPassword());
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            V.setId(rs.getInt("id_M"));
	            V.setNom(rs.getString("nom"));
	            V.setPrenom(rs.getString("prenom"));
	            V.setUsername(rs.getString("username"));
	            V.setPassword(rs.getString("password"));
	            break;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return V;
	}

}
