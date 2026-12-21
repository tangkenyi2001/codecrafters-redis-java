package encoders;

import java.util.List;

public class ArrayEncoder implements RESPEncoder{
    public String encode(List<String> response) {
        if (response == null || response.isEmpty()) {
            return null;
        }
        StringBuilder parsedString = new StringBuilder();
        //add the total number of characters
        parsedString.append('*');
        parsedString.append(response.size());
        parsedString.append('\r');
        parsedString.append('\n');
        for (String str : response) {
            parsedString.append('$');
            parsedString.append(str.length());
            parsedString.append(str);
            parsedString.append('\r');
            parsedString.append('\n');
        }
        return parsedString.toString();
    }
}
