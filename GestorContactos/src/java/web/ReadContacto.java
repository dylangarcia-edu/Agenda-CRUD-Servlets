package web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.UsrAgenda;
import modelo.MetodosCRUD;

@WebServlet(name = "MostrarContactos", urlPatterns = {"/MostrarContactos"})
public class ReadContacto extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        
        MetodosCRUD dao = new MetodosCRUD();
        List<UsrAgenda> contactos = dao.obtenerTodosLosContactos();

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Lista de Contactos</title>");
            out.println("<style>table, th, td {border: 1px solid black; border-collapse: collapse; padding: 8px;}</style>");
            out.println("</head><body>");
            out.println("<h1>Agenda de Contactos</h1>");

            if (contactos.isEmpty()) {
                out.println("<p>No hay contactos registrados.</p>");
            } else {
                out.println("<table>");
                out.println("<thead><tr><th>ID</th><th>Nombre</th><th>Apellido</th><th>Email</th><th>Teléfono</th><th>Acciones</th></tr></thead>");
                out.println("<tbody>");
                
                for (UsrAgenda u : contactos) {
                    out.println("<tr>");
                    out.println("<td>" + u.getId() + "</td>");
                    out.println("<td>" + u.getNombre() + "</td>");
                    out.println("<td>" + u.getApellido() + "</td>");
                    out.println("<td>" + u.getEmail() + "</td>");
                    out.println("<td>" + u.getTelefono() + "</td>");
                    out.println("<td><a href='Eliminar?id=" + u.getId() + "'>Eliminar</a> | <a href='FormularioEditar?id=" + u.getId() + "'>Editar</a></td>");
                    out.println("</tr>");
                }

                out.println("</tbody></table>");
            }

            out.println("<br><a href='index.html'>Volver al inicio</a>");
            out.println("</body></html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
