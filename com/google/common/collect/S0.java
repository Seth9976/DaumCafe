package com.google.common.collect;

import com.google.common.base.d0;
import java.util.Map;

public final class s0 extends D {
    public final Object b;
    public int c;
    public final CompactHashMap d;

    public s0(CompactHashMap compactHashMap0, int v) {
        this.d = compactHashMap0;
        super();
        this.b = compactHashMap0.key(v);
        this.c = v;
    }

    public final void a() {
        Object object0 = this.b;
        CompactHashMap compactHashMap0 = this.d;
        if(this.c == -1 || this.c >= compactHashMap0.size() || !d0.equal(object0, compactHashMap0.key(this.c))) {
            this.c = compactHashMap0.indexOf(object0);
        }
    }

    @Override  // com.google.common.collect.D
    public Object getKey() {
        return this.b;
    }

    @Override  // com.google.common.collect.D
    public Object getValue() {
        CompactHashMap compactHashMap0 = this.d;
        Map map0 = compactHashMap0.delegateOrNull();
        if(map0 != null) {
            return map0.get(this.b);
        }
        this.a();
        return this.c == -1 ? null : compactHashMap0.value(this.c);
    }

    @Override  // com.google.common.collect.D
    public Object setValue(Object object0) {
        CompactHashMap compactHashMap0 = this.d;
        Map map0 = compactHashMap0.delegateOrNull();
        Object object1 = this.b;
        if(map0 != null) {
            return map0.put(object1, object0);
        }
        this.a();
        int v = this.c;
        if(v == -1) {
            compactHashMap0.put(object1, object0);
            return null;
        }
        Object object2 = compactHashMap0.value(v);
        compactHashMap0.setValue(this.c, object0);
        return object2;
    }
}

