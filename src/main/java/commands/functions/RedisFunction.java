package commands.functions;

import java.util.List;

public interface RedisFunction {
    void execute(List<String> args,List<String> responses);
}
