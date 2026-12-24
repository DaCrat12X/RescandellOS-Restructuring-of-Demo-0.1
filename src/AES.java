import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AES {
    SecretKeySpec spec;

    public String init(String key) {
        try {
            spec = new SecretKeySpec(
                    key.getBytes(), "AES"
            );

            return "KEY INIT";
        } catch (Exception err) {
            return err.getMessage();
        }
    }

       public String encrypt(String text){
           try {
               Cipher cipherRead = Cipher.getInstance("AES");
                cipherRead.init(Cipher.ENCRYPT_MODE,spec);

                return Base64.getEncoder().encodeToString(cipherRead.doFinal(text.getBytes()));
           } catch (Exception e) {
               return e.getMessage();
           }
       }

    public String decrypt(String key){
        try {
            Cipher cipherWrite = Cipher.getInstance("AES");
            cipherWrite.init(Cipher.DECRYPT_MODE,spec);

            return new String(cipherWrite.doFinal(Base64.getDecoder().decode(key.getBytes())));
        } catch (Exception e) {
            return e.getMessage();
        }
    }
    }
