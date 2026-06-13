import java.io.IOException;
import java.util.HashMap;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();

        // Cart is now a HashMap of medicine ID -> quantity
        HashMap<Integer, Integer> cart = (HashMap<Integer, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
        }

        String medicineIdParam = request.getParameter("medicine_id");
        if (medicineIdParam != null) {
            try {
                int medicineId = Integer.parseInt(medicineIdParam);
                cart.put(medicineId, cart.getOrDefault(medicineId, 0) + 1); // increment quantity
                session.setAttribute("cart", cart);
            } catch (NumberFormatException e) {
                response.getWriter().println("Invalid medicine ID.");
                return;
            }
        }

        response.sendRedirect("CartServlet");
    }
}
