package com.abc.libraryServlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        // 1. Session Security Check
        HttpSession session = req.getSession(false);
        String savedUser = (session != null) ? (String) session.getAttribute("savedUser") : null;
        
        if (savedUser == null) {
            // No session active? Force boot back to login screen
            resp.sendRedirect("Login.html");
            return;
        }

        // 2. Extract the name parameter sent from the login process
        String userName = req.getParameter("registredName");
        if (userName == null || userName.isEmpty()) {
            userName = savedUser; // Fallback to session name if parameter is missing
        }

        // 3. Forward to dashboard UI file
        req.getRequestDispatcher("Dashboard.html?name=" + userName).forward(req, resp);
    }
}
