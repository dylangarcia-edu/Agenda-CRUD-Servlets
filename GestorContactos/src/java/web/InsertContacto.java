package web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.UsrAgenda;
import modelo.MetodosCRUD;

@WebServlet(name = "EnviaDatos", urlPatterns = {"/EnviaDatos"})
public class InsertContacto extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        UsrAgenda usuario = new UsrAgenda();
        usuario.setNombre(request.getParameter("nombre"));
        usuario.setApellido(request.getParameter("apellido"));
        usuario.setEmail(request.getParameter("email"));
        usuario.setTelefono(request.getParameter("telefono"));

        MetodosCRUD dao = new MetodosCRUD();
        boolean exito = dao.insertarContacto(usuario);

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Resultado</title></head><body>");

            if (exito) {
                out.println("<h1>Contacto guardado correctamente.</h1>");
            } else {
                out.println("<h1>No fue posible guardar el contacto.</h1>");
            }

            out.println("<br><a href='index.html'>Volver al formulario</a>");
            out.println("<br><a href='MostrarContactos'>Ver contactos</a>");
            out.println("</body></html>");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
