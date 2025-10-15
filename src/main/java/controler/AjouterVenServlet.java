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

import Classes.Vendeur;
import dao.ImpManager;
import dao.Singleton;

/**
 * Servlet implementation class AjouterVenServlet
 */
public class AjouterVenServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AjouterVenServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession();
		if(session.getAttribute("id")!=null){
			String nom = request.getParameter("nom");
			String prenom = request.getParameter("prenom");
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			Vendeur vendeur = new Vendeur(nom,prenom,username,password);
    		ImpManager admin = new ImpManager();
    		if(admin.ajouterVen(vendeur)) {
    			request.getRequestDispatcher("/vendeurs").forward(request, response);
    		}else {
    			request.setAttribute("alertMessage", "se Vendeur est deja ajouter!");
    			request.getRequestDispatcher("/AjouterVen.jsp").include(request, response);
    		}
		}else{
			request.getRequestDispatcher("/login.jsp").forward(request, response);
		}
	}
}
