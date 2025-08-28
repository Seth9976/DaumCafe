package com.squareup.moshi;

import java.lang.reflect.Type;
import java.util.ArrayList;

public final class e0 {
    public final ArrayList a;
    public int b;

    public e0() {
        super();
        this.a = new ArrayList();
        this.b = 0;
    }

    public e0 add(B b0) {
        if(b0 == null) {
            throw new IllegalArgumentException("factory == null");
        }
        int v = this.b;
        this.b = v + 1;
        this.a.add(v, b0);
        return this;
    }

    public e0 add(Object object0) {
        if(object0 == null) {
            throw new IllegalArgumentException("adapter == null");
        }
        return this.add(g.get(object0));
    }

    public e0 add(Type type0, C c0) {
        if(type0 == null) {
            throw new IllegalArgumentException("type == null");
        }
        if(c0 == null) {
            throw new IllegalArgumentException("jsonAdapter == null");
        }
        return this.add(new c0(type0, c0));
    }

    public e0 add(Type type0, Class class0, C c0) {
        return this.add(h0.a(type0, class0, c0));
    }

    public e0 addLast(B b0) {
        if(b0 == null) {
            throw new IllegalArgumentException("factory == null");
        }
        this.a.add(b0);
        return this;
    }

    public e0 addLast(Object object0) {
        if(object0 == null) {
            throw new IllegalArgumentException("adapter == null");
        }
        return this.addLast(g.get(object0));
    }

    public e0 addLast(Type type0, C c0) {
        if(type0 == null) {
            throw new IllegalArgumentException("type == null");
        }
        if(c0 == null) {
            throw new IllegalArgumentException("jsonAdapter == null");
        }
        return this.addLast(new c0(type0, c0));
    }

    public e0 addLast(Type type0, Class class0, C c0) {
        return this.addLast(h0.a(type0, class0, c0));
    }

    public h0 build() {
        return new h0(this);
    }
}

