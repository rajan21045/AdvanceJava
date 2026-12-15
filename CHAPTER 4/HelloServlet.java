// Requires the Servlet API (javax.servlet) on the project classpath.
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

//HttpServlet: Base Class for handling HTTP requests in Java Servlets. It provides methods to handle GET, POST, and other HTTP methods.
public class HelloServlet extends HttpServlet {
    // Handles HTTP GET requests and returns a simple HTML greeting.

    // doGet: Method to handle GET requests. It takes HttpServletRequest and HttpServletResponse as parameters.
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{

        //setContentType: Sets the MIME type of the response to "text/html", indicating that the response will be HTML content.
        response.setContentType("text/html");

        // PrintWriter: Used to send character text to the client. It is obtained from the HttpServletResponse object.
        // getWriter: Returns a PrintWriter object that can send character text to the client.
        PrintWriter out = response.getWriter();

        // Generates a simple HTML response with a greeting message.
        // println: Writes the specified string followed by a newline to the output stream.
        out.println("<h1>Hello Java Servlet</h1>");
    }
}