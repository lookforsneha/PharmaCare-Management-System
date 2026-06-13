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

@WebServlet("/AdminOrderManagementServlet")
public class AdminOrderManagementServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            
            // Get all orders
            String sql = "SELECT * FROM orders ORDER BY order_id DESC";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            // Get all available staff
            String staffSql = "SELECT * FROM staff WHERE availability_status = 'Available'";
            PreparedStatement staffStmt = conn.prepareStatement(staffSql);
            ResultSet staffRs = staffStmt.executeQuery();
            
            // Build the dropdown once
            StringBuilder staffDropdown = new StringBuilder();
            staffDropdown.append("<select name='staff_id' required>");
            while (staffRs.next()) {
                int staffId = staffRs.getInt("staff_id");
                String staffName = staffRs.getString("staff_name");
                staffDropdown.append("<option value='" + staffId + "'>" + staffName + "</option>");
            }
            staffDropdown.append("</select>");
            
            // Start HTML
            out.println("<html><head><title>Order Management</title>");
            out.println("<style>");
            out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f8f4f9; padding: 20px; color: #333; }");
            out.println("h2 { text-align: center; color: #333; font-size: 24px; margin-bottom: 30px; }");
            out.println("table { border-collapse: collapse; width: 95%; margin: 0 auto; background-color: #ffffff; border-radius: 10px; box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); }");
            out.println("th, td { border: 1px solid #e0dfe2; padding: 12px; text-align: center; font-size: 14px; }");
            out.println("th { background-color: #f0c2c9; color: #5c2f4d; }");
            out.println("tr:nth-child(even) { background-color: #f9ebf3; }");
            out.println("tr:hover { background-color: #f7c2d6; }");
            out.println(".button { background-color: #85c1b1; color: white; padding: 10px 20px; border: none; border-radius: 8px; cursor: pointer; font-size: 14px; }");
            out.println(".button:hover { background-color: #75b59d; }");
            out.println(".dashboard-btn { display: block; width: 200px; margin: 20px auto; padding: 12px 0; background-color: #a5d8c4; color: white; text-align: center; text-decoration: none; font-size: 16px; border-radius: 8px; }");
            out.println(".dashboard-btn:hover { background-color: #88b7a3; }");
            out.println("</style>");
            out.println("</head><body>");
            
            out.println("<h2>Admin Order Management</h2>");
            
            out.println("<table>");
            out.println("<tr>");
            out.println("<th>Order ID</th>");
            out.println("<th>Medicine ID</th>");
            out.println("<th>Quantity</th>");
            out.println("<th>Status</th>");
            out.println("<th>Username</th>");
            out.println("<th>Delivery Staff ID</th>");
            out.println("<th>Assign New Staff</th>");
            out.println("<th>Action</th>");
            out.println("</tr>");
            
            while (rs.next()) {
                int orderId = rs.getInt("order_id");
                int medicineId = rs.getInt("medicine_id");
                int quantity = rs.getInt("quantity");
                String status = rs.getString("status");
                String username = rs.getString("username");
                int deliveryStaffId = rs.getInt("delivery_staff_id");
                
                out.println("<tr>");
                out.println("<td>" + orderId + "</td>");
                out.println("<td>" + medicineId + "</td>");
                out.println("<td>" + quantity + "</td>");
                out.println("<td>" + (status != null ? status : "-") + "</td>");
                out.println("<td>" + (username != null ? username : "-") + "</td>");
                out.println("<td>" + (deliveryStaffId != 0 ? deliveryStaffId : "-") + "</td>");
                
                // Form for assigning staff
                out.println("<td>");
                out.println("<form action='UpdateOrderServlet' method='post'>");
                out.println("<input type='hidden' name='order_id' value='" + orderId + "'>");
                out.println(staffDropdown.toString());
                out.println("</td>");
                
                out.println("<td><input type='submit' value='Assign' class='button'></form></td>");
                out.println("</tr>");
            }
            
            out.println("</table>");
            
            out.println("<a href='adminDashboard.html' class='dashboard-btn'>Go Back to Dashboard</a>");
            
            out.println("</body></html>");
            
            stmt.close();
            staffStmt.close();
            conn.close();
        } catch (Exception e) {
            out.println("<h3>Error loading orders: " + e.getMessage() + "</h3>");
        }
    }
}
