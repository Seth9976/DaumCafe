package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;

abstract class AbstractMapBasedMultiset extends K implements Serializable {
    transient D5 backingMap;
    private static final long serialVersionUID;
    transient long size;

    public AbstractMapBasedMultiset(int v) {
        super();
        this.backingMap = this.newBackingMap(v);
    }

    @Override  // com.google.common.collect.K
    public final int add(Object object0, int v) {
        boolean z = true;
        if(v == 0) {
            return this.count(object0);
        }
        j0.checkArgument(v > 0, "occurrences cannot be negative: %s", v);
        int v1 = this.backingMap.e(object0);
        if(v1 == -1) {
            this.backingMap.put(object0, v);
            this.size += (long)v;
            return 0;
        }
        int v2 = this.backingMap.d(v1);
        long v3 = ((long)v2) + ((long)v);
        if(v3 > 0x7FFFFFFFL) {
            z = false;
        }
        j0.checkArgument(z, "too many occurrences: %s", v3);
        D5 d50 = this.backingMap;
        j0.checkElementIndex(v1, d50.c);
        d50.b[v1] = (int)v3;
        this.size += (long)v;
        return v2;
    }

    public void addTo(j5 j50) {
        j0.checkNotNull(j50);
        for(int v = this.backingMap.b(); v >= 0; v = this.backingMap.i(v)) {
            j50.add(this.backingMap.c(v), this.backingMap.d(v));
        }
    }

    @Override  // com.google.common.collect.K
    public final void clear() {
        this.backingMap.clear();
        this.size = 0L;
    }

    @Override  // com.google.common.collect.K
    public final int count(Object object0) {
        return this.backingMap.get(object0);
    }

    @Override  // com.google.common.collect.K
    public final int distinctElements() {
        return this.backingMap.c;
    }

    @Override  // com.google.common.collect.K
    public final Iterator elementIterator() {
        return new B(this, 0);
    }

    @Override  // com.google.common.collect.K
    public final Iterator entryIterator() {
        return new B(this, 1);
    }

    @Override  // com.google.common.collect.j5
    public final Iterator iterator() {
        return y5.c(this);
    }

    public abstract D5 newBackingMap(int arg1);

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        int v = objectInputStream0.readInt();
        this.backingMap = this.newBackingMap(3);
        V6.r(this, objectInputStream0, v);
    }

    @Override  // com.google.common.collect.K
    public final int remove(Object object0, int v) {
        if(v == 0) {
            return this.count(object0);
        }
        j0.checkArgument(v > 0, "occurrences cannot be negative: %s", v);
        int v1 = this.backingMap.e(object0);
        if(v1 == -1) {
            return 0;
        }
        int v2 = this.backingMap.d(v1);
        if(v2 > v) {
            D5 d50 = this.backingMap;
            j0.checkElementIndex(v1, d50.c);
            d50.b[v1] = v2 - v;
        }
        else {
            this.backingMap.l(v1);
            v = v2;
        }
        this.size -= (long)v;
        return v2;
    }

    @Override  // com.google.common.collect.K
    public final int setCount(Object object0, int v) {
        V6.f(v, "count");
        D5 d50 = this.backingMap;
        int v1 = v == 0 ? d50.remove(object0) : d50.put(object0, v);
        this.size += (long)(v - v1);
        return v1;
    }

    @Override  // com.google.common.collect.K
    public final boolean setCount(Object object0, int v, int v1) {
        V6.f(v, "oldCount");
        V6.f(v1, "newCount");
        int v2 = this.backingMap.e(object0);
        if(v2 == -1) {
            if(v != 0) {
                return false;
            }
            if(v1 > 0) {
                this.backingMap.put(object0, v1);
                this.size += (long)v1;
            }
            return true;
        }
        if(this.backingMap.d(v2) != v) {
            return false;
        }
        if(v1 == 0) {
            this.backingMap.l(v2);
            this.size -= (long)v;
            return true;
        }
        D5 d50 = this.backingMap;
        j0.checkElementIndex(v2, d50.c);
        d50.b[v2] = v1;
        this.size += (long)(v1 - v);
        return true;
    }

    @Override  // com.google.common.collect.j5
    public final int size() {
        return l.saturatedCast(this.size);
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        V6.A(this, objectOutputStream0);
    }
}

