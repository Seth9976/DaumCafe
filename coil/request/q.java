package coil.request;

import coil.util.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.G0;

public final class q {
    public final Map a;

    public q() {
        super();
        this.a = new LinkedHashMap();
    }

    public q(t t0) {
        super();
        this.a = G0.toMutableMap(t.access$getEntries$p(t0));
    }

    public final t build() {
        return new t(c.toImmutableMap(this.a), null);
    }

    public final q remove(String s) {
        this.a.remove(s);
        return this;
    }

    public final q set(String s, Object object0) {
        return q.set$default(this, s, object0, null, 4, null);
    }

    public final q set(String s, Object object0, String s1) {
        s s2 = new s(object0, s1);
        this.a.put(s, s2);
        return this;
    }

    public static q set$default(q q0, String s, Object object0, String s1, int v, Object object1) {
        if((v & 4) != 0) {
            if(object0 != null) {
                return q0.set(s, object0, object0.toString());
            }
            s1 = null;
        }
        return q0.set(s, object0, s1);
    }
}

