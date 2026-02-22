package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/homepage")
public class Homepage extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {
	    doGet(req, resp);
	}

	protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
        HttpSession session=req.getSession();
		
		String name =(String) session.getAttribute("name");
		out.println("<h1>Hi..."+name+"</h1>");
		out.println("<h1 style=color:red> Home Page...</h1>"); 
		out.println("<br>");
		out.println("<br>");
		out.print("<a href='profile'><button>Profile</button></h1>");
//		out.println("<br>");
//		out.println("<br>");
		out.println("<a href=AddBook.html><button>Add Book</button></a>");
//		out.println("<br>");
//		out.println("<br>");
		out.println("<a href=displayThroughId.html><button>Display Book By Id</button></a>");
//		out.println("<br>");
//		out.println("<br>");
		out.println("<a href=RemoveThroughId.html><button>Remove Book By Id</button></a>");
//		out.println("<br>");
//		out.println("<br>");
		out.println("<a href=UpdateThroughId.html><button>Update Book By Id</button></a>");
//		out.println("<br>");
//		out.println("<br>");
		out.println("<a href=displayall><button>DisplayAll</button></a>");
		
//		out.println("<br>");
//		out.println("<br>");
		out.println("<a href=lowstock><button>Check Low Stock Books</button></a>");
//		out.println("<br>");
//		out.println("<br>");
		out.println("<a href=Search.html><button>Search Books</button></a>");
//		out.println("<br>");
//		out.println("<br>");
		out.println("<a href=IssueBook.html><button>Issue Books</button></a>");
		out.println("<a href=checkavailability.html><button>Check Book Availability</button></a>");
		out.println("<a href=logout><button>LogOut</button></a>");
		

		
		
	}
	
	
}
