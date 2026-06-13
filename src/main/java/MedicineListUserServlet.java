import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/MedicineListUserServlet")
public class MedicineListUserServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");
            
            String sql = "SELECT * FROM medicine WHERE expiry_date >= CURRENT_DATE";
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            out.println("<html><head><title>Medicine List</title>");
            out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'>");
            out.println("<link href='https://fonts.googleapis.com/css2?family=Poppins:wght@600&family=Lora&display=swap' rel='stylesheet'>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; background-color: #f4f7fa; }");
            out.println(".container { max-width: 90%; margin: 0 auto; padding-top: 20px; }");
            out.println(".table { background-color: #fff; border-radius: 8px; box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); }");
            out.println(".table th { background-color: #A8E6CF; color: #333; font-weight: bold; }");
            out.println(".table td { vertical-align: middle; }");
            out.println(".btn-primary { background-color: #198754; border-color: #198754; }");
            out.println(".btn-primary:hover { background-color: #145d41; border-color: #145d41; }");
            out.println("h2 { font-family: 'Poppins', sans-serif; font-size: 2rem; color: #333; font-weight: 600; }");
            out.println("</style>");
            out.println("</head><body>");
            out.println("<div class='container'><h2 class='mb-4'>Available Medicines</h2>");
            out.println("<table class='table table-bordered'><thead><tr>");
            out.println("<th>Name</th><th>Description</th><th>Price</th><th>Expiry Date</th><th>Action</th></tr></thead><tbody>");
            
            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("description") + "</td>");
                out.println("<td>Rs." + rs.getDouble("price") + "</td>");
                out.println("<td>" + rs.getDate("expiry_date") + "</td>");
                out.println("<td><a href='AddToCartServlet?medicine_id=" + rs.getInt("medicine_id") + "' class='btn btn-primary'>Add to Cart</a></td>");
                out.println("</tr>");
            }
            
            out.println("</tbody></table></div></body></html>");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error fetching medicine data!</p>");
        }
    }
}
