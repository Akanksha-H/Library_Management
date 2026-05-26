package com.abc.libraryServlet;

import java.io.IOException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession; // 1. Import Session

public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        
        String userName = req.getParameter("registredName");
        String password = req.getParameter("registrationPassword");
        
        res.setContentType("text/html");
        
       
        HttpSession session = req.getSession();
        String registeredUser = (String) session.getAttribute("savedUser");
        String registeredPassword = (String) session.getAttribute("savedPassword");
        
        if (userName != null && password != null && registeredUser != null && registeredPassword != null &&
            registeredUser.equalsIgnoreCase(userName.trim()) && registeredPassword.equals(password)) {
            
            
            res.sendRedirect("Dashboard.html?name=" + userName);
        } else {
            
            res.sendRedirect("Login.html?error=true"); 
        }
    }
}
