package encoders;

import java.util.List;

public class SimpleEncoder implements RESPEncoder{
    public String encode(List<String> response){
        if (response==null||response.isEmpty()){
            return null;
        }
        StringBuilder parsedString = new StringBuilder();
        //add the total number of characters
        parsedString.append('+');
        for (String str : response){
            parsedString.append(str);
            parsedString.append('\r');
            parsedString.append('\n');
        }
        return parsedString.toString();
    }

}
