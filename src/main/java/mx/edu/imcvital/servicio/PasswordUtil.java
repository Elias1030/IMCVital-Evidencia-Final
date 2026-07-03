package mx.edu.imcvital.servicio;
import java.security.*; import java.util.*; import javax.crypto.SecretKeyFactory; import javax.crypto.spec.PBEKeySpec;
public final class PasswordUtil {
 private PasswordUtil(){} public static String hash(String p){try{byte[] s=new byte[16];new SecureRandom().nextBytes(s);return Base64.getEncoder().encodeToString(s)+":"+Base64.getEncoder().encodeToString(pbkdf(p,s));}catch(Exception e){throw new IllegalStateException(e);}}
 public static boolean verifica(String p,String h){try{String[] a=h.split(":");return MessageDigest.isEqual(pbkdf(p,Base64.getDecoder().decode(a[0])),Base64.getDecoder().decode(a[1]));}catch(Exception e){return false;}}
 private static byte[] pbkdf(String p,byte[] s)throws Exception{return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(new PBEKeySpec(p.toCharArray(),s,65536,256)).getEncoded();}
}
