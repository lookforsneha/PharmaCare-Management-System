import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ViewVendorsServlet")
public class ViewVendorsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            // Database Connection
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT vendor_name, phone, address FROM vendors");

            // HTML Output
            out.println("<html><head><title>Vendor Details</title>");
            out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'>");
            out.println("<style>");
            out.println("body { background-color: #d6ecd6; font-family: 'Segoe UI', sans-serif; }");
            out.println(".container { background-color: #ffffff; padding: 30px; border-radius: 20px; box-shadow: 0 0 15px rgba(0,0,0,0.1); }");
            out.println("h2 { color: #000000; text-align: center; margin-bottom: 30px; }");
            out.println("table th { background-color: #a3d9a5; color: #000; }");
            out.println("a.btn-back { background-color: #8ecae6; color: white; }");
            out.println("</style>");
            out.println("</head><body>");

            out.println("<div class='container mt-5'>");
            out.println("<h2>Vendor Details</h2>");
            out.println("<table class='table table-bordered table-striped'>");
            out.println("<thead><tr><th>Name</th><th>Phone</th><th>Address</th></tr></thead><tbody>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("vendor_name") + "</td>");
                out.println("<td>" + rs.getString("phone") + "</td>");
                out.println("<td>" + rs.getString("address") + "</td>");
                out.println("</tr>");
            }

            out.println("</tbody></table>");
            out.println("<div class='text-center mt-4'>");
            out.println("<a href='adminDashboard.html' class='btn btn-back'>Back to Dashboard</a>");
            out.println("</div>");
            out.println("</div></body></html>");

            con.close();
        } catch (Exception e) {
            out.println("<p>Error fetching vendor data!</p>");
            e.printStackTrace();
        }
    }
}
