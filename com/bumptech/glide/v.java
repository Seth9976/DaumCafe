package com.bumptech.glide;

import U2.h;
import U2.k;
import U2.n;
import U2.o;
import U2.p;
import W2.r;
import W2.t;

public abstract class v implements Cloneable {
    public k b;

    public v() {
        super();
        this.b = h.getFactory();
    }

    public final v clone() {
        try {
            return (v)super.clone();
        }
        catch(CloneNotSupportedException cloneNotSupportedException0) {
            throw new RuntimeException(cloneNotSupportedException0);
        }
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public final v dontTransition() {
        return this.transition(h.getFactory());
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof v ? t.bothNullOrEqual(this.b, ((v)object0).b) : false;
    }

    @Override
    public int hashCode() {
        return this.b == null ? 0 : this.b.hashCode();
    }

    public final v transition(int v) {
        return this.transition(new n(v));
    }

    public final v transition(k k0) {
        this.b = (k)r.checkNotNull(k0);
        return this;
    }

    public final v transition(p p0) {
        return this.transition(new o(p0));
    }
}

