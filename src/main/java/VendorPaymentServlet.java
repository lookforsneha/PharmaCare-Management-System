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

@WebServlet("/VendorPaymentServlet")
public class VendorPaymentServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/pharmacare";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "welcome";

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Vendor Payments</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f4f4f4; text-align: center; }");
        out.println(".container { width: 80%; margin: auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1); }");
        out.println("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
        out.println("th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }");
        out.println("th { background-color: black; color: white; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>Vendor Payments</h2>");
        out.println("<table>");
        out.println("<tr><th>Payment ID</th><th>Vendor Name</th><th>Amount</th><th>Payment Date</th><th>Payment Mode</th></tr>");

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            String sql = "SELECT vp.payment_id,v.vendor_name,vp.amount, vp.payment_date, vp.payment_method FROM vendor_payment vp JOIN vendors v ON vp.vendor_id = v.vendor_id";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("payment_id") + "</td>");
                out.println("<td>" + rs.getString("vendor_name") + "</td>");
                out.println("<td>" + rs.getDouble("amount") + "</td>");
                out.println("<td>" + rs.getDate("payment_date") + "</td>");
                out.println("<td>" + rs.getString("payment_method") + "</td>");
                out.println("</tr>");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<tr><td colspan='5'>Error fetching data</td></tr>");
        }

        out.println("</table>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}