package commands.functions;

import cache.Cache;

import java.util.List;

public class SetFunction implements RedisFunction{
    public void execute(List<String> args, List<String> responses){
        Cache.getInstance().set(args.get(0),args.get(1));
        responses.add("SIMPLE");
        responses.add("OK");
    }
}
