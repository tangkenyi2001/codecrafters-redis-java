package commands.functions;

import cache.Cache;

import java.util.List;
import java.util.Objects;

public class SetFunction implements RedisFunction{
    public void execute(List<String> args, List<String> responses){

        // if args>2 that means there is EX or PX
        if (args.size()>2){
            long now = System.currentTimeMillis();
            if (args.get(2).equalsIgnoreCase("EX")){
                long expiresAt = now + Long.parseLong(args.get(3)) * 1000;
                Cache.getInstance().set(args.get(0),args.get(1),expiresAt);
            }
            else if (args.get(2).equalsIgnoreCase( "PX")){
                long expiresAt = now + Long.parseLong(args.get(3));
                Cache.getInstance().set(args.get(0),args.get(1),expiresAt);
            }
        }
        else{
            Cache.getInstance().set(args.get(0),args.get(1));
        }
        responses.add("SIMPLE");
        responses.add("OK");
    }
}
