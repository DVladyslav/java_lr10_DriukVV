package task2_3.t_lr5;

import org.apache.log4j.Logger;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;

public class Task3 {
    private static final Logger logger = Logger.getLogger(Task3.class);

    public String encryptString(String input, int key) throws IOException {
        logger.debug("Start encryption. Input length: " + input.length());

        StringWriter stringWriter = new StringWriter();
        try (EncryptWriter encryptWriter = new EncryptWriter(stringWriter, key)) {
            encryptWriter.write(input);
        }
        String result = stringWriter.toString();
        logger.debug("Encryption finished successfully.");
        return result;
    }

    public String decryptString(String input, int key) throws IOException {
        logger.debug("Start decryption.");
        StringReader stringReader = new StringReader(input);
        try (DecryptReader decryptReader = new DecryptReader(stringReader, key)) {
            char[] buffer = new char[input.length()];
            int charsRead = decryptReader.read(buffer);
            if (charsRead == -1) {
                logger.debug("Decrypted string is empty.");
                return "";
            }
            logger.debug("Decryption finished.");
            return new String(buffer, 0, charsRead);
        }
    }
}