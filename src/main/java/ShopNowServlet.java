import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ShopNowServlet")
public class ShopNowServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        List<Medicine> medicines = new ArrayList<>();

        // DB Connection
        try {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM medicine");

            while (rs.next()) {
                medicines.add(new Medicine(
                        rs.getInt("medicine_id"), // Save the medicine_id to send later
                        rs.getString("name"),
                        rs.getString("description"),
                        "defaultmedicine.jpg", // placeholder image
                        rs.getDouble("price")
                ));
            }

            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error fetching medicines from database.</p>");
        }

        // HTML Output
        out.println("<!DOCTYPE html><html lang='en'><head>");
        out.println("<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Shop Medicines - PharmaCare</title>");
        out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'>");
        out.println("<style>");
        out.println("body { background-color: #f4f4f4; }");
        out.println(".medicine-card { border: 1px solid #ddd; border-radius: 8px; padding: 20px; margin: 10px 0; background-color: #fff; box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1); }");
        out.println(".medicine-card img { width: 100%; border-radius: 8px; }");
        out.println(".medicine-card h5 { font-size: 20px; margin-top: 10px; }");
        out.println(".medicine-card p { font-size: 14px; color: #666; }");
        out.println(".medicine-card .price { font-size: 18px; color: #28a745; font-weight: bold; }");
        out.println(".medicine-card .btn { background-color: #28a745; color: #fff; border: none; padding: 10px 20px; border-radius: 5px; cursor: pointer; }");
        out.println(".medicine-card .btn:hover { background-color: #218838; }");
        out.println(".container { margin-top: 50px; }");
        out.println("</style>");
        out.println("</head><body>");

        out.println("<nav class='navbar navbar-expand-lg navbar-dark' style='background-color: #008080;'>");
        out.println("<div class='container'>");
        out.println("<a class='navbar-brand' href='#'>PharmaCare</a>");
        out.println("<button class='navbar-toggler' type='button' data-bs-toggle='collapse' data-bs-target='#navbarNav'><span class='navbar-toggler-icon'></span></button>");
        out.println("<div class='collapse navbar-collapse' id='navbarNav'>");
        out.println("<ul class='navbar-nav ms-auto'>");
        out.println("<li class='nav-item'><a class='nav-link' href='user.html'>Home</a></li>");
        out.println("<li class='nav-item'><a class='nav-link' href='cart.html'>Cart</a></li>");
        out.println("<li class='nav-item'><a class='nav-link' href='OrderHistoryServlet'>Orders</a></li>");
        out.println("<li class='nav-item'><a class='nav-link' href='profile.html'>Profile</a></li>");
        out.println("</ul></div></div></nav>");

        out.println("<div class='container'><h2 class='text-center my-4'>Shop Now</h2><div class='row'>");

        for (Medicine medicine : medicines) {
            out.println("<div class='col-md-3'>");
            out.println("<div class='medicine-card'>");
            out.println("<img src='images/pill.jpg'" + medicine.getImage() + "' alt='" + medicine.getName() + "'>");
            out.println("<h5>" + medicine.getName() + "</h5>");
            out.println("<p>" + medicine.getDescription() + "</p>");
            out.println("<div class='price'>Rs." + medicine.getPrice() + "</div>");
            out.println("<button class='btn' onclick='window.location.href=\"BuyNowServlet?medicineId=" + medicine.getMedicineId() + "\"'>Buy Now</button>");
            out.println("</div></div>");
        }

        out.println("</div></div>");
        out.println("<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js'></script>");
        out.println("</body></html>");
    }

    static class Medicine {
        private int medicineId;
        private String name, description, image;
        private double price;

        public Medicine(int medicineId, String name, String description, String image, double price) {
            this.medicineId = medicineId;
            this.name = name;
            this.description = description;
            this.image = image;
            this.price = price;
        }

        public int getMedicineId() { return medicineId; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public String getImage() { return image; }
        public double getPrice() { return price; }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
