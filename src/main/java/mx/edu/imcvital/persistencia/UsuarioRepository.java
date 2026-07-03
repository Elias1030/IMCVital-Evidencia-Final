package mx.edu.imcvital.persistencia;
import javax.persistence.*; import mx.edu.imcvital.modelo.Usuario;
public class UsuarioRepository {
 public Usuario buscar(String username){EntityManager em=JpaUtil.em();try{return em.createQuery("SELECT u FROM Usuario u WHERE u.username=:x",Usuario.class).setParameter("x",username).getResultStream().findFirst().orElse(null);}finally{em.close();}}
 public void guardar(Usuario u){EntityManager em=JpaUtil.em();EntityTransaction tx=em.getTransaction();try{tx.begin();em.persist(u);tx.commit();}catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}}
}
