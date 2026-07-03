package mx.edu.imcvital.persistencia;
import javax.persistence.*;
public final class JpaUtil {
 private static final EntityManagerFactory EMF=Persistence.createEntityManagerFactory("IMCPU");
 private JpaUtil(){} public static EntityManager em(){return EMF.createEntityManager();}
}
