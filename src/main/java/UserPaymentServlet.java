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

@WebServlet("/UserPaymentServlet")
public class UserPaymentServlet extends HttpServlet {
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
        out.println("<title>User Payments</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f8f9fa; text-align: center; }");
        out.println(".container { width: 80%; margin: 20px auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0px 0px 10px rgba(0,0,0,0.1); }");
        out.println("h2 { background-color: black; color: white; padding: 10px; border-radius: 5px; }");
        out.println("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
        out.println("th, td { padding: 10px; border: 1px solid black; text-align: center; }");
        out.println("th { background-color: black; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f2f2f2; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>User Payment Details</h2>");
        out.println("<table>");
        out.println("<tr><th>Payment ID</th><th>User ID</th><th>Order ID</th><th>Amount</th><th>Payment Mode</th><th>Status</th><th>Payment Date</th></tr>");

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            PreparedStatement pst = conn.prepareStatement("SELECT * FROM user_payment");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("payment_id") + "</td>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getInt("order_id") + "</td>");
                out.println("<td>" + rs.getDouble("amount") + "</td>");
                out.println("<td>" + rs.getString("payment_mode") + "</td>");
                out.println("<td>" + rs.getString("payment_status") + "</td>");
                out.println("<td>" + rs.getDate("payment_date") + "</td>");
                out.println("</tr>");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<tr><td colspan='7'>Error fetching data</td></tr>");
        }

        out.println("</table>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}