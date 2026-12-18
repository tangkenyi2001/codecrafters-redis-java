package requests;

import java.util.List;

public class RequestHandler {
    //Should take in requests
    //Return responses
    public static String handleRequest(List<String> commands){
        String firstCommand=commands.get(0);
        List<String> instructions = commands.subList(1,commands.size());
        String response = null;
        switch (firstCommand){
            case "PING" :
                response = "PONG";
                break;
        }
        return response;
    }
}
