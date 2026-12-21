package commands;

import commands.functions.EchoFunction;
import commands.functions.PingFunction;
import commands.functions.RedisFunction;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CommandHandler {
    private static final Map<String, RedisFunction> functions = Map.of(
            "PING", new PingFunction(),
            "ECHO", new EchoFunction()
    );
    public static List<String> handleCommand(List<String> command){
        List<String> responses = new ArrayList<>();
        if (command==null || command.isEmpty()){
            return null;
        }
        String curCommand = command.get(0);
        List<String> args = command.subList(1, command.size());
        functions.get(curCommand).execute(args, responses);
        return responses;
    }
}
