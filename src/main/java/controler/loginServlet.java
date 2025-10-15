package controler;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import Classes.Manager;
import Classes.Vendeur;

/**
 * Servlet implementation class loginServlet
 */
public class loginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public loginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
		RequestDispatcher rD=request.getRequestDispatcher("/dashbord");
		RequestDispatcher dis=request.getRequestDispatcher("/Accueil");
		HttpSession session = request.getSession();
		if(session.getAttribute("utilisateur") !=null) {
			if(session.getAttribute("utilisateur")=="admin") {
				rD.forward(request, response);
			}else {
				dis.forward(request, response);
			}
		}else {
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			Vendeur a = new Vendeur(username,password);
			Manager m = new Manager(username,password);
			if(m.connexion().getNom() != null) {
				session.setAttribute("utilisateur", "admin");
				session.setAttribute("username", m.connexion().getUsername());
				session.setAttribute("id",m.connexion().getId());
				rD.forward(request, response);
			}
			if(a.connexion().getNom() != null) {
				session.setAttribute("utilisateur", "vendeur");
				session.setAttribute("username", a.connexion().getUsername());
				session.setAttribute("id",a.connexion().getId());
				dis.forward(request, response);
			}else {
				dispatcher.include(request, response);
			}
		}
	}

}
