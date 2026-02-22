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
@WebServlet("/checkbook")
public class CheckAvailability extends HttpServlet {
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	       
	        PrintWriter out = resp.getWriter();

	        int bookId = Integer.parseInt(req.getParameter("id"));

	        try {

	         
	            Class.forName("com.mysql.cj.jdbc.Driver");

	          
	            Connection con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/library_management", "root", "root");

	          
	            PreparedStatement ps = con.prepareStatement(
	                    "select * from book where id=?");

	            ps.setInt(1, bookId);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {

	                int quantity = rs.getInt("quantity");

	                if (quantity > 0) {
	                	out.println("<html>");
	                	out.println("<body>");
	                	out.println("<h3 style='color:red;'>Book is Available </h3>" );
	                    out.println("<p align=center>Available Quantity: " + quantity + "</p>");
	                } else {
	                    out.println("<h3>Book is Out of Stock ❌</h3>");
	                }

	            } else {
	                out.println("<h3>Book Not Found ❌</h3>");
	            }
	            out.println("</body>");
	            out.println("</html>");

	        } catch (Exception e) {
	            e.printStackTrace();
	            out.println("<h3>Something went wrong ❌</h3>");
	        }
	    }

}
