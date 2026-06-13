import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out=response.getWriter();
        out.println("working ");
    	HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("loginform.html");
            return;
        }
        out.println("working ");
        String username = (String) session.getAttribute("user");

        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT fullname, age, email, phone, username FROM users WHERE username = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            out.println("connected");
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                // Redirect to profile.html with user details in URL parameters
            	out.println("working ");
                response.sendRedirect("profile.html?fullname=" + rs.getString("fullname") + 
                                      "&age=" + rs.getInt("age") +
                                      "&email=" + rs.getString("email") +
                                      "&phone=" + rs.getString("phone") +
                                      "&username=" + rs.getString("username"));
            } else {
            	out.println("error");
                //response.sendRedirect("user.html");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.html");
        }
    }
}