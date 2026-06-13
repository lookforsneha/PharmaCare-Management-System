import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Redirect GET requests to login page
       // response.sendRedirect("login.html");
    	 PrintWriter out = response.getWriter();
    	 out.println("working ");
    	 
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String fullname = request.getParameter("fullname");
        int age = Integer.parseInt(request.getParameter("age"));
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try (Connection conn = DatabaseConnection.getConnection()) {
            String query = "INSERT INTO users (fullname, age, email, phone, username, password,role) VALUES (?, ?, ?, ?, ?, ?,?)";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, fullname);
            pst.setInt(2, age);
            pst.setString(3, email);
            pst.setString(4, phone);
            pst.setString(5, username);
            pst.setString(6, password);
            pst.setString(7, role);

            int rowCount = pst.executeUpdate();

            if (rowCount > 0) {
                // Store user details in session after registration
                HttpSession session = request.getSession();
                session.setAttribute("user", username);

               // response.sendRedirect("user.html");
                out.println("<h3><script>alert('Registration successful! Please login.'); window.location='loginform.html';</script></h3>");
            
            } else {
                out.println("<h3>Registration Failed. Please try again.</h3>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}