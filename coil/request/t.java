package coil.request;

import V7.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class t implements a, Iterable {
    public static final r Companion;
    public static final t EMPTY;
    public final Map b;

    static {
        t.Companion = new r(null);
        t.EMPTY = new t();
    }

    public t() {
        this(G0.emptyMap());
    }

    public t(Map map0) {
        super();
        this.b = map0;
    }

    public t(Map map0, s s0) {
        this(map0);
    }

    public static final Map access$getEntries$p(t t0) {
        return t0.b;
    }

    public final coil.request.s entry(String s) {
        return (coil.request.s)this.b.get(s);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof t && A.areEqual(this.b, ((t)object0).b);
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        ArrayList arrayList0 = new ArrayList(this.b.size());
        for(Object object0: this.b.entrySet()) {
            arrayList0.add(kotlin.t.to(((String)((Map.Entry)object0).getKey()), ((coil.request.s)((Map.Entry)object0).getValue())));
        }
        return arrayList0.iterator();
    }

    public final String memoryCacheKey(String s) {
        coil.request.s s1 = (coil.request.s)this.b.get(s);
        return s1 == null ? null : s1.getMemoryCacheKey();
    }

    public final Map memoryCacheKeys() {
        if(this.isEmpty()) {
            return G0.emptyMap();
        }
        Map map0 = new LinkedHashMap();
        for(Object object0: this.b.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            String s = ((coil.request.s)map$Entry0.getValue()).getMemoryCacheKey();
            if(s != null) {
                map0.put(map$Entry0.getKey(), s);
            }
        }
        return map0;
    }

    public final q newBuilder() {
        return new q(this);
    }

    public final int size() {
        return this.b.size();
    }

    @Override
    public String toString() {
        return "Parameters(entries=" + this.b + ')';
    }

    public final Object value(String s) {
        coil.request.s s1 = (coil.request.s)this.b.get(s);
        return s1 == null ? null : s1.getValue();
    }

    public final Map values() {
        if(this.isEmpty()) {
            return G0.emptyMap();
        }
        Map map0 = new LinkedHashMap(F0.mapCapacity(this.b.size()));
        for(Object object0: this.b.entrySet()) {
            map0.put(((Map.Entry)object0).getKey(), ((coil.request.s)((Map.Entry)object0).getValue()).getValue());
        }
        return map0;
    }
}

