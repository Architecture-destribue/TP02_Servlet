import java.io.*;
import jakarta.servlet.*;

public class SimpleServlet implements Servlet {

    private ServletConfig config;

    @Override
    public void init(ServletConfig config) throws ServletException {
        this.config = config; // Optionnel mais recommandé
    }

    @Override
    public ServletConfig getServletConfig() {
        return config;
    }

    @Override
    public void service(ServletRequest req, ServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>SimpleServlet</title></head><body>");
        out.println("<h1>Un texte simple</h1>");
        out.println("</body></html>");
    }

    @Override
    public String getServletInfo() {
        return "SimpleServlet";
    }

    @Override
    public void destroy() {
        // Rien à libérer ici
    }
}
