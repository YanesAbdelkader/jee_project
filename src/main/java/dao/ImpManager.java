package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Classes.Article;
import Classes.Manager;
import Classes.Vendeur;

public class ImpManager implements IntManager {

	@Override
	public boolean ajouterAr(Article A) {
		boolean ajouter=true;
		try {
	        String query = "SELECT * FROM article WHERE nom_A = ? and taille = ?";
	        PreparedStatement ps = Singleton.getCon().prepareStatement(query);
	        ps.setString(1, A.getNom());
	        ps.setString(2, A.getTaille());
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            ajouter=false;
	            break;
	        }
	        }catch (Exception e) {
				e.printStackTrace();
			}
		if(ajouter) {
		try {
			String query= "Insert into article(nom_A,taille,quantite, prix) value(?,?,?,?)";
			PreparedStatement ps = Singleton.getCon().prepareStatement(query);
			ps.setString(1, A.getNom());
			ps.setString(2, A.getTaille());
			ps.setInt(3, A.getQuantite());
			ps.setFloat(4, A.getPrix());
			ps.executeUpdate();
			ps.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
		}
		return ajouter;
	}

	@Override
	public void supprimerAr(int id) {
		try {
			String query="DELETE FROM article WHERE id_A =?;";
			PreparedStatement ps = Singleton.getCon().prepareStatement(query);
			ps.setInt(1, id);
			ps.executeUpdate();
			query="DELETE FROM panier WHERE id_A =?;";
			ps = Singleton.getCon().prepareStatement(query);
			ps.setInt(1, id);
			ps.executeUpdate();
			ps.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean ajouterVen(Vendeur V) {
		boolean ajouter=true;
		try {
	        String query = "SELECT * FROM vendeur WHERE username= ? and password= ? ";
	        PreparedStatement ps = Singleton.getCon().prepareStatement(query);
	        ps.setString(1, V.getUsername());
	        ps.setString(2, V.getPassword());
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            ajouter=false;
	            break;
	        }
	        }catch (Exception e) {
				e.printStackTrace();
			}
		if(ajouter) {
		try {
			String query= "Insert into vendeur(nom,prenom,username,password) value(?,?,?,?)";
			PreparedStatement ps = Singleton.getCon().prepareStatement(query);
			ps.setString(1, V.getNom());
			ps.setString(2, V.getPrenom());
			ps.setString(3, V.getUsername());
			ps.setString(4, V.getPassword());
			ps.executeUpdate();
			ps.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
		}
		return ajouter;
	}

	@Override
	public void supprimerVen(int id) {
		try {
			String query="DELETE FROM vendeur WHERE id =?;";
			PreparedStatement ps = Singleton.getCon().prepareStatement(query);
			ps.setInt(1, id);
			ps.executeUpdate();
			query="DELETE FROM panier WHERE id =?;";
			ps = Singleton.getCon().prepareStatement(query);
			ps.setInt(1, id);
			ps.executeUpdate();
			ps.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void modifierAr(int id, Article A) {
		try {
			String query="UPDATE article SET nom_A=?,taille=?, quantite=?, prix=? WHERE id_A =?;";
			PreparedStatement ps = Singleton.getCon().prepareStatement(query);
			ps.setString(1, A.getNom());
			ps.setString(2, A.getTaille());
			ps.setInt(3, A.getQuantite());
			ps.setFloat(4, A.getPrix());
			ps.setInt(5, id);
			ps.executeUpdate();
			ps.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void modifierVen(int id, Vendeur V) {
		try {
			String query="UPDATE vendeur SET nom=?,prenom=?, username=?, password=? WHERE id =?;";
			PreparedStatement ps = Singleton.getCon().prepareStatement(query);
			ps.setString(1, V.getNom());
			ps.setString(2, V.getPrenom());
			ps.setString(3, V.getUsername());
			ps.setString(4, V.getPassword());
			ps.setInt(5, id);
			ps.executeUpdate();
			ps.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public ArrayList<Vendeur> afficherVen() {
		ArrayList<Vendeur> listV = new ArrayList<Vendeur>();
		try {
			String query="Select * From vendeur";
			PreparedStatement ps = Singleton.getCon().prepareStatement(query);
			ResultSet rs = ps.executeQuery(query);
			while(rs.next()) {
				int id = rs.getInt("id");
				String nom = rs.getString("nom");
				String prenom = rs.getString("prenom");
				String username = rs.getString("username");
				String password = rs.getString("password");
				listV.add(new Vendeur(id,nom,prenom,username,password));
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return listV;
	}

	@Override
	public ArrayList<Article> afficherAr() {
		ArrayList<Article> listA = new ArrayList<Article>();
		try {
			String query="Select * From article";
			PreparedStatement ps = Singleton.getCon().prepareStatement(query);
			ResultSet rs = ps.executeQuery(query);
			while(rs.next()) {
				int id = rs.getInt("id_A");
				String nom = rs.getString("nom_A");
				String taille = rs.getString("taille");
				int quantite = rs.getInt("quantite");
				float prix = rs.getFloat("prix");
				listA.add(new Article(id, nom, taille, quantite, prix));
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return listA;
	}

	@Override
	public ArrayList<Article> afficherArVent() {
		ArrayList<Article> listA = new ArrayList<Article>();
		try {
			String query="SELECT DISTINCT *,Sum(qte) FROM vendeur JOIN panier ON vendeur.id = panier.id JOIN article ON panier.id_A = article.id_A GROUP BY panier.id,panier.id_A;";
			PreparedStatement ps = Singleton.getCon().prepareStatement(query);
			ResultSet rs = ps.executeQuery(query);
			while(rs.next()) {
				int id = rs.getInt("id");
				String nom = rs.getString("nom_A");
				String taille = rs.getString("taille");
				int quantite = rs.getInt("Sum(qte)");
				float prix = (rs.getFloat("prix")*quantite);
				listA.add(new Article(id, nom, taille, quantite, prix));
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return listA;
	}

	@Override
	public Article trouverAr(int id) {
		Article V = new Article(); 
		try {
	        String query = "SELECT * FROM article WHERE id_A = ? ";
	        PreparedStatement ps = Singleton.getCon().prepareStatement(query);
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            V.setId(rs.getInt("id_A"));
	            V.setNom(rs.getString("nom_A"));
	            V.setTaille(rs.getString("taille"));
	            V.setQuantite(rs.getInt("quantite"));
	            V.setPrix(rs.getFloat("prix"));
	            break;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return V;
	}

	@Override
	public Vendeur trouverVen(int id) {
		Vendeur V = new Vendeur();
		try {
	        String query = "SELECT * FROM vendeur WHERE id = ? ";
	        PreparedStatement ps = Singleton.getCon().prepareStatement(query);
	        ps.setInt(1, id);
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
