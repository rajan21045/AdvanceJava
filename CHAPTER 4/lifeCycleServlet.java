import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class lifeCycleServlet extends HttpServlet {
    public void init() {
        System.out.println("Servlet is being initialized");
    }

    protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h1>Servlet is in service method</h1>");
    }

    public void destroy() {
        System.out.println("Servlet is being destroyed");
    }
}