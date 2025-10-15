package controler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import Classes.Vendeur;
import dao.ImpManager;

/**
 * Servlet implementation class ModifierVenServlet
 */
public class ModifierVenServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ModifierVenServlet() {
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
		String prenom = request.getParameter("prenom");
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		Vendeur V = new Vendeur(nom,prenom,username,password);
		ImpManager admin = new ImpManager();
		admin.modifierVen(id, V);
		request.getRequestDispatcher("/vendeurs").forward(request, response);
	}
}
