package controler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Classes.Article;
import dao.ImpManager;
import dao.Singleton;

/**
 * Servlet implementation class Search
 */
public class Search extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Search() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		ArrayList<Article> listA=new ArrayList<Article>();
		String search= request.getParameter("Search");
		ImpManager admin = new ImpManager();
		ArrayList<Article> list = admin.afficherAr();
		for(Article article : list) {
			if(article.getNom().contains(search) || article.getTaille().contains(search)) {
				listA.add(article);
			}
		}
		request.setAttribute("result", listA);
		request.getRequestDispatcher("/Accueil.jsp").forward(request, response);
	}
}
