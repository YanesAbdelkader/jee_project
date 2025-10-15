package Classes;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dao.Singleton;

public class Vendeur extends Utilisateur {

	public Vendeur(int id, String nom, String prenom, String username, String password) {
		super(id, nom, prenom, username, password);
		// TODO Auto-generated constructor stub
	}
	public Vendeur(String nom, String prenom, String username, String password) {
		super(nom, prenom, username, password);
		// TODO Auto-generated constructor stub
	}
	public Vendeur(String username, String password) {
		super(username,password);
	}
	public Vendeur() {
		// TODO Auto-generated constructor stub
	}
	public Vendeur connexion() {
	    Vendeur V = new Vendeur(); // Create a new instance

	    try {
	        String query = "SELECT * FROM vendeur WHERE username = ? AND password = ?";
	        PreparedStatement ps = Singleton.getCon().prepareStatement(query);
	        ps.setString(1, this.getUsername());
	        ps.setString(2, this.getPassword());
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            V.setId(rs.getInt("id"));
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
