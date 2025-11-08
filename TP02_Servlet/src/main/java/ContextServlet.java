

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class ContextServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext ctx = getServletContext();
        String webmaster = ctx.getInitParameter("webmaster");
        String email = ctx.getInitParameter("email");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Context Params</title></head><body>");
        out.println("<h1>Paramètres du Contexte</h1>");
        out.println("<p><b>Webmaster :</b> " + webmaster + "</p>");
        out.println("<p><b>Email :</b> " + email + "</p>");
        out.println("</body></html>");
    }
}
