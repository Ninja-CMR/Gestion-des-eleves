package org.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.db.UserDB;
import org.example.models.User;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/users/*")
public class UserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo(); // /list, /create, /edit, /delete

        if (pathInfo == null || pathInfo.equals("/list")) {
            listUsers(request, response);
        } else if (pathInfo.equals("/create")) {
            showCreateForm(request, response);
        } else if (pathInfo.equals("/edit")) {
            showEditForm(request, response);
        } else if (pathInfo.equals("/delete")) {
            deleteUser(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/create")) { // Assuming /users/ or /users/create for new user POST
            createUser(request, response);
        } else if (pathInfo.equals("/update")) { // Assuming /users/update for updating user POST
            updateUser(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void listUsers(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("users", UserDB.getAllUsers());
        request.setAttribute("contentPage", "/WEB-INF/views/users/listUsers.jsp"); // Path relative to webapp
        request.getRequestDispatcher("/main.jsp").forward(request, response);
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("user", new User()); // Empty user for the form
        request.setAttribute("formTitle", "Créer un nouvel utilisateur");
        request.setAttribute("formAction", request.getContextPath() + "/users/create");
        request.setAttribute("contentPage", "/WEB-INF/views/users/formUser.jsp");
        request.getRequestDispatcher("/main.jsp").forward(request, response);
    }

    private void createUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String grade = request.getParameter("grade");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (!password.equals(confirmPassword)) {
            request.setAttribute("errorMessage", "Les mots de passe ne correspondent pas.");
            request.setAttribute("user", new User(nom, prenom, grade, email, "")); // Keep other fields
            request.setAttribute("formTitle", "Créer un nouvel utilisateur");
            request.setAttribute("formAction", request.getContextPath() + "/users/create");
            request.setAttribute("contentPage", "/WEB-INF/views/users/formUser.jsp");
            request.getRequestDispatcher("/main.jsp").forward(request, response);
            return;
        }
        
        if (UserDB.findUserByEmail(email).isPresent()) {
            request.setAttribute("errorMessage", "Un utilisateur avec cet email existe déjà.");
            request.setAttribute("user", new User(nom, prenom, grade, email, ""));
            request.setAttribute("formTitle", "Créer un nouvel utilisateur");
            request.setAttribute("formAction", request.getContextPath() + "/users/create");
            request.setAttribute("contentPage", "/WEB-INF/views/users/formUser.jsp");
            request.getRequestDispatcher("/main.jsp").forward(request, response);
            return;
        }

        User newUser = new User(nom, prenom, grade, email, password);
        UserDB.addUser(newUser);
        response.sendRedirect(request.getContextPath() + "/users/list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String emailToEdit = request.getParameter("email");
        Optional<User> userOptional = UserDB.findUserByEmail(emailToEdit);

        if (userOptional.isPresent()) {
            request.setAttribute("user", userOptional.get());
            request.setAttribute("formTitle", "Modifier l'utilisateur");
            request.setAttribute("formAction", request.getContextPath() + "/users/update");
            request.setAttribute("contentPage", "/WEB-INF/views/users/formUser.jsp");
            request.getRequestDispatcher("/main.jsp").forward(request, response);
        } else {
            // User not found, redirect to list with an error or show 404
            response.sendRedirect(request.getContextPath() + "/users/list"); // Or show an error
        }
    }

    private void updateUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email"); // Email is usually immutable or passed as hidden field
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String grade = request.getParameter("grade");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (!password.equals(confirmPassword)) {
            request.setAttribute("errorMessage", "Les mots de passe ne correspondent pas.");
            Optional<User> existingUser = UserDB.findUserByEmail(email);
            if (existingUser.isPresent()) {
                 User userWithInput = existingUser.get();
                 userWithInput.setNom(nom);
                 userWithInput.setPrenom(prenom);
                 userWithInput.setGrade(grade);
                 userWithInput.setPassword(""); // Clear password field on error
                 request.setAttribute("user", userWithInput);
            }
            request.setAttribute("formTitle", "Modifier l'utilisateur");
            request.setAttribute("formAction", request.getContextPath() + "/users/update");
            request.setAttribute("contentPage", "/WEB-INF/views/users/formUser.jsp");
            request.getRequestDispatcher("/main.jsp").forward(request, response);
            return;
        }

        User updatedUser = new User(nom, prenom, grade, email, password);
        UserDB.updateUser(updatedUser);
        response.sendRedirect(request.getContextPath() + "/users/list");
    }

    private void deleteUser(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String emailToDelete = request.getParameter("email");
        UserDB.deleteUser(emailToDelete);
        response.sendRedirect(request.getContextPath() + "/users/list");
    }
}
