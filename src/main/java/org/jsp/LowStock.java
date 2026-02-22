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
@WebServlet("/lowstock")
public class LowStock extends HttpServlet{
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        PrintWriter out = resp.getWriter();

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library_management",
                    "root",
                    "root");

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM book WHERE quantity < 2");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            out.println("<h2>Low Stock Books</h2>");

            while (rs.next()) {

                if (!found) {
                    out.println("<h3 style='color:red;'>⚠ Warning! Some books are low in stock!</h3>");
                    found = true;
                }

                out.println("ID: " + rs.getInt("id") + "<br>");
                out.println("Title: " + rs.getString("title") + "<br>");
                out.println("Quantity: " + rs.getInt("quantity") + "<br>");
                out.println("<hr>");
            }

            if (!found) {
                out.println("<h3 style='color:green;'>All Books Are Available ✔️</h3>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Something went wrong!</h3>");
        }
    }

}
