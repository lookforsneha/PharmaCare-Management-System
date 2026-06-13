import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}
	
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        //String userIdStr =request.getParameter("id");
        String medicineIdStr = request.getParameter("medicineId");
        String quantityStr = request.getParameter("quantity");
        String priceStr = request.getParameter("price");
        String userName=request.getParameter("username");
        if (medicineIdStr == null || quantityStr == null || priceStr == null) {
            out.println("<h3 class='text-danger'>Missing order details.</h3>");
            return;
        }
        //int userId=Integer.parseInt(userIdStr);
        int medicineId = Integer.parseInt(medicineIdStr);
        int quantity = Integer.parseInt(quantityStr);
        double price = Double.parseDouble(priceStr);
        

        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO orders(total_amount,medicine_id, quantity,username) VALUES (?, ?, ?,?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setDouble(1, price * quantity); 
            stmt.setInt(2, medicineId);
            stmt.setInt(3, quantity);
            stmt.setString(4, userName);
            //stmt.setDouble(3, price * quantity); // total price is quantity * price

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
            	out.println("<h3><script>alert('Your order has been placed successfully!!!.'); window.location='user.html';</script></h3>");
                //out.println("<h3 class='text-success'>Your order has been placed successfully!</h3>");
            } else {
                out.println("<h3 class='text-danger'>Failed to place the order.</h3>");
            }

            stmt.close();
            conn.close();

        } catch (Exception e) {
            out.println("<h3 class='text-danger'>Error placing the order: " + e.getMessage() + "</h3>");
        }
    }
}