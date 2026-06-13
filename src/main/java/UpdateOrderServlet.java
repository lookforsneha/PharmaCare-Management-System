import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateOrderServlet")
public class UpdateOrderServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String orderIdParam = request.getParameter("order_id");
        String staffIdParam = request.getParameter("staff_id");

        try {
            int orderId = Integer.parseInt(orderIdParam);
            int staffId = Integer.parseInt(staffIdParam);

            Connection conn = DatabaseConnection.getConnection();
            // ✅ Only update delivery_staff_id, do NOT update status
            String sql = "UPDATE orders SET delivery_staff_id = ? WHERE order_id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, staffId);
            pstmt.setInt(2, orderId);

            pstmt.executeUpdate();
            pstmt.close();
            conn.close();

            response.sendRedirect("AdminOrderManagementServlet");

        } catch (Exception e) {
            response.getWriter().println("<h3>Error updating order: " + e.getMessage() + "</h3>");
        }
    }
}
