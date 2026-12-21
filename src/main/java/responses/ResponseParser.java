package responses;

import encoders.ArrayEncoder;
import encoders.BulkStringEncoder;
import encoders.RESPEncoder;
import encoders.SimpleEncoder;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public class ResponseParser {
    private static final Map<String, RESPEncoder> encoder =Map.of(
            "ARRAY", new ArrayEncoder(),
            "BULK STRING", new BulkStringEncoder(),
            "SIMPLE", new SimpleEncoder()
            );
    public static String parse(List<String> response){
        String returnType= response.get(0);
        List<String> content = response.subList(1,response.size());
        return encoder.get(returnType).encode(content);
    }
}
