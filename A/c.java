package A;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public final LinkedHashMap a;

    public c() {
        this(0, 0.0f, 3, null);
    }

    public c(int v, float f) {
        super();
        this.a = new LinkedHashMap(v, f, true);
    }

    public c(int v, float f, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 16;
        }
        if((v1 & 2) != 0) {
            f = 0.75f;
        }
        this(v, f);
    }

    public c(c c0) {
        A.checkNotNullParameter(c0, "original");
        this(0, 0.0f, 3, null);
        for(Object object0: c0.getEntries()) {
            this.put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
        }
    }

    public final Object get(Object object0) {
        A.checkNotNullParameter(object0, "key");
        return this.a.get(object0);
    }

    public final Set getEntries() {
        Set set0 = this.a.entrySet();
        A.checkNotNullExpressionValue(set0, "map.entries");
        return set0;
    }

    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    public final Object put(Object object0, Object object1) {
        A.checkNotNullParameter(object0, "key");
        A.checkNotNullParameter(object1, "value");
        return this.a.put(object0, object1);
    }

    public final Object remove(Object object0) {
        A.checkNotNullParameter(object0, "key");
        return this.a.remove(object0);
    }
}

