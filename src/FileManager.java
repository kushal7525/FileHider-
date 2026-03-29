import java.io.*;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;

public class FileManager {

    public static void encrypt(String input, String output, String password) {
        try {
            var cipher = CryptoUtils.getCipher(javax.crypto.Cipher.ENCRYPT_MODE, password);

            FileInputStream fis = new FileInputStream(input);
            FileOutputStream fos = new FileOutputStream(output);
            CipherOutputStream cos = new CipherOutputStream(fos, cipher);

            byte[] buffer = new byte[1024];
            int read;

            while ((read = fis.read(buffer)) != -1) {
                cos.write(buffer, 0, read);
            }

            cos.close();
            fis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void decrypt(String input, String output, String password) {
        try {
            var cipher = CryptoUtils.getCipher(javax.crypto.Cipher.DECRYPT_MODE, password);

            FileInputStream fis = new FileInputStream(input);
            CipherInputStream cis = new CipherInputStream(fis, cipher);
            FileOutputStream fos = new FileOutputStream(output);

            byte[] buffer = new byte[1024];
            int read;

            while ((read = cis.read(buffer)) != -1) {
                fos.write(buffer, 0, read);
            }

            cis.close();
            fos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}