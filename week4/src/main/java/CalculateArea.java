

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class CalculateArea
 */
@WebServlet("/CalculateArea")
public class CalculateArea extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		
	 String radius=request.getParameter("rad");
	 double rad=Double.parseDouble("radius");
		
		
	response.setContentType("text/html");	
		
		PrintWriter out= response.getWriter();
		
		
		
		
		if(rad>=0) {
			
			out.println("invalid in");
			
			
			request.getRequestDispatcher("index.html").include(request, response);
		
			return;
			
		}
		double area=3.14 * rad * rad;
    	out.println("<h2>Result</h2>\n");
    	out.println("<p> Radius: " +rad+ "</p>");
    	out.println("<p> Area: " +area+ "</p>");
		
		
		
	}

}
