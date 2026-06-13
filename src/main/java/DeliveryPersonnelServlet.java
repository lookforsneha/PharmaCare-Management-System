import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeliveryPersonnelServlet")
public class DeliveryPersonnelServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");

            String sql = "SELECT staff_id, staff_name, availability_status FROM staff";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            out.println("<html><head><title>Delivery Personnel Details</title>");
            out.println("<style>");
            out.println("body { font-family: 'Poppins', sans-serif; background-color: #f0f8ff; padding: 20px; }");
            out.println("h2 { text-align: center; color: #333; margin-bottom: 30px; }");
            out.println("table { width: 90%; margin: auto; border-collapse: collapse; background: white; box-shadow: 0 4px 8px rgba(0,0,0,0.1); border-radius: 10px; overflow: hidden; }");
            out.println("th, td { padding: 15px; text-align: center; border-bottom: 1px solid #ddd; }");
            out.println("th { background-color: #87ceeb; color: white; font-size: 18px; }");
            out.println("tr:hover { background-color: #f1f1f1; }");
            out.println(".dashboard-btn { display: block; margin: 30px auto; width: 80%; max-width: 300px; text-align: center; background-color: #87ceeb; color: white; padding: 8px 16px; font-size: 14px; text-decoration: none; border-radius: 8px; font-weight: bold; }");
            out.println(".dashboard-btn:hover { background-color: #66b3cc; }");
            out.println("</style>");
            out.println("</head><body>");

            out.println("<h2>Delivery Personnel Details</h2>");

            out.println("<table>");
            out.println("<tr><th>Staff ID</th><th>Name</th><th>Availability Status</th></tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("staff_id") + "</td>");
                out.println("<td>" + rs.getString("staff_name") + "</td>");
                out.println("<td>" + rs.getString("availability_status") + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            
            out.println("<a href='adminDashboard.html' class='dashboard-btn'>Go Back to Dashboard</a>");
            out.println("</body></html>");
            
        } catch (Exception e) {
            out.println("<h3>Database Error: " + e.getMessage() + "</h3>");
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}
