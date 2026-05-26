package com.abc.libraryServlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/addbook")
public class AddBookServlet extends HttpServlet {
    
    // Crucial: Must be doPost to handle the incoming form POST submission
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        // 1. Pull the data from your AddBook.html form
        String id = req.getParameter("bookId");
        String name = req.getParameter("bookName");
        String price = req.getParameter("bookPrice");
        String author = req.getParameter("bookAuthor");
        
        // 2. Save the fields into the active session memory
        HttpSession session = req.getSession();
        session.setAttribute("savedBookId", id);
        session.setAttribute("savedBookName", name);
        session.setAttribute("savedBookPrice", price);
        session.setAttribute("savedBookAuthor", author);
        
        // 3. FIX: Use sendRedirect instead of RequestDispatcher.forward
        // This forces the browser to hit the dashboard using a clean GET request
        resp.sendRedirect("dashboard");
    }
}
