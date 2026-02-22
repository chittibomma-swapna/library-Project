package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/login")
public class Login extends HttpServlet{
	@Override
	public void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		PrintWriter out=resp.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management","root","root");
			PreparedStatement ps=connection.prepareStatement("SELECT * FROM hr where email=?");
			ps.setString(1, email);
			ResultSet set=ps.executeQuery();
			
			if(set.next()) {
				String dbpassword=set.getString("password");
				String name=set.getString("name");
				if(dbpassword.equals(password)) {
//					RequestDispatcher dispatcher=req.getRequestDispatcher("Homepage");
//					dispatcher.forward(req,resp);

					HttpSession session = req.getSession();
					session.setAttribute("name", name);
					session.setAttribute("password", password);
					session.setAttribute("email", email);
					long number = set.getLong("number");
					session.setAttribute("number", number);
					resp.sendRedirect("homepage?name="+name);
				}
				else {
					//throw new RuntimeException("Password invalid");
					RequestDispatcher dispatcher=req.getRequestDispatcher("Login.html");
					out.println("<h1>Invalid Password</h1>");
					dispatcher.include(req, resp);
				}
			}
			else {
				//throw new RuntimeException("user not found with this email : "+email);
				RequestDispatcher dispatcher=req.getRequestDispatcher("Login.html");
				out.println("<h1>Invalid Email</h1>");
				dispatcher.include(req, resp);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
