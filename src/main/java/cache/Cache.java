package cache;

import java.sql.Time;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Cache {
    private static final Cache instance = new Cache();
    private final Map<String,String> hashmap =new ConcurrentHashMap<>();
    private final Map<String, Long> timestamp =new ConcurrentHashMap<>();
    // Private constructor blocks external instantiation via `new`
    private Cache(){}
    public static Cache getInstance() {
        return instance;
    }
    public String get(String key){
        try{

            if (timestamp.containsKey(key)){
                long expiresAt = timestamp.get(key);
                if (expiresAt != 0 && System.currentTimeMillis() >= expiresAt){
                    timestamp.remove(key);
                    hashmap.remove(key);
                    return null;
                }
            }
            return hashmap.get(key);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String set(String key, String value){
        try{
            hashmap.put(key,value);
            timestamp.remove(key);
            return ("OK");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    public String set(String key, String value, long expiresAt){
        try{
            hashmap.put(key,value);
            timestamp.put(key,expiresAt);
            return ("OK");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
