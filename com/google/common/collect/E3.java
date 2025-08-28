package com.google.common.collect;

public final class e3 extends D {
    public final Object b;
    public Object c;
    public e3 d;
    public e3 e;
    public e3 f;
    public e3 g;

    public e3(Object object0, Object object1) {
        super();
        this.b = object0;
        this.c = object1;
    }

    @Override  // com.google.common.collect.D
    public Object getKey() {
        return this.b;
    }

    @Override  // com.google.common.collect.D
    public Object getValue() {
        return this.c;
    }

    @Override  // com.google.common.collect.D
    public Object setValue(Object object0) {
        Object object1 = this.c;
        this.c = object0;
        return object1;
    }
}

