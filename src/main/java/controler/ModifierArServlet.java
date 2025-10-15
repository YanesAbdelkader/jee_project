package controler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import Classes.Article;
import Classes.Vendeur;
import dao.ImpManager;

/**
 * Servlet implementation class ModifierArServlet
 */
public class ModifierArServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ModifierArServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id = Integer.parseInt(request.getParameter("id"));
		String nom = request.getParameter("nom");
		String taille = request.getParameter("taille");
		int quantite =Integer.parseInt(request.getParameter("quantite"));
		float prix =Float.parseFloat(request.getParameter("prix"));
		Article A = new Article(nom,taille,quantite,prix);
		ImpManager admin = new ImpManager();
		admin.modifierAr(id, A);
		request.getRequestDispatcher("/Articles").forward(request, response);
	}
}
