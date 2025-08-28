package com.google.common.collect;

import java.util.Map;

public final class c0 extends a0 {
    public final ArrayTable c;

    public c0(ArrayTable arrayTable0) {
        this.c = arrayTable0;
        super(arrayTable0.columnKeyToIndex);
    }

    @Override  // com.google.common.collect.a0
    public final String b() {
        return "Column";
    }

    @Override  // com.google.common.collect.a0
    public final Object c(int v) {
        return new b0(this.c, v, 0);
    }

    @Override  // com.google.common.collect.a0
    public final Object d(int v, Object object0) {
        Map map0 = (Map)object0;
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.a0
    public Object put(Object object0, Object object1) {
        return this.put(object0, ((Map)object1));
    }

    public Map put(Object object0, Map map0) {
        throw new UnsupportedOperationException();
    }
}

