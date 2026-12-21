package commands.functions;

import java.util.List;

public class PingFunction implements RedisFunction{
    @Override
    public void execute(List<String> args, List<String> responses){
        responses.add("SIMPLE");
        responses.add("PONG");
    }
}
