package androidx.datastore.preferences.protobuf;

import java.util.Map.Entry;

public final class l2 implements Comparable, Map.Entry {
    public final Comparable b;
    public Object c;
    public final o2 d;

    public l2(o2 o20, Comparable comparable0, Object object0) {
        super();
        this.d = o20;
        this.b = comparable0;
        this.c = object0;
    }

    public int compareTo(l2 l20) {
        return this.getKey().compareTo(l20.getKey());
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((l2)object0));
    }

    @Override
    public boolean equals(Object object0) {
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

    public Comparable getKey() {
        return this.b;
    }

    @Override
    public Object getKey() {
        return this.getKey();
    }

    @Override
    public Object getValue() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.b == null ? 0 : this.b.hashCode();
        Object object0 = this.c;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v ^ v1;
    }

    @Override
    public Object setValue(Object object0) {
        this.d.b();
        Object object1 = this.c;
        this.c = object0;
        return object1;
    }

    @Override
    public String toString() {
        return this.b + "=" + this.c;
    }
}

