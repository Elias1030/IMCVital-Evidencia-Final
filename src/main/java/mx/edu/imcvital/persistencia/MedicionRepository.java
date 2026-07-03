package mx.edu.imcvital.persistencia;
import java.util.*; import javax.persistence.*; import mx.edu.imcvital.modelo.*;
public class MedicionRepository {
 public void guardar(Medicion m){EntityManager em=JpaUtil.em();EntityTransaction tx=em.getTransaction();try{tx.begin();m=new Medicion(em.getReference(Usuario.class,m.getUsuario().getId()),m.getMasa(),m.getImc(),m.getClasificacion());em.persist(m);tx.commit();}catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}}
 public List<Medicion> listar(Long id){EntityManager em=JpaUtil.em();try{return em.createQuery("SELECT m FROM Medicion m WHERE m.usuario.id=:id ORDER BY m.fecha DESC",Medicion.class).setParameter("id",id).getResultList();}finally{em.close();}}
}
