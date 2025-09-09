package Akash;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/HtmlServlet")
public class HtmlServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public HtmlServlet() {
        super();
    }

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
		PrintWriter pw=res.getWriter();
		
		String name=req.getParameter("username");
		String age=req.getParameter("age");
		
		System.out.println(name);
		System.out.println(age);
		pw.println("<html>");
		pw.println("<body style='font-family:Arial;background-color:#f2f2f2;'>");
		pw.println("<head><title>Response Page</title></head>");
		
		pw.println("<h2 style='color:blue;'>Servlet Genterated Html</h2>");
		pw.println("<p><b>Hello, "+name+"!</b></p>");
		pw.println("<p>Your age is:"+age+"</p>");
		
		pw.println("<h3>Your details in table</h3>");
		pw.println("<table border='1' cellpadding='10'>");
		pw.println("<tr><th>Name</th><th>age</th></tr>");
		pw.println("<tr><td>"+name+"</td><td>"+age+"</td></tr>");
		pw.println("</table>");
		
		pw.println("</body>");
		pw.println("</html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}