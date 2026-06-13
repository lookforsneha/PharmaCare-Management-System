import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/TrackOrderServlet")
public class TrackOrderServlet extends HttpServlet {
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
            // Update with your DB credentials
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");

            String query = "SELECT order_id, order_date, delivery_status, status FROM orders WHERE username = ? ORDER BY order_date DESC";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
           
            //out.println("<html><head><title>Track Order</title></head><body>");
            out.println("<html><head><title>Track Order</title>");
            out.println("<link rel='stylesheet' type='text/css' href='order.css'>");
            out.println("</head><body>");
            out.println("<h2>Track Order</h2>");
            out.println("<h2>Track Your Orders</h2>");
            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr><th>Order ID</th><th>Order Date</th><th>Delivery Status</th><th>Order Status</th></tr>");

            boolean hasOrders = false;
            while (rs.next()) {
                hasOrders = true;
                int orderId = rs.getInt("order_id");
                String orderDate = rs.getString("order_date");
                String deliveryStatus = rs.getString("delivery_status");
                String status = rs.getString("status");

                out.println("<tr>");
                out.println("<td>" + orderId + "</td>");
                out.println("<td>" + orderDate + "</td>");
                out.println("<td>" + (deliveryStatus == null || deliveryStatus.isEmpty() ? "Pending" : deliveryStatus) + "</td>");
                out.println("<td>" + (status == null || status.isEmpty() ? "Pending" : status) + "</td>");
                out.println("</tr>");
            }

            if (!hasOrders) {
                out.println("<tr><td colspan='4'>No orders to track.</td></tr>");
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