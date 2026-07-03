package mx.edu.imcvital.controlador;
import java.io.*;import javax.servlet.*;import javax.servlet.annotation.*;import javax.servlet.http.*;import mx.edu.imcvital.modelo.Usuario;import mx.edu.imcvital.servicio.UsuarioService;
@WebServlet("/login") public class LoginServlet extends HttpServlet{
 private final UsuarioService service=new UsuarioService();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{r.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(r,s);}
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{Usuario u=service.autenticar(r.getParameter("username"),r.getParameter("password"));if(u==null){r.setAttribute("error","Credenciales incorrectas.");doGet(r,s);return;}r.getSession(true).setAttribute("usuario",u);s.sendRedirect(r.getContextPath()+"/panel");}
}
