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

import com.mysql.cj.protocol.Resultset;
@WebServlet("/signup")
public class SignUp extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException, IOException {
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String name=req.getParameter("name");
		long number=Long.parseLong(req.getParameter("number"));
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management","root","root");
			PreparedStatement ps=connection.prepareStatement("INSERT into hr values (?,?,?,?)");
		
			ps.setString(1, email);
			ps.setString(2, name);
			ps.setString(3, password);
			ps.setLong(4, number);
			
			int result=ps.executeUpdate();
			PrintWriter out=resp.getWriter();
			if(result==1) {
				RequestDispatcher dispatcher=req.getRequestDispatcher("Login.html");
				dispatcher.forward(req, resp);
			}
			else {
				out.println("<h1>SignUp Unsuccessful...</h1>");
			}
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}	
	}
}









