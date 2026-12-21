package encoders;

import java.util.List;

public class BulkStringEncoder implements RESPEncoder{
    public String encode(List<String> response){
        if (response==null||response.isEmpty()){
            return null;
        }
        if (response.get(0) == null) {
            return "$-1\r\n"; // RESP null bulk string: key missing or expired
        }
        StringBuilder parsedString = new StringBuilder();
        //add the total number of characters
        parsedString.append('$');
        parsedString.append(response.get(0).length());
        parsedString.append('\r');
        parsedString.append('\n');
        parsedString.append(response.get(0));
        parsedString.append('\r');
        parsedString.append('\n');
        return parsedString.toString();
    }
}
