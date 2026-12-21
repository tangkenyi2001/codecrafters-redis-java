package parsers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RESPParser {

    public static List<String> parse(InputStream in) throws IOException {
        //*2\r\n$4\r\nECHO\r\n$3\r\nhey\r\n
        String header = readLine(in);
        if (header.isEmpty()) return null;
        List<String> parsedCommands = new ArrayList<>();
        int commandCount = Integer.parseInt(header.substring(1));
        for (int i=0; i<commandCount;i++){
            int commandLen = Integer.parseInt(readLine(in).substring(1));
            parsedCommands.add(new String(in.readNBytes(commandLen), StandardCharsets.UTF_8));
            in.readNBytes(2);
        }
        return parsedCommands;
    }
    public static String readLine(InputStream in) throws IOException {
        StringBuilder readString = new StringBuilder();
        int b;
        boolean flag=false;
        while ((b = in.read()) != -1) {
            char c = (char) b;
            if (c=='\r'){
                flag=true;
                continue;
            }
            else if (c=='\n'){
                if (flag){
                    break;
                }
            }
            else{
                flag=false;
            }
            readString.append(c);
        }

        return readString.toString();

    }
}
