package encoders;

import java.util.List;

public interface RESPEncoder {
    public String encode(List<String> response);
}
