package com.google.gson.internal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;

public final class LinkedTreeMap extends AbstractMap implements Serializable {
    static final boolean $assertionsDisabled;
    private static final Comparator NATURAL_ORDER;
    private final boolean allowNullValues;
    private final Comparator comparator;
    private z entrySet;
    final D header;
    private B keySet;
    int modCount;
    D root;
    int size;

    static {
        LinkedTreeMap.NATURAL_ORDER = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public LinkedTreeMap() {
        this(LinkedTreeMap.NATURAL_ORDER, true);
    }

    public LinkedTreeMap(Comparator comparator0, boolean z) {
        super();
        this.size = 0;
        this.modCount = 0;
        if(comparator0 == null) {
            comparator0 = LinkedTreeMap.NATURAL_ORDER;
        }
        this.comparator = comparator0;
        this.allowNullValues = z;
        this.header = new D(z);
    }

    public LinkedTreeMap(boolean z) {
        this(LinkedTreeMap.NATURAL_ORDER, z);
    }

    @Override
    public void clear() {
        this.root = null;
        this.size = 0;
        ++this.modCount;
        this.header.f = this.header;
        this.header.e = this.header;
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.findByObject(object0) != null;
    }

    @Override
    public Set entrySet() {
        z z0 = this.entrySet;
        if(z0 == null) {
            z0 = new z(this);
            this.entrySet = z0;
        }
        return z0;
    }

    private boolean equal(Object object0, Object object1) {
        return Objects.equals(object0, object1);
    }

    public D find(Object object0, boolean z) {
        D d3;
        int v;
        Comparator comparator0 = this.comparator;
        D d0 = this.root;
        if(d0 == null) {
            v = 0;
        }
        else {
            Comparable comparable0 = comparator0 == LinkedTreeMap.NATURAL_ORDER ? ((Comparable)object0) : null;
            while(true) {
                v = comparable0 == null ? comparator0.compare(object0, d0.g) : comparable0.compareTo(d0.g);
                if(v == 0) {
                    return d0;
                }
                D d1 = v >= 0 ? d0.d : d0.c;
                if(d1 == null) {
                    break;
                }
                d0 = d1;
            }
        }
        if(!z) {
            return null;
        }
        D d2 = this.header;
        if(d0 == null) {
            if(comparator0 == LinkedTreeMap.NATURAL_ORDER && !(object0 instanceof Comparable)) {
                throw new ClassCastException(object0.getClass().getName() + " is not Comparable");
            }
            d3 = new D(this.allowNullValues, null, object0, d2, d2.f);
            this.root = d3;
        }
        else {
            d3 = new D(this.allowNullValues, d0, object0, d2, d2.f);
            if(v < 0) {
                d0.c = d3;
            }
            else {
                d0.d = d3;
            }
            this.rebalance(d0, true);
        }
        ++this.size;
        ++this.modCount;
        return d3;
    }

    public D findByEntry(Map.Entry map$Entry0) {
        D d0 = this.findByObject(map$Entry0.getKey());
        return d0 != null && this.equal(d0.i, map$Entry0.getValue()) ? d0 : null;
    }

    public D findByObject(Object object0) {
        if(object0 != null) {
            try {
                return this.find(object0, false);
            }
            catch(ClassCastException unused_ex) {
            }
        }
        return null;
    }

    @Override
    public Object get(Object object0) {
        D d0 = this.findByObject(object0);
        return d0 == null ? null : d0.i;
    }

    @Override
    public Set keySet() {
        B b0 = this.keySet;
        if(b0 == null) {
            b0 = new B(this);
            this.keySet = b0;
        }
        return b0;
    }

    @Override
    public Object put(Object object0, Object object1) {
        if(object0 == null) {
            throw new NullPointerException("key == null");
        }
        if(object1 == null && !this.allowNullValues) {
            throw new NullPointerException("value == null");
        }
        D d0 = this.find(object0, true);
        Object object2 = d0.i;
        d0.i = object1;
        return object2;
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(D d0, boolean z) {
    alab1:
        while(d0 != null) {
            D d1 = d0.c;
            D d2 = d0.d;
            int v = 0;
            int v1 = d1 == null ? 0 : d1.j;
            int v2 = d2 == null ? 0 : d2.j;
            int v3 = v1 - v2;
            if(v3 == -2) {
                D d3 = d2.c;
                int v4 = d2.d == null ? 0 : d2.d.j;
                if(d3 != null) {
                    v = d3.j;
                }
                if(v - v4 != -1 && (v - v4 != 0 || z)) {
                    this.rotateRight(d2);
                }
                this.rotateLeft(d0);
                if(z) {
                    return;
                }
            }
            else {
                switch(v3) {
                    case 0: {
                        d0.j = v1 + 1;
                        if(z) {
                            return;
                        }
                        break;
                    }
                    case 2: {
                        D d4 = d1.c;
                        int v5 = d1.d == null ? 0 : d1.d.j;
                        if(d4 != null) {
                            v = d4.j;
                        }
                        if(v - v5 != 1 && (v - v5 != 0 || z)) {
                            this.rotateLeft(d1);
                        }
                        this.rotateRight(d0);
                        if(z) {
                            return;
                        }
                        break;
                    }
                    default: {
                        d0.j = Math.max(v1, v2) + 1;
                        if(!z) {
                            break alab1;
                        }
                    }
                }
            }
            d0 = d0.b;
        }
    }

    @Override
    public Object remove(Object object0) {
        D d0 = this.removeInternalByKey(object0);
        return d0 == null ? null : d0.i;
    }

    public void removeInternal(D d0, boolean z) {
        int v1;
        if(z) {
            d0.f.e = d0.e;
            d0.e.f = d0.f;
        }
        D d1 = d0.c;
        D d2 = d0.d;
        D d3 = d0.b;
        int v = 0;
        if(d1 != null && d2 != null) {
            D d4 = d1.j <= d2.j ? d2.first() : d1.last();
            this.removeInternal(d4, false);
            D d5 = d0.c;
            if(d5 == null) {
                v1 = 0;
            }
            else {
                v1 = d5.j;
                d4.c = d5;
                d5.b = d4;
                d0.c = null;
            }
            D d6 = d0.d;
            if(d6 != null) {
                v = d6.j;
                d4.d = d6;
                d6.b = d4;
                d0.d = null;
            }
            d4.j = Math.max(v1, v) + 1;
            this.replaceInParent(d0, d4);
            return;
        }
        if(d1 != null) {
            this.replaceInParent(d0, d1);
            d0.c = null;
        }
        else if(d2 == null) {
            this.replaceInParent(d0, null);
        }
        else {
            this.replaceInParent(d0, d2);
            d0.d = null;
        }
        this.rebalance(d3, false);
        --this.size;
        ++this.modCount;
    }

    public D removeInternalByKey(Object object0) {
        D d0 = this.findByObject(object0);
        if(d0 != null) {
            this.removeInternal(d0, true);
        }
        return d0;
    }

    private void replaceInParent(D d0, D d1) {
        D d2 = d0.b;
        d0.b = null;
        if(d1 != null) {
            d1.b = d2;
        }
        if(d2 != null) {
            if(d2.c == d0) {
                d2.c = d1;
                return;
            }
            d2.d = d1;
            return;
        }
        this.root = d1;
    }

    private void rotateLeft(D d0) {
        D d1 = d0.c;
        D d2 = d0.d;
        D d3 = d2.c;
        D d4 = d2.d;
        d0.d = d3;
        if(d3 != null) {
            d3.b = d0;
        }
        this.replaceInParent(d0, d2);
        d2.c = d0;
        d0.b = d2;
        int v = 0;
        int v1 = Math.max((d1 == null ? 0 : d1.j), (d3 == null ? 0 : d3.j));
        d0.j = v1 + 1;
        if(d4 != null) {
            v = d4.j;
        }
        d2.j = Math.max(v1 + 1, v) + 1;
    }

    private void rotateRight(D d0) {
        D d1 = d0.c;
        D d2 = d0.d;
        D d3 = d1.c;
        D d4 = d1.d;
        d0.c = d4;
        if(d4 != null) {
            d4.b = d0;
        }
        this.replaceInParent(d0, d1);
        d1.d = d0;
        d0.b = d1;
        int v = 0;
        int v1 = Math.max((d2 == null ? 0 : d2.j), (d4 == null ? 0 : d4.j));
        d0.j = v1 + 1;
        if(d3 != null) {
            v = d3.j;
        }
        d1.j = Math.max(v1 + 1, v) + 1;
    }

    @Override
    public int size() {
        return this.size;
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }
}

