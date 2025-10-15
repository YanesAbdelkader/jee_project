package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Classes.Article;

public class ImpVendeur implements IntVendeur {

	@Override
	public boolean consulte(Article A,int id) {
	    	boolean vrefer = true;
	    	int count=0;
	    	try {
	    		String query="SELECT sum(quantite) as count  FROM article WHERE id_A =?";
	            PreparedStatement ps = Singleton.getCon().prepareStatement(query);
	            ps.setInt(1, A.getId());
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                count = rs.getInt("count");
	                break;
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    	if(count == 0 || A.getQuantite()>count) {
	    		vrefer= false;
	    	}
	    if(vrefer) {
	    	try {
	    		String query="UPDATE article SET quantite=(quantite - ?) WHERE id_A =?;";
	    		PreparedStatement ps = Singleton.getCon().prepareStatement(query);
	    		ps.setInt(1, A.getQuantite());
	    		ps.setInt(2, A.getId());
	    		ps.executeUpdate();
	    		ps.close();
	    	}catch (Exception e) {
	    		e.printStackTrace();
	    	}
	    	try {
	    		String query="INSERT INTO panier (id, id_A, qte) VALUES (?, ?, ?)";
	    		PreparedStatement ps = Singleton.getCon().prepareStatement(query);
	    		ps.setInt(1, id);
	    		ps.setInt(2, A.getId());
	    		ps.setInt(3, A.getQuantite());
	    		ps.executeUpdate();
	    		ps.close();
	    	}catch (Exception e) {
	    		e.printStackTrace();
	    	}
	    }
		return vrefer;
	}

}
