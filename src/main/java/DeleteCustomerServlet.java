import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteCustomerServlet")
public class DeleteCustomerServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get the username parameter from the request
        String username = request.getParameter("username");

        try {
            // Load PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            // Connect to the database
            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");

            // Delete the user from the 'users' table
            PreparedStatement deleteStmt = con.prepareStatement("DELETE FROM users WHERE username = ?");
            deleteStmt.setString(1, username);
            int rowsAffected = deleteStmt.executeUpdate();

            // Log the deletion into 'deleted_users_log'

            con.close(); // Close the database connection

            // Redirect to the view customers page with a success message
            response.sendRedirect("ViewCustomersServlet?msg=User '" + username + "' deleted successfully");

        } catch (Exception e) {
            out.println("<p>Error deleting user!</p>");
            e.printStackTrace();
        }
    }
}