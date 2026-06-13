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

@WebServlet("/ViewCustomersServlet")
public class ViewCustomersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String message = request.getParameter("msg");

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Customer List</title>");
        out.println("<style>");
        out.println("body {");
        out.println("    font-family: 'Segoe UI', sans-serif;");
        out.println("    background-color: #e6f9f0; /* Soft pastel mint */");
        out.println("    margin: 30px;");
        out.println("}");
        out.println("h2 {");
        out.println("    color: #333;");
        out.println("    text-align: center;");
        out.println("}");
        out.println("table {");
        out.println("    width: 80%;");
        out.println("    margin: 0 auto;");
        out.println("    border-collapse: collapse;");
        out.println("    background-color: white;");
        out.println("    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);");
        out.println("    border-radius: 10px;");
        out.println("    overflow: hidden;");
        out.println("}");
        out.println("th, td {");
        out.println("    padding: 14px 18px;");
        out.println("    border: 1px solid #ddd;");
        out.println("    text-align: center;");
        out.println("    font-size: 16px;");
        out.println("}");
        out.println("th {");
        out.println("    background-color: #000000;");
        out.println("    color: white;");
        out.println("    font-size: 17px;");
        out.println("}");
        out.println("tr:nth-child(even) {");
        out.println("    background-color: #f9f9f9;");
        out.println("}");
        out.println(".delete-button {");
        out.println("    background-color: #f78fb3;");
        out.println("    color: white;");
        out.println("    border: none;");
        out.println("    padding: 8px 14px;");
        out.println("    cursor: pointer;");
        out.println("    border-radius: 8px;");
        out.println("    font-weight: bold;");
        out.println("}");
        out.println(".delete-button:hover {");
        out.println("    background-color: #f368e0;");
        out.println("}");
        out.println(".message {");
        out.println("    color: #28a745;");
        out.println("    text-align: center;");
        out.println("    font-weight: bold;");
        out.println("    margin-bottom: 20px;");
        out.println("}");
        out.println("</style>");
        out.println("</head><body>");

        if (message != null) {
            out.println("<div class='message'>" + message + "</div>");
        }

        out.println("<h2>Customer List</h2>");
        out.println("<table>");
        out.println("<tr><th>Username</th><th>Full Name</th><th>Action</th></tr>");

        try {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/pharmacare", "postgres", "welcome");

            PreparedStatement ps = con.prepareStatement("SELECT username, fullname FROM users");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String username = rs.getString("username");
                String fullname = rs.getString("fullname");

                out.println("<tr>");
                out.println("<td>" + username + "</td>");
                out.println("<td>" + fullname + "</td>");
                out.println("<td>");
                out.println("<form action='DeleteCustomerServlet' method='get' style='margin: 0;'>");
                out.println("<input type='hidden' name='username' value='" + username + "'/>");
                out.println("<input type='submit' value='Delete' class='delete-button'/>");
                out.println("</form>");
                out.println("</td>");
                out.println("</tr>");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace(out);
        }

        out.println("</table>");
        out.println("</body></html>");
    }
}
