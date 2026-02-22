package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/issue")
public class IssueBook extends HttpServlet{
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String id=req.getParameter("id");
        int userId = Integer.parseInt(req.getParameter("user_id"));
      
        PrintWriter out = resp.getWriter();

        try {

          
            Class.forName("com.mysql.cj.jdbc.Driver");

          
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library_management",
                    "root",
                    "root");

           
            PreparedStatement ps1 = con.prepareStatement(
                    "SELECT quantity FROM book WHERE id=?");
            int bookId=Integer.parseInt(id);
            ps1.setInt(1, bookId);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                int quantity = rs.getInt("quantity");

                if (quantity > 0) {

                	PreparedStatement ps2 = con.prepareStatement(
                		    "INSERT INTO issue_book (book_id, user_id, issue_date, due_date, status) " +
                		    "VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 7 DAY), 'ISSUED')"
                		);
                 
                    ps2.setInt(1, bookId);
                    ps2.setInt(2, userId);

                    ps2.executeUpdate();

                   
                    PreparedStatement ps3 = con.prepareStatement(
                            "UPDATE book SET quantity = quantity - 1 WHERE id=?");

                    ps3.setInt(1, bookId);
                    ps3.executeUpdate();

                    out.println("<h3>Book Issued Successfully!</h3>");

                } else {
                    out.println("<h3>Book Not Available!</h3>");
                }

            } else {
                out.println("<h3>Invalid Book ID!</h3>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Something went wrong!</h3>");
        }
    }

}
