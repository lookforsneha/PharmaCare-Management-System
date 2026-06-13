import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PaymentServlet")
public class PaymentServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String userIdStr = request.getParameter("id");
        String orderIdStr = request.getParameter("order_id");
        String amountStr = request.getParameter("amount");
        String paymentMethod = request.getParameter("payment_mode");

        if (userIdStr == null || orderIdStr == null || amountStr == null || paymentMethod == null) {
            out.println("<h3 class='text-danger'>Missing payment details.</h3>");
            return;
        }

        int userId = Integer.parseInt(userIdStr);
        int orderId = Integer.parseInt(orderIdStr);
        double amount = Double.parseDouble(amountStr);
        String paymentStatus = paymentMethod.equals("Online Payment") ? "Completed" : "Pending";

        try {
            Connection conn = DatabaseConnection.getConnection();
            
            // Insert payment details into user_payment table
            String sql = "INSERT INTO user_payment (id, order_id, amount, payment_mode, payment_status, payment_date) VALUES (?, ?, ?, ?, ?, NOW())";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, orderId);
            stmt.setDouble(3, amount);
            stmt.setString(4, paymentMethod);
            stmt.setString(5, paymentStatus);

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                out.println("<h3 class='text-success'>Payment recorded successfully!</h3>");
                out.println("<p>Payment Method: " + paymentMethod + "</p>");
                out.println("<p>Total Amount: $" + amount + "</p>");
                out.println("<p>Payment Status: " + paymentStatus + "</p>");
            } else {
                out.println("<h3 class='text-danger'>Failed to record payment.</h3>");
            }

            stmt.close();
            conn.close();

        } catch (Exception e) {
            out.println("<h3 class='text-danger'>Error processing payment: " + e.getMessage() + "</h3>");
        }
    }
}