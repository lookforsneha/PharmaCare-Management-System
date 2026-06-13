import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ForgotPasswordServlet")
public class ForgotPasswordServlet extends HttpServlet {
private static final long serialVersionUID = 1L;
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    // Redirect GET requests to login page
   // response.sendRedirect("login.html");
	 PrintWriter out = response.getWriter();
	 out.println("working ");
	 
}

protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
 String identifier = request.getParameter("identifier");


 response.setContentType("text/html");
 PrintWriter out = response.getWriter();

 out.println("<script type='text/javascript'>");
 out.println("alert('If this username or email exists, password reset instructions will be sent.');");
 out.println("location='loginform.html';");
 out.println("</script>");
 }
}
