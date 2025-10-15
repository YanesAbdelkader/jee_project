package controler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Classes.Article;
import dao.ImpManager;
import dao.Singleton;

/**
 * Servlet implementation class ajouterArServlet
 */
public class ajouterArServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ajouterArServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		if(session.getAttribute("id")!=null){
			String nom = request.getParameter("nom");
			String taille = request.getParameter("taille");
			int quantite =Integer.parseInt(request.getParameter("quantite"));
			float prix = Float.parseFloat(request.getParameter("prix"));
			Article Ar = new Article(nom,taille,quantite,prix);
			ImpManager admin = new ImpManager();
			if(admin.ajouterAr(Ar)) {
			request.getRequestDispatcher("/Articles").forward(request, response);
			}else {
			request.setAttribute("alertMessage", "se Article est deja ajouter!");
			request.getRequestDispatcher("/AjouterAr.jsp").forward(request, response);
			}
		}else{
			request.getRequestDispatcher("/login.jsp").forward(request, response);
		}
	}

}
