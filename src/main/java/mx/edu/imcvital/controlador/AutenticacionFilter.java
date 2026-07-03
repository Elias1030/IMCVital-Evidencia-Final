package mx.edu.imcvital.controlador;
import java.io.*;import javax.servlet.*;import javax.servlet.annotation.*;import javax.servlet.http.*;
@WebFilter(urlPatterns={"/panel","/api/*"}) public class AutenticacionFilter implements Filter{
 public void doFilter(ServletRequest a,ServletResponse b,FilterChain c)throws IOException,ServletException{HttpServletRequest r=(HttpServletRequest)a;if(r.getSession(false)==null||r.getSession(false).getAttribute("usuario")==null){((HttpServletResponse)b).sendError(401,"Debes iniciar sesión.");return;}c.doFilter(a,b);}
}
