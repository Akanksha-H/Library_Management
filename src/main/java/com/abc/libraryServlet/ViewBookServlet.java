package com.abc.libraryServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/viewbook")
public class ViewBookServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        
        // 1. Extract values from active session
        HttpSession session = req.getSession(false);
        String id = (session != null && session.getAttribute("savedBookId") != null) ? (String) session.getAttribute("savedBookId") : "No Data";
        String name = (session != null && session.getAttribute("savedBookName") != null) ? (String) session.getAttribute("savedBookName") : "No Data";
        String price = (session != null && session.getAttribute("savedBookPrice") != null) ? (String) session.getAttribute("savedBookPrice") : "No Data";
        String author = (session != null && session.getAttribute("savedBookAuthor") != null) ? (String) session.getAttribute("savedBookAuthor") : "No Data";
        
        // 2. Read the raw static viewbook.html file content
        String filePath = getServletContext().getRealPath("/ViewBook.html");
        String htmlContent = new String(Files.readAllBytes(Paths.get(filePath)));
        
        // 3. Inject the session variables into the template placeholders
        htmlContent = htmlContent.replace("{{ID}}", id);
        htmlContent = htmlContent.replace("{{NAME}}", name);
        htmlContent = htmlContent.replace("{{PRICE}}", price);
        htmlContent = htmlContent.replace("{{AUTHOR}}", author);
        
        // 4. Send the updated HTML content to the user's browser
        out.print(htmlContent);
    }
}
