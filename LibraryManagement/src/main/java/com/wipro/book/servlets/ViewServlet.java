package com.wipro.book.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import com.wipro.book.bean.BookBean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession();

        BookBean b = (BookBean) session.getAttribute("book");
        if(b == null || b.getAuthor() == null){
            out.print("<html><body>");
            out.print("<h3>Book or Author data not found</h3>");
            out.print("</body></html>");
            return;
        }

        out.print("<html><body>");
        out.print("<h3>Book Information</h3>");
        out.print("<br>Book Title : " + b.getBookName());
        out.print("<br><br>Author Name : " + b.getAuthor().getAuthorName());
        out.print("<br><br>Author Contact : " + b.getAuthor().getContactNo());
        out.print("<br><br>Book Price : " + b.getCost());
        out.print("<br><br>Book ISBN : " + b.getIsbn());
        out.print("</body></html>");
    }
}
