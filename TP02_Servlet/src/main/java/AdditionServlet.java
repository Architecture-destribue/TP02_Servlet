import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/add")
public class AdditionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        afficherFormulaire(response, null);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String v1 = request.getParameter("val1");
        String v2 = request.getParameter("val2");
        String message;
            int a = Integer.parseInt(v1);
            int b = Integer.parseInt(v2);
            int somme = a + b;
            message = "Résultat : " + a + " + " + b + " = <b>" + somme + "</b>";
        afficherFormulaire(response, message);
    }
    private void afficherFormulaire(HttpServletResponse response, String resultat) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Addition</title></head><body>");
        out.println("<h1>Addition de deux nombres</h1>");
        if (resultat != null) out.println("<p>" + resultat + "</p>");
        out.println("<form method='POST' action='add'>");
        out.println("Valeur 1 : <input type='text' name='val1'><br><br>");
        out.println("Valeur 2 : <input type='text' name='val2'><br><br>");
        out.println("<input type='submit' value='Additionner'>");
        out.println("</form>");
        out.println("</body></html>");
    }
}