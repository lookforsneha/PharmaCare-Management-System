import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/RemoveFromCartServlet")
public class RemoveFromCartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        // Now the cart is a HashMap<Integer, Integer> (medicine ID -> quantity)
        HashMap<Integer, Integer> cart = (HashMap<Integer, Integer>) session.getAttribute("cart");

        String medicineIdParam = request.getParameter("medicine_id");  // Update the parameter name to match your CartServlet
        if (cart != null && medicineIdParam != null) {
            try {
                int medicineId = Integer.parseInt(medicineIdParam);

                if (cart.containsKey(medicineId)) {
                    cart.remove(medicineId);  // Remove the item from the cart
                }

            } catch (NumberFormatException e) {
                response.getWriter().println("Invalid medicine ID.");
                return;
            }
        }

        session.setAttribute("cart", cart);  // Update the session with the modified cart
        response.sendRedirect("CartServlet"); // Redirect back to the cart page
    }
}
