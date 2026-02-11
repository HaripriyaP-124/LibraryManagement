package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {

    public int createBook(BookBean bookBean) {
        try {
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Book_Tbl (ISBN, Book_Title, Author_Code, Book_Type, Book_Cost) VALUES (?,?,?,?,?)"
            );

            ps.setString(1, bookBean.getIsbn());
            ps.setString(2, bookBean.getBookName());
            ps.setInt(3, bookBean.getAuthor().getAuthorCode());
            ps.setString(4, String.valueOf(bookBean.getBookType()));
            ps.setFloat(5, bookBean.getCost());

            int rs = ps.executeUpdate();

            if(rs > 0) {
                return 1;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public BookBean fetchBook(String isbn) {
        try {
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT a.Author_Code,a.Author_Name,a.Contact_No," +
                "b.ISBN,b.Book_Title,b.Book_Type,b.Book_Cost " +
                "FROM Book_Tbl b JOIN Author_Tbl a " +
                "ON b.Author_Code = a.Author_Code WHERE b.ISBN=?"
            );

            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                AuthorBean author = new AuthorBean();
                author.setAuthorCode(rs.getInt(1));
                author.setAuthorName(rs.getString(2));
                author.setContactNo(rs.getLong(3));

                BookBean book = new BookBean();
                book.setIsbn(rs.getString(4));
                book.setBookName(rs.getString(5));
                book.setBookType(rs.getString(6).charAt(0));
                book.setCost(rs.getFloat(7));
                book.setAuthor(author);

                return book;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
