package commands.functions;

import java.util.List;

public class EchoFunction implements  RedisFunction{
    @Override
    public void execute(List<String> args, List<String> responses) {
        responses.add("BULK STRING");
        responses.add(args.get(0));
    }
}
