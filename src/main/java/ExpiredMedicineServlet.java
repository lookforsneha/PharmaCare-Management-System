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

@WebServlet("/ExpiredMedicineServlet")
public class ExpiredMedicineServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/pharmacare";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "welcome";

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            // Fetch expired medicines
            String query = "SELECT medicine_id, name, expiry_date FROM medicine WHERE expiry_date < CURRENT_DATE";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            out.println("<table border='1'>");
            out.println("<tr><th>Medicine Name</th><th>Medicine ID</th><th>Expiry Date</th></tr>");
            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getInt("medicine_id") + "</td>");
                out.println("<td>" + rs.getDate("expiry_date") + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}