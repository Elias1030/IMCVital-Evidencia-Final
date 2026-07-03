package mx.edu.imcvital.servicio;
import java.math.*; import java.util.List; import mx.edu.imcvital.modelo.*; import mx.edu.imcvital.persistencia.MedicionRepository;
public class ImcService {
 private final MedicionRepository repo=new MedicionRepository();
 public Medicion registrar(Usuario u,double masa){if(u==null)throw new SecurityException("Debes iniciar sesión.");if(masa<=0)throw new IllegalArgumentException("La masa debe ser mayor que cero.");double imc=BigDecimal.valueOf(masa/(u.getEstatura()*u.getEstatura())).setScale(2,RoundingMode.HALF_UP).doubleValue();Medicion m=new Medicion(u,masa,imc,clasificar(imc));repo.guardar(m);return m;}
 public List<Medicion> historial(Long id){return repo.listar(id);}
 public String clasificar(double x){if(x<18.5)return"Bajo peso";if(x<25)return"Rango saludable";if(x<30)return"Sobrepeso";return"Obesidad";}
}
