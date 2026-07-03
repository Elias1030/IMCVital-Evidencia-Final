package mx.edu.imcvital.modelo;
import java.io.Serializable;
import javax.persistence.*;
@Entity @Table(name="usuarios", uniqueConstraints=@UniqueConstraint(columnNames="username"))
public class Usuario implements Serializable {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=120) private String nombreCompleto;
 @Column(nullable=false) private int edad;
 @Column(nullable=false,length=20) private String sexo;
 @Column(nullable=false) private double estatura;
 @Column(nullable=false,length=50) private String username;
 @Column(nullable=false,length=255) private String passwordHash;
 public Usuario(){}
 public Long getId(){return id;} public String getNombreCompleto(){return nombreCompleto;} public void setNombreCompleto(String v){nombreCompleto=v;}
 public int getEdad(){return edad;} public void setEdad(int v){edad=v;} public String getSexo(){return sexo;} public void setSexo(String v){sexo=v;}
 public double getEstatura(){return estatura;} public void setEstatura(double v){estatura=v;} public String getUsername(){return username;} public void setUsername(String v){username=v;}
 public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;}
}
