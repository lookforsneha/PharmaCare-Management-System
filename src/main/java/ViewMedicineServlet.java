import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DecimalFormat;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ViewMedicineServlet")
public class ViewMedicineServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Format the price to two decimal places
        DecimalFormat df = new DecimalFormat("₹#.00");

        try {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");
            Statement stmt = con.createStatement();

            // Filter expired medicines
            ResultSet rs = stmt.executeQuery("SELECT * FROM medicine WHERE expiry_date >= CURRENT_DATE");

            out.println("<html><head><title>Medicine List</title>");
            out.println("<meta charset='UTF-8'>");
            out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'>");
            
            // Custom CSS Styling
            out.println("<style>");
            out.println("body { background-color: #d6ecd6; font-family: 'Segoe UI', sans-serif; }");
            out.println(".container { background-color: #ffffff; padding: 30px; border-radius: 20px; box-shadow: 0 0 15px rgba(0,0,0,0.1); }");
            out.println("h2 { color: #000000; text-align: center; margin-bottom: 30px; }");
            out.println("table th { background-color: #a3d9a5; color: #000; }");
            out.println("a.btn-back { background-color: #8ecae6; color: white; margin-top: 20px; }");
            out.println("</style>");
            
            out.println("</head><body>");
            out.println("<div class='container mt-4'><h2>Available Medicines</h2>");
            out.println("<table class='table table-bordered'><thead><tr>");
            out.println("<th>Medicine ID</th><th>Name</th><th>Description</th><th>Price</th><th>Quantity</th><th>Expiry Date</th><th>Category ID</th></tr></thead><tbody>");

            while (rs.next()) {
                out.println("<tr><td>" + rs.getInt("medicine_id") + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("description") + "</td>");
                out.println("<td>Rs." + rs.getDouble("price") + "</td>");

                // Clean the price string before displaying
                /*String priceString = rs.getString("price");
                if (priceString != null && !priceString.isEmpty()) {
                    priceString = priceString.replace("?", "").trim(); // Remove "?" and any extra spaces
                    try {
                        double price = Double.parseDouble(priceString);
                        String formattedPrice = df.format(price);
                        out.println("<td>" + formattedPrice + "</td>");
                    } catch (NumberFormatException e) {
                        out.println("<td>Invalid Price</td>");
                    }
                } else {
                    out.println("<td>Price not available</td>");
                }*/

                out.println("<td>" + rs.getInt("quantity") + "</td>");
                out.println("<td>" + rs.getDate("expiry_date") + "</td>");
                out.println("<td>" + rs.getInt("category_id") + "</td></tr>");
            }

            out.println("</tbody></table>");
            out.println("<a href='adminDashboard.html' class='btn btn-back'>Back to Dashboard</a>");
            out.println("</div></body></html>");
            con.close();
        } catch (Exception e) {
            out.println("<p>Error fetching medicine data!</p>");
            e.printStackTrace();
        }
    }
}
