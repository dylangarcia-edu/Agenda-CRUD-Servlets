package web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.MetodosCRUD;

@WebServlet(name = "Eliminar", urlPatterns = {"/Eliminar"})
public class DeleteContacto extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");

        int id = 0;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
        }

        MetodosCRUD dao = new MetodosCRUD();
        boolean exito = dao.eliminarContacto(id);

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Resultado</title></head><body>");
            
            if (exito) {
                out.println("<h1>Contacto con ID " + id + " eliminado correctamente.</h1>");
            } else {
                out.println("<h1>No fue posible eliminar el contacto con ID " + id + ".</h1>");
            }
            
            out.println("<br><a href='MostrarContactos'>Volver a la lista</a>");
            out.println("</body></html>");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
