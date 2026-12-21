package cache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Cache {
    private static final Cache instance = new Cache();
    private final Map<String,String> hashmap =new ConcurrentHashMap<>(); ;
    // Private constructor blocks external instantiation via `new`
    private Cache(){}
    public static Cache getInstance() {
        return instance;
    }
    public String get(String key){
        try{
            return hashmap.get(key);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String set(String key, String value){
        try{
            hashmap.put(key,value);
            return ("OK");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
