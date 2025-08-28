package androidx.datastore.preferences.core;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L;
import kotlinx.coroutines.j0;

public abstract class a {
    public static final Set immutableCopyOfSet(Set set0) {
        A.checkNotNullParameter(set0, "set");
        Set set1 = Collections.unmodifiableSet(s0.toSet(set0));
        A.checkNotNullExpressionValue(set1, "unmodifiableSet(set.toSet())");
        return set1;
    }

    public static final Map immutableMap(Map map0) {
        A.checkNotNullParameter(map0, "map");
        Map map1 = Collections.unmodifiableMap(map0);
        A.checkNotNullExpressionValue(map1, "unmodifiableMap(map)");
        return map1;
    }

    public static final L ioDispatcher() {
        return j0.getIO();
    }
}

