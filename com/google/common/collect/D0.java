package com.google.common.collect;

import java.util.Map;

public final class d0 extends a0 {
    public final ArrayTable c;

    public d0(ArrayTable arrayTable0) {
        this.c = arrayTable0;
        super(arrayTable0.rowKeyToIndex);
    }

    @Override  // com.google.common.collect.a0
    public final String b() {
        return "Row";
    }

    @Override  // com.google.common.collect.a0
    public final Object c(int v) {
        return new b0(this.c, v, 1);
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

