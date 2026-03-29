import java.io.FileInputStream;
import java.io.FileOutputStream;
import javax.crypto.Cipher;

public class FileDecryption {

    public static void decryptFile(String inputFile, String outputFile) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, FileEncryption.secretKey);

            FileInputStream fis = new FileInputStream(inputFile);
            FileOutputStream fos = new FileOutputStream(outputFile);

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null)
                    fos.write(output);
            }

            byte[] output = cipher.doFinal();
            if (output != null)
                fos.write(output);

            fis.close();
            fos.close();

            System.out.println("File Decrypted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}