import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        // Now the cart is a HashMap<Integer, Integer> (medicine ID -> quantity)
        HashMap<Integer, Integer> cart = (HashMap<Integer, Integer>) session.getAttribute("cart");

        out.println("<html><head><title>Shopping Cart</title>");
        out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'>");
        out.println("<style> body { font-family: Arial, sans-serif; } .container { margin-top: 30px; } </style>");
        out.println("</head><body>");

        out.println("<div class='container'><h2 class='text-center text-primary'>Your Cart</h2>");

        if (cart == null || cart.isEmpty()) {
            out.println("<h4 class='text-center text-danger'>Your cart is empty.</h4>");
        } else {
            try {
            	Class.forName("org.postgresql.Driver");
                Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");
                String sql = "SELECT medicine_id, name, price FROM medicine WHERE medicine_id = ?";
                PreparedStatement stmt = con.prepareStatement(sql);

                out.println("<table class='table table-bordered'><thead><tr><th>Name</th><th>Price</th><th>Qty</th><th>Total</th><th>Action</th></tr></thead><tbody>");
                double totalPrice = 0;

                // Iterate through the cart (HashMap)
                for (Integer medicineId : cart.keySet()) {
                    int quantity = cart.get(medicineId); // Get the quantity for this medicine
                    stmt.setInt(1, medicineId);
                    ResultSet rs = stmt.executeQuery();

                    if (rs.next()) {
                        String name = rs.getString("name");
                        double price = rs.getDouble("price");
                        double total = price * quantity;
                        totalPrice += total;

                        out.println("<tr>");
                        out.println("<td>" + name + "</td>");
                        out.println("<td>₹" + price + "</td>");
                        out.println("<td>" + quantity + "</td>");
                        out.println("<td>₹" + total + "</td>");
                        out.println("<td><a href='RemoveFromCartServlet?medicine_id=" + medicineId + "' class='btn btn-danger'>Remove</a></td>");
                        out.println("</tr>");
                    }
                    rs.close();
                }

                out.println("<tr><td colspan='3'><strong>Total</strong></td><td>₹" + totalPrice + "</td><td></td></tr>");
                out.println("</tbody></table>");

                stmt.close();
                con.close();
            } catch (Exception e) {
                out.println("<h3>Error retrieving cart data: " + e.getMessage() + "</h3>");
            }
        }

        out.println("<div class='text-center mt-3'>");
        out.println("<a href='MedicineListUserServlet' class='btn btn-secondary'>Continue Shopping</a>");
        out.println("<a href='CheckoutServlet' class='btn btn-success'>Checkout</a>");
        out.println("</div></div></body></html>");
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        //PrintWriter out = response.getWriter();
    }
}
