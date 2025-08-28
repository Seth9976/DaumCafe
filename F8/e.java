package F8;

import java.util.Map.Entry;
import java.util.Map;
import kotlin.jvm.internal.A;

public final class e {
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean containsEntry$kotlinx_collections_immutable(Map map0, Map.Entry map$Entry0) {
        A.checkNotNullParameter(map0, "map");
        A.checkNotNullParameter(map$Entry0, "element");
        Object object0 = map0.get(map$Entry0.getKey());
        return object0 == null ? map$Entry0.getValue() == null && map0.containsKey(map$Entry0.getKey()) : A.areEqual(object0, map$Entry0.getValue());
    }

    public final boolean equals$kotlinx_collections_immutable(Map map0, Map map1) {
        A.checkNotNullParameter(map0, "thisMap");
        A.checkNotNullParameter(map1, "otherMap");
        if(map0.size() != map1.size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if(!map1.isEmpty()) {
            for(Object object0: map1.entrySet()) {
                if(!e.INSTANCE.containsEntry$kotlinx_collections_immutable(map0, ((Map.Entry)object0))) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    public final int hashCode$kotlinx_collections_immutable(Map map0) {
        A.checkNotNullParameter(map0, "map");
        return map0.entrySet().hashCode();
    }
}

