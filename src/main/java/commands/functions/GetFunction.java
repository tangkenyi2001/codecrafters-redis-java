package commands.functions;

import cache.Cache;

import java.util.List;

public class GetFunction implements RedisFunction{
    public void execute(List<String> args, List<String> responses){
        responses.add("BULK STRING");
        responses.add(Cache.getInstance().get(args.getFirst()));
    }
}
