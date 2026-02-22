package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/updatebook")
public class UpdateBook extends HttpServlet{
	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    int id=Integer.parseInt(req.getParameter("id"));
	    String price=req.getParameter("price");
		PrintWriter out=resp.getWriter();
	    try {
	    	Class.forName("com.mysql.cj.jdbc.Driver");
	    	Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management","root","root");
	    	PreparedStatement ps=connection.prepareStatement("UPDATE book set price=? where id=?");
	    	
	    	ps.setInt(2, id);
    	 if (price== null) {
	    	out.println("<html>");
	    	out.println("<body>");
	    	out.println("<form action='updatebook' method='get'>");
	        out.println("Enter Price to Update:");
	        out.println("<input type='number' name='price'>");
	        out.println("<input type='hidden' name='id' value='" + id+ "'>");
	        out.println("<button>Update</button>");
	        out.println("</form>");
	    	out.println("</body>");
	    	out.println("</html>");
	    	 }
    	 int price2=Integer.parseInt(price);
    	 ps.setInt(1, price2);
	    	int result=ps.executeUpdate();
	    	if(result==1)
	    	{
	    	RequestDispatcher dispatcher=req.getRequestDispatcher("/homepage");
	    	dispatcher.forward(req, resp);
	    	}	
	    }
	    catch(Exception e) {
	    	e.printStackTrace();
	    }
	}


}
