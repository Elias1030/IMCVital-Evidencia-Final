package mx.edu.imcvital.servicio; import org.junit.*; import static org.junit.Assert.*;
public class ImcServiceTest {private ImcService s=new ImcService();@Test public void clasificaLimites(){assertEquals("Bajo peso",s.clasificar(18.49));assertEquals("Rango saludable",s.clasificar(18.5));assertEquals("Sobrepeso",s.clasificar(25));assertEquals("Obesidad",s.clasificar(30));}}
