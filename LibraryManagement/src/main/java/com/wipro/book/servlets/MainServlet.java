package com.wipro.book.servlets;

import java.io.IOException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if(operation == null){
            response.sendRedirect("Failure.html");
            return;
        }

        if(operation.equals("AddBook")) {

            String result = addBook(request);

            if(result.equals("SUCCESS")) {
                response.sendRedirect("Menu.html");
            }
            else if(result.equals("INVALID")) {
                response.sendRedirect("Invalid.html");
            }
            else {
                response.sendRedirect("Failure.html");
            }

        }
        else if(operation.equals("Search")) {

            String isbn = request.getParameter("isbn");
            BookBean b = viewBook(isbn);

            if(b == null) {
                response.sendRedirect("Invalid.html");
            }
            else {
                HttpSession session = request.getSession();
                session.setAttribute("book", b);

                RequestDispatcher rd = request.getRequestDispatcher("ViewServlet");
                rd.forward(request, response);
            }
        }
    }

    public String addBook(HttpServletRequest request) {

        try {
            String isbn = request.getParameter("isbn");
            String bookName = request.getParameter("bookName");
            String bookType = request.getParameter("bookType");
            String authorName = request.getParameter("authorName");   
            String cost = request.getParameter("cost");
            System.out.println("AUTHOR FROM FORM = " + authorName);
            AuthorBean author = new AuthorDAO().getAuthor(authorName);
            if(author == null){
                System.out.println("Author not found in DB : " + authorName);
                return "INVALID";
            }

            BookBean b = new BookBean();
            b.setIsbn(isbn);
            b.setBookName(bookName);
            b.setBookType(bookType.charAt(0));
            b.setCost(Float.parseFloat(cost));
            b.setAuthor(author);   

            String result = new Administrator().addBook(b);
            return result;

        } catch(Exception e){
            e.printStackTrace();
            return "FAILURE";
        }
    }

    public BookBean viewBook(String isbn) {
        return new Administrator().viewBook(isbn);
    }
}
