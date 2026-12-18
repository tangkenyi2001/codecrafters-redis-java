package requests;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class RequestParser {
    public static List<String> parse(InputStream in) throws IOException {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(in, StandardCharsets.UTF_8));
        List<String> parsedCommands = new ArrayList<>();

        String header = reader.readLine();                 // "*3"
        if (header == null) return null;
        int count = Integer.parseInt(header.substring(1));

        for (int i=0; i<count;i++){
            reader.readLine();
            parsedCommands.add(reader.readLine());
        }
        return parsedCommands;
    }
}
