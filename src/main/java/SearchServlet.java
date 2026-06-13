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

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String searchQuery = request.getParameter("query");
        if (searchQuery == null || searchQuery.trim().isEmpty()) {
            out.println("<h3>No search term provided.</h3>");
            return;
        }

        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT medicine_id, name, description, price FROM medicine WHERE name ILIKE ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + searchQuery + "%");
            ResultSet rs = stmt.executeQuery();

            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Search Results - PharmaCare</title>");
            out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'>");
            out.println("<link rel='stylesheet' href='bgimage.css'>"); // Link external CSS file
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container mt-4'>");
            out.println("<h2 class='text-success text-center'>Search Results for: " + searchQuery + "</h2>");
            out.println("<div class='row'>");

            boolean found = false;
            while (rs.next()) {
                found = true;
                int medicineId = rs.getInt("medicine_id");
                String name = rs.getString("name");
                String description = rs.getString("description");
                double price = rs.getDouble("price");

                out.println("<div class='col-md-4'>");
                out.println("<div class='card'>");
                out.println("<img src='images/pill.jpg' class='card-img-top' alt='Medicine Image'>"); // Corrected Image Path
                out.println("<div class='card-body'>");
                out.println("<h5 class='card-title'>" + name + "</h5>");
                out.println("<p class='card-text'>" + description + "</p>");
                out.println("<p class='text-success'><strong>Price: $" + price + "</strong></p>");
                out.println("<a href='AddToCartServlet?medicineId=" + medicineId + "' class='btn btn-primary'>Add to Cart</a>");
                out.println("<a href='BuyNowServlet?medicineId=" + medicineId + "' class='btn btn-success'>Buy Now</a>");
                out.println("</div></div></div>");
            }

            if (!found) {
                out.println("<h3 class='text-center text-danger'>No medicines found matching: " + searchQuery + "</h3>");
            }

            out.println("</div>");
            out.println("<div class='text-center mt-3'><a href='user.html' class='btn btn-secondary'>Go Back</a></div>");
            out.println("</div>");
            out.println("</body></html>");

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            out.println("<h3 class='text-danger'>Error fetching results: " + e.getMessage() + "</h3>");
        }
    }
}
