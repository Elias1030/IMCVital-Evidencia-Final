package mx.edu.imcvital.controlador;
import java.io.*;import javax.servlet.*;import javax.servlet.annotation.*;import javax.servlet.http.*;import mx.edu.imcvital.modelo.*;import mx.edu.imcvital.servicio.ImcService;
@WebServlet("/panel") public class PanelServlet extends HttpServlet{
 private final ImcService service=new ImcService();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{r.getRequestDispatcher("/WEB-INF/vistas/panel.jsp").forward(r,s);}
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{try{Usuario u=(Usuario)r.getSession().getAttribute("usuario");Medicion m=service.registrar(u,Double.parseDouble(r.getParameter("masa")));r.setAttribute("actual",m);}catch(Exception e){r.setAttribute("error",e.getMessage());}doGet(r,s);}
}
