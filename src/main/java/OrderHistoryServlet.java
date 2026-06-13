import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/OrderHistoryServlet")
public class OrderHistoryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (username == null) {
            response.sendRedirect("loginform.html");
            return;
        }

        try {
            // Update with your DB connection details
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");

            String query = "SELECT * FROM orders WHERE username = ? ORDER BY order_date DESC";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            //out.println("<html><head><title>Order History</title></head><body>");
            out.println("<html><head><title>Order History</title>");
            out.println("<link rel='stylesheet' type='text/css' href='order.css'>");
            out.println("</head><body>");
            out.println("<h2>Order History</h2>");
            out.println("<h2>Order History for " + username + "</h2>");
            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr><th>Order ID</th><th>Order Date</th><th>Total Amount</th><th>Status</th></tr>");

            boolean hasOrders = false;
            while (rs.next()) {
                hasOrders = true;
                int orderId = rs.getInt("order_id");
                String orderDate = rs.getString("order_date");
                double totalAmount = rs.getDouble("total_amount");
                String status = rs.getString("status");

                out.println("<tr>");
                out.println("<td>" + orderId + "</td>");
                out.println("<td>" + orderDate + "</td>");
                out.println("<td>" + totalAmount + "</td>");
                out.println("<td>" + status + "</td>");
                out.println("</tr>");
            }

            if (!hasOrders) {
                out.println("<tr><td colspan='4'>No orders found.</td></tr>");
            }

            out.println("</table>");
            out.println("<br><a href='user.html'>Back to Home</a>");
            out.println("</body></html>");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("errorservlet");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}