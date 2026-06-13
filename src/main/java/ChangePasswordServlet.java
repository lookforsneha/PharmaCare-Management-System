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

@WebServlet("/ChangePasswordServlet")
public class ChangePasswordServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get the logged-in user's ID from session
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }
        String username = (String) session.getAttribute("username");

        // Get user input
        String oldPassword = request.getParameter("old_password");
        String newPassword = request.getParameter("new_password");
        String confirmPassword = request.getParameter("confirm_password");

        // Validate inputs
        if (oldPassword == null || newPassword == null || confirmPassword == null || 
            oldPassword.trim().isEmpty() || newPassword.trim().isEmpty() || confirmPassword.trim().isEmpty()) {
            out.println("<h3 class='text-danger'>All fields are required!</h3>");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            out.println("<h3 class='text-danger'>New password and confirm password do not match!</h3>");
            return;
        }

        try {
            Connection conn = DatabaseConnection.getConnection();

            // Verify old password
            String checkSql = "SELECT password FROM users WHERE username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");
                if (!storedPassword.equals(oldPassword)) {  // Assuming plaintext storage (should be hashed in production)
                    out.println("<h3 class='text-danger'>Old password is incorrect!</h3>");
                    return;
                }
            } else {
                out.println("<h3 class='text-danger'>User not found!</h3>");
                return;
            }

            // Update password
            String updateSql = "UPDATE users SET password = ? WHERE username= ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setString(1, newPassword);
            updateStmt.setString(2, username);

            int rowsAffected = updateStmt.executeUpdate();
            if (rowsAffected > 0) {
            	out.println("<script>alert('Password changed successfully!');</script>");
            	response.sendRedirect("ChangePassword.html?message=Profile updated successfully&status=success");
                //out.println("<h3 class='text-success'>Password changed successfully!</h3>");
            } else {
            	out.println("<script>alert('Failed to update password. Please try again!');</script>");
                //out.println("<h3 class='text-danger'>Failed to update password. Please try again.</h3>");
            }

            rs.close();
            checkStmt.close();
            updateStmt.close();
            conn.close();
        } catch (Exception e) {
            out.println("<h3 class='text-danger'>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        }
    }
}