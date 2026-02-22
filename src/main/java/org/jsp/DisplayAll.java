package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/displayall")
public class DisplayAll extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			try {
				Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management","root","root");
				PreparedStatement ps=connection.prepareStatement("SELECT * FROM book");
				ResultSet set=ps.executeQuery();
				out.println("<html>");
			    out.println("<body>");
			    out.println("<table border=1>");
			    out.println("<tr>");
			    out.println("<th>Id</th><th>Title</th><th>Price</th><th>Language</th>");
			    out.println("</tr>");
				if(set.next()) {
					do {
						int book_id=set.getInt("id");
						String book_title=set.getString("title");
						int price=set.getInt("price");
						String language=set.getString("language");
					    
					    out.println("<tr>");
					    out.println("<td>"+book_id+"</td>");
					    out.println("<td>"+book_title+"</td>");
					    out.println("<td>"+price+"</td>");
					    out.println("<td>"+language+"</td>");
					    out.println("<td>"+"<a href=delete?id="+book_id+"><button>Delete</button></a></td>");
					    out.println("<td>"+"<a href=updatebook?id="+book_id+"><button>Update</button></a></td>");
	
	
					}while(set.next());
					out.println("</body>");
					out.println("</html>");
				}	
			} catch (SQLException e) {
				
				e.printStackTrace();
			}		
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

}
