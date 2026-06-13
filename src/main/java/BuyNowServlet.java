import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BuyNowServlet")
public class BuyNowServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String medicineIdParam = request.getParameter("medicineId");
        if (medicineIdParam == null) {
            response.getWriter().println("Invalid medicine selection.");
            return;
        }

        try {
            int medicineId = Integer.parseInt(medicineIdParam);
        
            // Fetch medicine details from the database
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT name, price FROM medicine WHERE medicine_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, medicineId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");

                // Redirect to checkout with selected medicine details
                System.out.println("Redirecting to: ConfirmOrderServlet?medicineId=" + medicineId + "&name=" + name + "&price=" + price);

                response.sendRedirect("ConfirmOrderServlet?medicineId=" + medicineId + "&name=" + name + "&price=" + price);
            } else {
                response.getWriter().println("Medicine not found.");
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}