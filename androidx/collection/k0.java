package androidx.collection;

import V7.g;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.A;

public final class k0 extends v0 implements g {
    public final l0 c;

    public k0(l0 l00) {
        this.c = l00;
        super(l00);
    }

    @Override  // androidx.collection.v0
    public void clear() {
        this.c.clear();
    }

    @Override  // androidx.collection.v0
    public Set getEntries() {
        return new f0(this.c);
    }

    @Override  // androidx.collection.v0
    public Set getKeys() {
        return new h0(this.c);
    }

    @Override  // androidx.collection.v0
    public Collection getValues() {
        return new j0(this.c);
    }

    @Override  // androidx.collection.v0
    public Object put(Object object0, Object object1) {
        return this.c.put(object0, object1);
    }

    @Override  // androidx.collection.v0
    public void putAll(Map map0) {
        A.checkNotNullParameter(map0, "from");
        for(Object object0: map0.entrySet()) {
            this.put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
        }
    }

    @Override  // androidx.collection.v0
    public Object remove(Object object0) {
        return this.c.remove(object0);
    }
}

