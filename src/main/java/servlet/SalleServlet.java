package servlet;



import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import model.Salle;
import store.DataStore;

@WebServlet("/salle")
public class SalleServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String nom = req.getParameter("nom");
        int capacite = Integer.parseInt(req.getParameter("capacite"));
        String type = req.getParameter("type");
        double prix = Double.parseDouble(req.getParameter("prix"));
        String localisation = req.getParameter("localisation");

        Salle salle = new Salle();
        salle.setId(DataStore.salles.size() + 1);
        salle.setNom(nom);
        salle.setCapacite(capacite);
        salle.setType(type);
        salle.setPrixHeure(prix);
        salle.setLocalisation(localisation);

        DataStore.salles.add(salle);

        resp.sendRedirect("jsp/admin.jsp");
    }
}
