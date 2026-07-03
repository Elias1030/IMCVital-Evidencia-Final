package mx.edu.imcvital.rest;
import java.util.*;import javax.servlet.http.*;import javax.ws.rs.*;import javax.ws.rs.core.*;import mx.edu.imcvital.modelo.*;import mx.edu.imcvital.servicio.ImcService;
@Path("/historial") @Produces(MediaType.APPLICATION_JSON) public class HistorialResource{
 @Context HttpServletRequest request; private final ImcService service=new ImcService();
 @GET public List<Map<String,Object>> listar(){Usuario u=(Usuario)request.getSession().getAttribute("usuario");List<Map<String,Object>> out=new ArrayList<>();for(Medicion m:service.historial(u.getId())){Map<String,Object>x=new LinkedHashMap<>();x.put("id",m.getId());x.put("fecha",m.getFecha().toString());x.put("masa",m.getMasa());x.put("imc",m.getImc());x.put("clasificacion",m.getClasificacion());out.add(x);}return out;}
}
