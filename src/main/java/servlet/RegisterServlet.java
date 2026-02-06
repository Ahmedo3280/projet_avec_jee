package servlet;


import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;

import model.User;
import model.Role;
import store.DataStore;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String nom = req.getParameter("nom");
        String prenom = req.getParameter("prenom");
        String entreprise = req.getParameter("entreprise");
        String email = req.getParameter("email");
        String telephone = req.getParameter("telephone");

        if (DataStore.users.containsKey(username)) {
            resp.sendRedirect("jsp/register.jsp?error=exists");
            return;
        }

        User user = new User(username, password, Role.CLIENT);
        user.setNom(nom);
        user.setPrenom(prenom);
        user.setEntreprise(entreprise);
        user.setEmail(email);
        user.setTelephone(telephone);

        DataStore.users.put(username, user);

        resp.sendRedirect("jsp/login.jsp?success=1");
    }
}
