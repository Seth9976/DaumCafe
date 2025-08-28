package com.google.android.gms.internal.measurement;

import java.util.Map.Entry;

public final class R4 implements Comparable, Map.Entry {
    public final Comparable b;
    public Object c;
    public final N4 d;

    public R4(N4 n40, Comparable comparable0, Object object0) {
        super();
        this.d = n40;
        this.b = comparable0;
        this.c = object0;
    }

    @Override
    public final int compareTo(Object object0) {
        return ((Comparable)this.getKey()).compareTo(((Comparable)((R4)object0).getKey()));
    }

    @Override
    public final boolean equals(Object object0) {
        boolean z;
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Map.Entry)) {
            return false;
        }
        Object object1 = ((Map.Entry)object0).getKey();
        Comparable comparable0 = this.b;
        if(comparable0 != null) {
            z = comparable0.equals(object1);
        }
        else if(object1 == null) {
            z = true;
        }
        else {
            z = false;
        }
        if(z) {
            Object object2 = this.c;
            Object object3 = ((Map.Entry)object0).getValue();
            return object2 == null ? object3 == null : object2.equals(object3);
        }
        return false;
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        return this.c;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.b == null ? 0 : this.b.hashCode();
        Object object0 = this.c;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v ^ v1;
    }

    @Override
    public final Object setValue(Object object0) {
        this.d.d();
        Object object1 = this.c;
        this.c = object0;
        return object1;
    }

    @Override
    public final String toString() {
        return this.b + "=" + this.c;
    }
}

