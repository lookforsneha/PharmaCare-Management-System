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

@WebServlet("/ConfirmOrderServlet")
public class ConfirmOrderServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String medicineIdStr = request.getParameter("medicineId");
        if (medicineIdStr == null || medicineIdStr.trim().isEmpty()) {
            out.println("<h3>No medicine selected.</h3>");
            return;
        }

        int medicineId = Integer.parseInt(medicineIdStr);
        int quantity = 1; // Default quantity if no value is provided

        try {
            // Connect to the database
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT name, description, price FROM medicine WHERE medicine_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, medicineId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                String description = rs.getString("description");
                double price = rs.getDouble("price");

                // Check if quantity is updated via request
                String quantityStr = request.getParameter("quantity");
                if (quantityStr != null && !quantityStr.isEmpty()) {
                    quantity = Integer.parseInt(quantityStr);
                }

                // Display the confirm order page with quantity control
                out.println("<!DOCTYPE html>");
                out.println("<html lang='en'>");
                out.println("<head>");
                out.println("<meta charset='UTF-8'>");
                out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
                out.println("<title>Confirm Order - PharmaCare</title>");
                out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'>");
                out.println("</head>");
                out.println("<body>");
                out.println("<div class='container mt-4'>");
                out.println("<h2 class='text-success'>Confirm Your Order</h2>");
                out.println("<div class='card' style='width: 18rem;'>");
                out.println("<img src='paracetamol.jpg' class='card-img-top' alt='Medicine Image'>");
                out.println("<div class='card-body'>");
                out.println("<h5 class='card-title'>" + name + "</h5>");
                out.println("<p class='card-text'>" + description + "</p>");
                out.println("<p class='text-success'><strong>Price: $" + price + "</strong></p>");
                out.println("<form action='PlaceOrderServlet' method='POST'>");
                out.println("<label for='quantity'>Quantity:</label>");
                out.println("<div class='d-flex align-items-center'>");
                out.println("<button type='button' class='btn btn-secondary' onclick='decreaseQuantity()'>-</button>");
                out.println("<input type='text' id='quantity' name='quantity' value='" + quantity + "' class='form-control w-25 mx-2' readonly>");
                out.println("<button type='button' class='btn btn-secondary' onclick='increaseQuantity()'>+</button>");
                out.println("</div>");
                out.println("<input type='hidden' name='medicineId' value='" + medicineId + "'>");
                out.println("<input type='hidden' name='price' value='" + price + "'>");
                out.println("<button type='submit' class='btn btn-success mt-3'>Place Order</button>");
                out.println("</form>");
                out.println("</div>");
                out.println("</div>");
                out.println("</div>");

                // JavaScript to handle quantity change
                out.println("<script>");
                out.println("function decreaseQuantity() {");
                out.println("    let quantityField = document.getElementById('quantity');");
                out.println("    let currentValue = parseInt(quantityField.value);");
                out.println("    if (currentValue > 1) {");
                out.println("        quantityField.value = currentValue - 1;");
                out.println("    }");
                out.println("}");
                out.println("function increaseQuantity() {");
                out.println("    let quantityField = document.getElementById('quantity');");
                out.println("    let currentValue = parseInt(quantityField.value);");
                out.println("    quantityField.value = currentValue + 1;");
                out.println("}");
                out.println("</script>");

                out.println("</body></html>");
            } else {
                out.println("<h3 class='text-danger'>Medicine not found.</h3>");
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            out.println("<h3 class='text-danger'>Error confirming the order: " + e.getMessage() + "</h3>");
        }
    }
}