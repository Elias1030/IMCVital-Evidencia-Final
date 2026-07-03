package mx.edu.imcvital.servicio;
import mx.edu.imcvital.modelo.Usuario; import mx.edu.imcvital.persistencia.UsuarioRepository;
public class UsuarioService {
 private final UsuarioRepository repo=new UsuarioRepository();
 public Usuario registrar(String n,int e,String s,double h,String u,String p){
  if(n==null||n.trim().isEmpty())throw new IllegalArgumentException("El nombre es obligatorio.");
  if(e<15)throw new IllegalArgumentException("La edad mínima es 15 años.");
  if(h<1||h>2.5)throw new IllegalArgumentException("La estatura debe estar entre 1.00 y 2.50 m.");
  if(u==null||u.trim().isEmpty()||p==null||p.length()<6)throw new IllegalArgumentException("Usuario obligatorio y contraseña mínima de 6 caracteres.");
  if(repo.buscar(u.trim())!=null)throw new IllegalArgumentException("El nombre de usuario ya está registrado.");
  Usuario x=new Usuario();x.setNombreCompleto(n.trim());x.setEdad(e);x.setSexo(s);x.setEstatura(h);x.setUsername(u.trim());x.setPasswordHash(PasswordUtil.hash(p));repo.guardar(x);return x;
 }
 public Usuario autenticar(String u,String p){Usuario x=repo.buscar(u);return x!=null&&PasswordUtil.verifica(p,x.getPasswordHash())?x:null;}
}
