import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
//import java.util.ArrayList;
import java.util.HashMap;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        // Now the cart is a HashMap<Integer, Integer> (medicine ID -> quantity)
        HashMap<Integer, Integer> cart = (HashMap<Integer, Integer>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            response.getWriter().println("<script>alert('Your Cart is empty.'); window.location='user.html';</script>");
            return;
        }

        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO orders (medicine_id, quantity, status, username) VALUES (?, ?, 'Pending', ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            String username = (String) session.getAttribute("username");

            // Iterate over the cart to insert each medicine and its quantity
            for (Integer medicineId : cart.keySet()) {
                int quantity = cart.get(medicineId);  // Get the quantity for this medicine

                stmt.setInt(1, medicineId);
                stmt.setInt(2, quantity);  // Use the correct quantity here
                stmt.setString(3, username);
                stmt.executeUpdate();
            }

            stmt.close();
            conn.close();

            // Clear the cart after successful order placement
            session.removeAttribute("cart");

            // Use PrintWriter to ensure proper output
            PrintWriter out = response.getWriter();
            out.println("<script>alert('Order placed successfully! Redirecting...'); window.location='user.html';</script>");

        } catch (Exception e) {
            response.getWriter().println("<script>alert('Error processing order: " + e.getMessage() + "')</script>");
        }
    }
}
