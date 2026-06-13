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

@WebServlet("/StockServlet")
public class StockServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Database credentials
        String jdbcURL = "jdbc:postgresql://localhost:5432/pharmacare";
        String jdbcUser = "postgres";
        String jdbcPassword = "welcome";

        try {
            // Load PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            // Establish connection
            Connection conn = DriverManager.getConnection(jdbcURL, jdbcUser, jdbcPassword);

            // SQL query to fetch stock details with vendor name
            String sql = "SELECT s.stock_id, s.medicine_id, s.medicine_name, s.stock_level, s.expiry_date, s.sale_price, s.purchase_price, v.vendor_name " +
                         "FROM stock s " +
                         "JOIN vendors v ON s.vendor_id = v.vendor_id";

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            // Generate HTML table with embedded CSS
            out.println("<html><head><title>Stock Details</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; background-color: #f4f4f4; text-align: center; }");
            out.println("h2 { color: #333; }");
            out.println("table { width: 80%; margin: auto; border-collapse: collapse; background: white; box-shadow: 0px 0px 10px #888; }");
            out.println("th, td { padding: 10px; border: 1px solid #ddd; text-align: center; }");
            out.println("th { background-color: black; color: white; }"); // Changed to black
            out.println("tr:nth-child(even) { background-color: #f2f2f2; }");
            out.println("</style>");
            out.println("</head><body>");
            out.println("<h2>Stock Details</h2>");
            out.println("<table>");
            out.println("<tr><th>Stock ID</th><th>Medicine ID</th><th>Medicine Name</th><th>Stock Level</th><th>Expiry Date</th><th>Sale Price</th><th>Purchase Price</th><th>Vendor Name</th></tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("stock_id") + "</td>");
                out.println("<td>" + rs.getInt("medicine_id") + "</td>");
                out.println("<td>" + rs.getString("medicine_name") + "</td>");
                out.println("<td>" + rs.getInt("stock_level") + "</td>");
                out.println("<td>" + rs.getDate("expiry_date") + "</td>");
                out.println("<td>" + rs.getDouble("sale_price") + "</td>");
                out.println("<td>" + rs.getDouble("purchase_price") + "</td>");
                out.println("<td>" + rs.getString("vendor_name") + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</body></html>");

            // Close resources
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
            e.printStackTrace(out);
        }
    }
}
