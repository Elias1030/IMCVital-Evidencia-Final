package mx.edu.imcvital.controlador;
import java.io.*;import javax.servlet.annotation.*;import javax.servlet.http.*;
@WebServlet("/logout") public class LogoutServlet extends HttpServlet{protected void doGet(HttpServletRequest r,HttpServletResponse s)throws IOException{r.getSession().invalidate();s.sendRedirect(r.getContextPath()+"/login");}}
