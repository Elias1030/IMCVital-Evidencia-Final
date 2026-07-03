package mx.edu.imcvital.controlador;
import java.io.*;import javax.servlet.*;import javax.servlet.annotation.*;import javax.servlet.http.*;import mx.edu.imcvital.servicio.UsuarioService;
@WebServlet("/registro") public class RegistroServlet extends HttpServlet{
 private final UsuarioService service=new UsuarioService();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{r.getRequestDispatcher("/WEB-INF/vistas/registro.jsp").forward(r,s);}
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{try{service.registrar(r.getParameter("nombre"),Integer.parseInt(r.getParameter("edad")),r.getParameter("sexo"),Double.parseDouble(r.getParameter("estatura")),r.getParameter("username"),r.getParameter("password"));r.getSession().setAttribute("mensaje","Registro correcto. Inicia sesión.");s.sendRedirect(r.getContextPath()+"/login");}catch(Exception e){r.setAttribute("error",e.getMessage());doGet(r,s);}}
}
