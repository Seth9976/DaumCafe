package a1;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j extends f {
    public static final int $stable = 8;
    public final Map a;

    public j() {
        this(null, 1, null);
    }

    public j(Map map0) {
        super();
        this.a = map0;
    }

    public j(Map map0, int v, s s0) {
        if((v & 1) != 0) {
            map0 = new LinkedHashMap();
        }
        this(map0);
    }

    @Override  // a1.f
    public Map asMap() {
        return Collections.unmodifiableMap(this.a);
    }

    public final void clear() {
        this.a.clear();
    }

    @Override  // a1.f
    public boolean contains(d d0) {
        return this.a.containsKey(d0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof j && A.areEqual(this.a, ((j)object0).a);
    }

    @Override  // a1.f
    public Object get(d d0) {
        return this.a.get(d0);
    }

    public final Map getMap$glance_release() {
        return this.a;
    }

    @Override  // a1.f
    public Object getOrDefault(d d0, Object object0) {
        Object object1 = this.get(d0);
        return object1 == null ? object0 : object1;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // a1.f
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public final Object remove(d d0) {
        return this.a.remove(d0);
    }

    public final Object set(d d0, Object object0) {
        Object object1 = this.get(d0);
        if(object0 == null) {
            this.remove(d0);
            return object1;
        }
        this.a.put(d0, object0);
        return object1;
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}

