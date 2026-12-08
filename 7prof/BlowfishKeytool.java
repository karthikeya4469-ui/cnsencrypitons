import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.util.Base64;

public class BlowfishKeytool {
    public static void main(String[] args) throws Exception {
        String keystoreFile = "blowfish.keystore";
        char[] password = "changeit".toCharArray();
        String alias = "myblowfishkey";

        // 1. Load the KeyStore created by keytool
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        try (FileInputStream fis = new FileInputStream(keystoreFile)) {
            keyStore.load(fis, password);
        }

        // 2. Retrieve the Blowfish SecretKey
        SecretKey secretKey = (SecretKey) keyStore.getKey(alias, password);

        // 3. Encrypt "Hello world"
        String message = "Hello world";
        Cipher cipher = Cipher.getInstance("Blowfish");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(message.getBytes(StandardCharsets.UTF_8));
        String encryptedBase64 = Base64.getEncoder().encodeToString(encryptedBytes);

        // 4. Decrypt to verify
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        String decrypted = new String(cipher.doFinal(Base64.getDecoder().decode(encryptedBase64)), StandardCharsets.UTF_8);

        System.out.println("Original:  " + message);
        System.out.println("Encrypted: " + encryptedBase64);
        System.out.println("Decrypted: " + decrypted);
    }
}
