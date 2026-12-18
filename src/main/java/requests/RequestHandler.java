package requests;

import java.util.ArrayList;
import java.util.List;

public class RequestHandler {
    //Should take in requests
    //Return responses
    public static String handleRequest(List<String> commands){
        StringBuilder responses=new StringBuilder();
        for (String command : commands){
            switch (command){
                case "PING" :
                    responses.append("+PONG\r\n");
                    break;
            }
        }
        System.out.println(responses.toString());
        return responses.toString();
    }
}
