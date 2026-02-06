package servlet;

import java.io.IOException;

import model.Role;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;
import store.DataStore;

@WebServlet("/login")
public class AuthServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = DataStore.users.get(username);

        if (user != null && user.getPassword().equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            if (user.getRole() == Role.ADMIN)
                resp.sendRedirect("jsp/admin.jsp");
            else if (user.getRole() == Role.GESTIONNAIRE)
                resp.sendRedirect("jsp/gestionnaire.jsp");
            else
                resp.sendRedirect("jsp/client.jsp");

        } else {
            resp.sendRedirect("jsp/login.jsp?error=1");
        }
    }
}
