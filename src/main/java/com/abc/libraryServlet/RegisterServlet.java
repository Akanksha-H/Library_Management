package com.abc.libraryServlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession; // 1. Import Session

public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String userName = req.getParameter("registredName");
        String password = req.getParameter("registrationPassword");
        
        if (userName != null && !userName.trim().isEmpty() && 
            password != null && !password.trim().isEmpty()) {
            
            // 2. Save the newly registered credentials into the Session
            HttpSession session = req.getSession();
            session.setAttribute("savedUser", userName.trim());
            session.setAttribute("savedPassword", password); // Store password to check during login
            
            // Redirect to Login page (Match your file's capital 'L')
            res.sendRedirect("Login.html");
        } else {
            res.sendRedirect("Register.html?reason=empty_fields");
        }
    }
}
