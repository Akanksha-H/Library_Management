
package com.abc.libraryServlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/deletebook")
public class DeleteBookServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        // 1. Fetch the active user session
        HttpSession session = req.getSession(false);
        
        if (session != null) {
            // 2. Clear out the book details from memory
            session.removeAttribute("savedBookId");
            session.removeAttribute("savedBookName");
            session.removeAttribute("savedBookPrice");
            session.removeAttribute("savedBookAuthor");
        }
        
        // 3. Clean redirect to  standalone HTML confirmation layout
        resp.sendRedirect("DeleteBook.html");
    }
}
