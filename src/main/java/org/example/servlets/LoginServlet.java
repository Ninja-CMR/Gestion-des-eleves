package org.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.db.UserDB;
import org.example.models.User;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Vérification des identifiants (hardcodés pour l'instant)
        Optional<User> userOptional = UserDB.findUserByEmail(email);

        if (userOptional.isPresent() && userOptional.get().getPassword().equals(password)) {
            // Authentification réussie
            HttpSession session = request.getSession();
            session.setAttribute("currentUser", userOptional.get()); // Stocke l'utilisateur dans la session
            response.sendRedirect("main"); // Redirige vers la page principale
        } else {
            // Authentification échouée
            request.setAttribute("errorMessage", "Email ou mot de passe incorrect.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Just forward to login.jsp for GET requests (e.g., direct access)
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}
