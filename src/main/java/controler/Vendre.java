package controler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import Classes.Article;
import dao.ImpManager;
import dao.ImpVendeur;

/**
 * Servlet implementation class Vendre
 */
public class Vendre extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Vendre() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession();
		int id = (int) session.getAttribute("id");
		if(session.getAttribute("id")!=null){
			int id_A =Integer.parseInt(request.getParameter("id"));
			String nom = request.getParameter("nom");
			String taille = request.getParameter("taille");
			int quantite =Integer.parseInt(request.getParameter("quantite"));
			float prix = Float.parseFloat(request.getParameter("prix"));
			Article Ar = new Article(id_A,nom,taille,quantite,prix);
			ImpVendeur vendeur = new ImpVendeur();
			if(vendeur.consulte(Ar, id)) {
				request.setAttribute("alertMessage", "Opération accomplie avec succès!");
				request.getRequestDispatcher("/Accueil.jsp").include(request, response);
			}else {
				request.setAttribute("alertMessage", "Il n'y a pas assez de stock! L'opération n'a pas fonctionné!");
				request.getRequestDispatcher("/Accueil.jsp").include(request, response);
			}
		}else{
			request.getRequestDispatcher("/login.jsp").forward(request, response);
		}
	}
}
