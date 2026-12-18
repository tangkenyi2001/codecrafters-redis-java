package responses;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class ResponseParser {
    public static void parse(OutputStream out,String response){
        try {
            String formattedString= "+" + response + "\\r\\n";
            out.write(formattedString.getBytes(StandardCharsets.UTF_8));
            out.flush();
        }catch (IOException e){
            System.out.println("IOException: " + e.getMessage());
        }
    }
}
