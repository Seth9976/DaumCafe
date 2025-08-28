package kotlinx.serialization.json.internal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class q {
    public static final Map createMapForCache(int v) {
        return new ConcurrentHashMap(v);
    }
}

