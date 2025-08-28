package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class k {
    public final Map a;
    public static final k b;

    static {
        k.b = new k(0);
    }

    public k() {
        super();
        this.a = new HashMap();
    }

    public k(int v) {
        super();
        this.a = Collections.emptyMap();
    }

    public final void add(u u0) {
        j j0 = new j(u0.getContainingTypeDefaultInstance(), u0.getNumber());
        this.a.put(j0, u0);
    }

    public u findLiteExtensionByNumber(E e0, int v) {
        j j0 = new j(e0, v);
        return (u)this.a.get(j0);
    }

    public static k getEmptyRegistry() {
        return k.b;
    }

    public static k newInstance() {
        return new k();
    }
}

