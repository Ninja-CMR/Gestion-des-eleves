package org.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/students/*")
public class EleveServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();

        if (pathInfo != null && pathInfo.equals("/average")) {
            showMoyennePage(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showMoyennePage(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Here we could add logic to fetch student data if available in the future
        // For now, it just displays the placeholder page
        request.setAttribute("contentPage", "/WEB-INF/views/students/moyenne.jsp");
        request.getRequestDispatcher("/main.jsp").forward(request, response);
    }
}
