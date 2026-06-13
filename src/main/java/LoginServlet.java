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
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // ✅ Handle GET requests (optional)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Redirect GET requests to login page
       // response.sendRedirect("login.html");
    	 PrintWriter out = response.getWriter();
    	 out.println("working ");
    	 
    }

    // ✅ Handle POST requests (fixes "405 Method Not Allowed" error)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        Connection conn=null;
        PrintWriter out = response.getWriter();
        
        // Get form data
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        //out.println("working 1"); // Debugging output

        String query;
        if ("admin".equals(role)) {
            query = "SELECT * FROM admin WHERE username=? AND password=?";
            //out.println("working 2");
        } else {
            query = "SELECT * FROM users WHERE username=? AND password=?";
        	
            //out.println("working 3");
        }

        try {out.println("working 5");
            // Connect to database
        Class.forName("org.postgresql.Driver");
       // out.println("working 6");
     // Establish Connection
     conn = DriverManager.getConnection("jdbc:postgresql://localhost/pharmacare", "postgres","welcome");
            //Connection conn = DatabaseConnection.getConnection();
            //out.println("DATABASE CONNECTED");
            out.println("<h3><script>alert('incorrect password or username!!Try again!!.'); window.location='loginform.html';</script></h3>");
            

            // Prepare and execute SQL query
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                // Create session and store user info
            	HttpSession session = request.getSession();
            	session.setAttribute("username", rs.getString("username"));  // Ensure username is saved
            	System.out.println("Username set in session: " + rs.getString("username")); // Debugging

                /*HttpSession session = request.getSession();
                session.setAttribute("user", username);
                out.println("session username");*/
                session.setAttribute("role", role);
                out.println("session role");
               // HttpSession session = request.getSession();
                //session.setAttribute("user", username);
                //session.setAttribute("fullname", rs.getString("fullname"));
                //session.setAttribute("age", rs.getInt("age"));
                //session.setAttribute("email", rs.getString("email"));
                //session.setAttribute("phone", rs.getString("phone"));
           

                // Redirect based on role
                if ("admin".equals(role)) {
                    response.sendRedirect("adminDashboard.html");
                } else {
                	session.setAttribute("user", username);
                    session.setAttribute("role", role);
                   // HttpSession session = request.getSession();
                    //session.setAttribute("user", username);
                    session.setAttribute("fullname", rs.getString("fullname"));
                    out.println("session fullname");
                    session.setAttribute("age", rs.getInt("age"));
                    session.setAttribute("email", rs.getString("email"));
                    session.setAttribute("phone", rs.getString("phone"));
                	//out.println("<h3><script>alert('Login successful!');</script></h3>");
                	 //out.println("<h3><script>alert('login successful!.'); window.location='user.html';</script></h3>");
                     
                    response.sendRedirect("user.html");
                }
            } else {
                out.println("error");
            	//response.sendRedirect("login.html?error=Invalid credentials");
            }

            conn.close();
        } catch (Exception e) {
           // out.println("not connected");
            //e.printStackTrace();
            //response.sendRedirect("login.html?error=Database error");
        	    out.println("Database error: " + e.getMessage()); // Print error
        	    e.printStackTrace();
       

        }
    }
}