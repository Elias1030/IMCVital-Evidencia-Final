package mx.edu.imcvital.modelo;
import java.io.Serializable; import java.time.LocalDateTime; import javax.persistence.*;
@Entity @Table(name="mediciones",indexes=@Index(name="idx_usuario_fecha",columnList="usuario_id,fecha"))
public class Medicion implements Serializable {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="usuario_id") private Usuario usuario;
 @Column(nullable=false) private double masa; @Column(nullable=false) private double imc;
 @Column(nullable=false,length=30) private String clasificacion; @Column(nullable=false) private LocalDateTime fecha;
 public Medicion(){} public Medicion(Usuario u,double m,double i,String c){usuario=u;masa=m;imc=i;clasificacion=c;fecha=LocalDateTime.now();}
 public Long getId(){return id;} public Usuario getUsuario(){return usuario;} public double getMasa(){return masa;}
 public double getImc(){return imc;} public String getClasificacion(){return clasificacion;} public LocalDateTime getFecha(){return fecha;}
}
