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
@WebServlet("/searchbook")
public class SearchBook extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

    
        PrintWriter out = resp.getWriter();

        String title = req.getParameter("title");

        try {
          
            Class.forName("com.mysql.cj.jdbc.Driver");

        
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library_management",
                    "root",
                    "root");

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM book WHERE title LIKE ?");

            ps.setString(1, "%" + title + "%");

            
            ResultSet rs = ps.executeQuery();

            boolean found = false;
            out.println("<html>");
            out.println("<body>");
            out.println("<h2>Search Result</h2>");

            while (rs.next()) {
                found = true;

                out.println("ID: " + rs.getInt("id") + "<br>");
                out.println("Title: " + rs.getString("title") + "<br>");
                out.println("Price: " + rs.getDouble("price") + "<br>");
                out.println("Language: " + rs.getString("language") + "<br>");
                out.println("Quantity: " + rs.getInt("quantity") + "<br>");
                out.println("<hr>");
                
            }

            if (!found) {
                out.println("<h3>No Book Found!</h3>");
            }
            out.println("</body>");
            out.println("</html>");

            con.close();

        } catch (Exception e) {
            out.println("<h3>Something went wrong!</h3>");
            e.printStackTrace();
        }
    }

}
