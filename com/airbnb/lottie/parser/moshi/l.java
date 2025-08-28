package com.airbnb.lottie.parser.moshi;

import java.util.Map.Entry;

public final class l implements Map.Entry {
    public l b;
    public l c;
    public l d;
    public l e;
    public l f;
    public final Object g;
    public final int h;
    public Object i;
    public int j;

    public l() {
        super();
        this.g = null;
        this.h = -1;
        this.f = this;
        this.e = this;
    }

    public l(l l0, Object object0, int v, l l1, l l2) {
        super();
        this.b = l0;
        this.g = object0;
        this.h = v;
        this.j = 1;
        this.e = l1;
        this.f = l2;
        l2.e = this;
        l1.f = this;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 instanceof Map.Entry) {
            Object object1 = this.g;
            if(object1 == null) {
                if(((Map.Entry)object0).getKey() == null) {
                    return this.i == null ? ((Map.Entry)object0).getValue() == null : this.i.equals(((Map.Entry)object0).getValue());
                }
            }
            else if(object1.equals(((Map.Entry)object0).getKey())) {
                return this.i == null ? ((Map.Entry)object0).getValue() == null : this.i.equals(((Map.Entry)object0).getValue());
            }
        }
        return false;
    }

    public l first() {
        l l0 = this.c;
        l l1 = this;
        while(l0 != null) {
            l1 = l0;
            l0 = l0.c;
        }
        return l1;
    }

    @Override
    public Object getKey() {
        return this.g;
    }

    @Override
    public Object getValue() {
        return this.i;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.g == null ? 0 : this.g.hashCode();
        Object object0 = this.i;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v ^ v1;
    }

    public l last() {
        l l0 = this.d;
        l l1 = this;
        while(l0 != null) {
            l1 = l0;
            l0 = l0.d;
        }
        return l1;
    }

    @Override
    public Object setValue(Object object0) {
        Object object1 = this.i;
        this.i = object0;
        return object1;
    }

    @Override
    public String toString() {
        return this.g + "=" + this.i;
    }
}

