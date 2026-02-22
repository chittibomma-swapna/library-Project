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
@WebServlet("/removebook")
public class RemoveBookById extends HttpServlet{
	@Override

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    int id=Integer.parseInt(req.getParameter("id"));
		PrintWriter out=resp.getWriter();
	    try {
	    	Class.forName("com.mysql.cj.jdbc.Driver");
	    	Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management","root","root");
	    	PreparedStatement ps=connection.prepareStatement("DELETE FROM book where id=?");
	    	ps.setInt(1, id);
	    	int result=ps.executeUpdate();
	    	if(result==1) {
	    		RequestDispatcher dispatcher=req.getRequestDispatcher("/homepage");
	    		dispatcher.forward(req, resp);
	    	}
	    	
	    }
	    catch(Exception e) {
	    	e.printStackTrace();
	    }
	}
}
