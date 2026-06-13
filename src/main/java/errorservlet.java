import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/errorservlet")
public class errorservlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Throwable throwable = (Throwable) request.getAttribute("javax.servlet.error.exception");
        Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
        String servletName = (String) request.getAttribute("javax.servlet.error.servlet_name");
        String requestUri = (String) request.getAttribute("javax.servlet.error.request_uri");

        if (servletName == null) {
            servletName = "Unknown";
        }

        if (requestUri == null) {
            requestUri = "Unknown";
        }

        response.setContentType("text/html");
        response.getWriter().println("<html><head><title>Error</title></head><body>");
        response.getWriter().println("<h2>Oops! Something went wrong</h2>");
        response.getWriter().println("<p>Status Code: " + statusCode + "</p>");
        response.getWriter().println("<p>Servlet Name: " + servletName + "</p>");
        response.getWriter().println("<p>Requested URI: " + requestUri + "</p>");
        
        if (throwable != null) {
            response.getWriter().println("<p>Exception: " + throwable.getClass().getName() + "</p>");
            response.getWriter().println("<p>Message: " + throwable.getMessage() + "</p>");
        }
        response.getWriter().println("<a href='index.jsp'>Back to Home</a>");
        response.getWriter().println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}