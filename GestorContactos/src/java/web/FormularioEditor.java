package web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.MetodosCRUD;
import modelo.UsrAgenda;

@WebServlet(name = "FormularioEditar", urlPatterns = {"/FormularioEditar"})
public class FormularioEditor extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        
        int id = Integer.parseInt(request.getParameter("id"));
        
        MetodosCRUD dao = new MetodosCRUD();
        UsrAgenda usuario = dao.obtenerContactoPorId(id);

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Editar Contacto</title></head><body>");
            out.println("<h1>Editar Contacto (ID: " + id + ")</h1>");

            if (usuario != null) {
                out.println("<form method='POST' action='ActualizaDatos'>");
                out.println("<input type='hidden' name='id' value='" + usuario.getId() + "'>");
                
                out.println("<label for='nombre'>Nombre:</label>");
                out.println("<input type='text' id='nombre' name='nombre' value='" + usuario.getNombre() + "' required><br><br>");
                
                out.println("<label for='apellido'>Apellido:</label>");
                out.println("<input type='text' id='apellido' name='apellido' value='" + usuario.getApellido() + "' required><br><br>");
                
                out.println("<label for='email'>Email:</label>");
                out.println("<input type='email' id='email' name='email' value='" + usuario.getEmail() + "' required><br><br>");
                
                out.println("<label for='telefono'>Teléfono:</label>");
                out.println("<input type='text' id='telefono' name='telefono' value='" + usuario.getTelefono() + "'><br><br>");
                
                out.println("<input type='submit' value='Guardar Cambios'>");
                out.println("</form>");
            } else {
                out.println("<p>Contacto no encontrado.</p>");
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
