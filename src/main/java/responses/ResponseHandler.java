package responses;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ResponseHandler {
    public static void handleResponse(OutputStream out, String response) throws IOException {
        //need to add the padding for the response
        if (response==null||response.isEmpty()){
            return;
        }

        out.write(response.getBytes(StandardCharsets.UTF_8));
        out.flush();
    }
}
