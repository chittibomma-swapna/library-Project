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
@WebServlet("/displaybook")
public class DisplayBookById extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    int id=Integer.parseInt(req.getParameter("id"));
		PrintWriter out=resp.getWriter();
	    try {
	    	Class.forName("com.mysql.cj.jdbc.Driver");
	    	Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management","root","root");
	    	PreparedStatement ps=connection.prepareStatement("SELECT * FROM book where id=?");
	    	ps.setInt(1, id);
	    	ResultSet set=ps.executeQuery();
	    	out.println("<html>");
	    	out.println("<body>");
	    	out.println("<table border=1>");
	    	out.println("<tr>");
	    	out.println("<th>Id</th><th>Title</th><th>Price</th><th>Language</th>");
	    	out.println("</tr>");
	    	
	    	
	    	while(set.next()) {
	    		
	    		out.println("<tr>");
	    		out.println("<td>"+set.getInt("id")+"</td>");
	    		out.println("<td>"+set.getString("title")+"</td>");
	    		out.println("<td>"+set.getInt("price")+"</td>");
	    		out.println("<td>"+set.getString("language")+"</td>");
	    		out.println("</tr>");
	    		out.println("</body>");
	    		out.println("</html>");
	    		
	    	}
	    	
	    	
	    	
	    	
	    	
	    }
	    catch(Exception e) {
	    	e.printStackTrace();
	    }
			
	}

}
