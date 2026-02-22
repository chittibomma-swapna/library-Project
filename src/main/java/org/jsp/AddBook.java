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
@WebServlet("/book")
public class AddBook extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int id=Integer.parseInt(req.getParameter("id"));
	String title=req.getParameter("title");
	int price=Integer.parseInt(req.getParameter("price"));
	String language=req.getParameter("language");
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management","root","root");
		PreparedStatement ps=connection.prepareStatement("INSERT into book values (?,?,?,?)");
		ps.setInt(1, id);
		ps.setString(2,title);
		ps.setInt(3, price);
		ps.setString(4,language);
		int result=ps.executeUpdate();
		
		PrintWriter out=resp.getWriter();
	    if(result==1) {
		RequestDispatcher dispatcher=req.getRequestDispatcher("AddBook.html");
		dispatcher.forward(req, resp);
		
		}
		else {
			RequestDispatcher dispatcher=req.getRequestDispatcher("AddBook.html");
			out.println("<h2 style=color:red>Please mention all patient details..</h2>");
			dispatcher.include(req, resp);
		}	
	}
	catch(Exception e) {
		e.printStackTrace();
	}		
	}

}
