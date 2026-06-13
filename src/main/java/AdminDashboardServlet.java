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

@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/pharmacare";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "welcome";

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        
        int totalCustomers = 0, totalMedicines = 0, totalStock = 0;
        //String expiredMedicineTable = "";
        StringBuilder expiredMedicineTable = new StringBuilder();

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            // Fetch total customers
            PreparedStatement pst1 = conn.prepareStatement("SELECT COUNT(*) FROM users");
            ResultSet rs1 = pst1.executeQuery();
            if (rs1.next()) totalCustomers = rs1.getInt(1);

            // Fetch total medicines
            PreparedStatement pst2 = conn.prepareStatement("SELECT COUNT(*) FROM medicine");
            ResultSet rs2 = pst2.executeQuery();
            if (rs2.next()) totalMedicines = rs2.getInt(1);

            // Fetch total stock
            PreparedStatement pst3 = conn.prepareStatement("SELECT SUM(stock_level) FROM stock");
            ResultSet rs3 = pst3.executeQuery();
            if (rs3.next()) totalStock = rs3.getInt(1);

            // Fetch expired medicines
            PreparedStatement pst4 = conn.prepareStatement("SELECT name, medicine_id, expiry_date FROM medicine WHERE expiry_date < CURRENT_DATE");
            ResultSet rs4 = pst4.executeQuery();
           // while (rs4.next()) {
               // expiredMedicineTable += "<tr><td>" + rs4.getString("name") + "</td><td>" + rs4.getString("medicine_id") + "</td><td>" + rs4.getDate("expiry_date") + "</td></tr>";
           // }
           // StringBuilder expiredMedicineTable = new StringBuilder();
            while (rs4.next()) {
                expiredMedicineTable.append("<tr>")
                        .append("<td>").append(rs4.getString("name")).append("</td>")
                        .append("<td>").append(rs4.getInt("medicine_id")).append("</td>")
                        .append("<td>").append(rs4.getDate("expiry_date")).append("</td>")
                        .append("</tr>");
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Send response in format: totalCustomers,totalMedicines,totalStock,expiredMedicineTable
        out.print(totalCustomers + "," + totalMedicines + "," + totalStock);
        System.out.println("Expired Medicines Data: " + expiredMedicineTable.toString());
    }
}