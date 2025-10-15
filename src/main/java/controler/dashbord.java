package controler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Classes.Vendeur;
import dao.Singleton;

/**
 * Servlet implementation class dashbord
 */
public class dashbord extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public dashbord() {
        super();
        // TODO Auto-generated constructor stub
    }
    public String counter(String query) {
        String count = "";

        try {
            PreparedStatement ps = Singleton.getCon().prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                count = rs.getString("count");
                break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String query1="SELECT count(id_A) as count  FROM article";
		String query2="SELECT count(id) as count FROM vendeur";
		String query3="SELECT count(id_P) as count FROM panier";
		request.setAttribute("articles", counter(query1));
		request.setAttribute("vendeurs", counter(query2));
		request.setAttribute("articleV", counter(query3));
		request.getRequestDispatcher("/dashbord.jsp").forward(request, response);
	}

}
