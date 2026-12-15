// Requires the Servlet API (javax.servlet) on the project classpath.
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class HelloServlet extends HttpServlet {
    // Handles HTTP GET requests and returns a simple HTML greeting.
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1>Hello Java Servlet</h1>");
    }
}