package com.squareup.moshi;

import com.airbnb.lottie.parser.moshi.e;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Set;

final class LinkedHashTreeMap extends AbstractMap implements Serializable {
    static final boolean $assertionsDisabled;
    private static final Comparator NATURAL_ORDER;
    Comparator comparator;
    private V entrySet;
    final Z header;
    private X keySet;
    int modCount;
    int size;
    Z[] table;
    int threshold;

    static {
        LinkedHashTreeMap.NATURAL_ORDER = new S();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public LinkedHashTreeMap() {
        this(null);
    }

    public LinkedHashTreeMap(Comparator comparator0) {
        super();
        this.size = 0;
        this.modCount = 0;
        if(comparator0 == null) {
            comparator0 = LinkedHashTreeMap.NATURAL_ORDER;
        }
        this.comparator = comparator0;
        this.header = new Z();
        this.table = new Z[16];
        this.threshold = 12;
    }

    @Override
    public void clear() {
        Arrays.fill(this.table, null);
        this.size = 0;
        ++this.modCount;
        Z z0 = this.header;
        for(Z z1 = z0.e; z1 != z0; z1 = z2) {
            Z z2 = z1.e;
            z1.f = null;
            z1.e = null;
        }
        z0.f = z0;
        z0.e = z0;
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.findByObject(object0) != null;
    }

    private void doubleCapacity() {
        Z[] arr_z = LinkedHashTreeMap.doubleCapacity(this.table);
        this.table = arr_z;
        this.threshold = arr_z.length / 4 + arr_z.length / 2;
    }

    public static Z[] doubleCapacity(Z[] arr_z) {
        Z z7;
        Z[] arr_z1 = new Z[arr_z.length * 2];
        T t0 = new T();  // 初始化器: Ljava/lang/Object;-><init>()V
        e e0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e e1 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        for(int v = 0; v < arr_z.length; ++v) {
            Z z0 = arr_z[v];
            if(z0 != null) {
                Z z1 = null;
                Z z2 = z0;
                Z z3 = null;
                while(z2 != null) {
                    z2.b = z3;
                    z3 = z2;
                    z2 = z2.c;
                }
                t0.a = z3;
                int v1 = 0;
                int v2 = 0;
                Z z4;
                while((z4 = t0.next()) != null) {
                    if((z4.h & arr_z.length) == 0) {
                        ++v1;
                    }
                    else {
                        ++v2;
                    }
                }
                e0.a = Integer.highestOneBit(v1) * 2 - 1 - v1;
                e0.c = 0;
                e0.b = 0;
                e0.d = null;
                e1.a = Integer.highestOneBit(v2) * 2 - 1 - v2;
                e1.c = 0;
                e1.b = 0;
                e1.d = null;
                Z z5 = null;
                while(z0 != null) {
                    z0.b = z5;
                    z5 = z0;
                    z0 = z0.c;
                }
                t0.a = z5;
                Z z6;
                while((z6 = t0.next()) != null) {
                    if((z6.h & arr_z.length) == 0) {
                        e0.b(z6);
                    }
                    else {
                        e1.b(z6);
                    }
                }
                if(v1 > 0) {
                    z7 = (Z)e0.d;
                    if(z7.b != null) {
                        throw new IllegalStateException();
                    }
                }
                else {
                    z7 = null;
                }
                arr_z1[v] = z7;
                int v3 = v + arr_z.length;
                if(v2 > 0) {
                    z1 = (Z)e1.d;
                    if(z1.b != null) {
                        throw new IllegalStateException();
                    }
                }
                arr_z1[v3] = z1;
            }
        }
        return arr_z1;
    }

    @Override
    public Set entrySet() {
        V v0 = this.entrySet;
        if(v0 == null) {
            v0 = new V(this);
            this.entrySet = v0;
        }
        return v0;
    }

    // 去混淆评级： 低(20)
    private boolean equal(Object object0, Object object1) {
        return object0 == object1 || object0 != null && object0.equals(object1);
    }

    public Z find(Object object0, boolean z) {
        Z z4;
        int v2;
        Comparator comparator0 = this.comparator;
        Z[] arr_z = this.table;
        int v = LinkedHashTreeMap.secondaryHash(object0.hashCode());
        int v1 = arr_z.length - 1 & v;
        Z z1 = arr_z[v1];
        if(z1 == null) {
            v2 = 0;
        }
        else {
            Comparable comparable0 = comparator0 == LinkedHashTreeMap.NATURAL_ORDER ? ((Comparable)object0) : null;
            while(true) {
                v2 = comparable0 == null ? comparator0.compare(object0, z1.g) : comparable0.compareTo(z1.g);
                if(v2 == 0) {
                    return z1;
                }
                Z z2 = v2 >= 0 ? z1.d : z1.c;
                if(z2 == null) {
                    break;
                }
                z1 = z2;
            }
        }
        if(!z) {
            return null;
        }
        Z z3 = this.header;
        if(z1 == null) {
            if(comparator0 == LinkedHashTreeMap.NATURAL_ORDER && !(object0 instanceof Comparable)) {
                throw new ClassCastException(object0.getClass().getName() + " is not Comparable");
            }
            z4 = new Z(null, object0, v, z3, z3.f);
            arr_z[v1] = z4;
        }
        else {
            z4 = new Z(z1, object0, v, z3, z3.f);
            if(v2 < 0) {
                z1.c = z4;
            }
            else {
                z1.d = z4;
            }
            this.rebalance(z1, true);
        }
        int v3 = this.size;
        this.size = v3 + 1;
        if(v3 > this.threshold) {
            this.doubleCapacity();
        }
        ++this.modCount;
        return z4;
    }

    public Z findByEntry(Map.Entry map$Entry0) {
        Z z0 = this.findByObject(map$Entry0.getKey());
        return z0 != null && this.equal(z0.i, map$Entry0.getValue()) ? z0 : null;
    }

    public Z findByObject(Object object0) {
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
        Z z0 = this.findByObject(object0);
        return z0 == null ? null : z0.i;
    }

    @Override
    public Set keySet() {
        X x0 = this.keySet;
        if(x0 == null) {
            x0 = new X(this);
            this.keySet = x0;
        }
        return x0;
    }

    @Override
    public Object put(Object object0, Object object1) {
        if(object0 == null) {
            throw new NullPointerException("key == null");
        }
        Z z0 = this.find(object0, true);
        Object object2 = z0.i;
        z0.i = object1;
        return object2;
    }

    private void rebalance(Z z0, boolean z1) {
    alab1:
        while(z0 != null) {
            Z z2 = z0.c;
            Z z3 = z0.d;
            int v = 0;
            int v1 = z2 == null ? 0 : z2.j;
            int v2 = z3 == null ? 0 : z3.j;
            int v3 = v1 - v2;
            if(v3 == -2) {
                Z z4 = z3.c;
                int v4 = z3.d == null ? 0 : z3.d.j;
                if(z4 != null) {
                    v = z4.j;
                }
                if(v - v4 != -1 && (v - v4 != 0 || z1)) {
                    this.rotateRight(z3);
                }
                this.rotateLeft(z0);
                if(z1) {
                    return;
                }
            }
            else {
                switch(v3) {
                    case 0: {
                        z0.j = v1 + 1;
                        if(z1) {
                            return;
                        }
                        break;
                    }
                    case 2: {
                        Z z5 = z2.c;
                        int v5 = z2.d == null ? 0 : z2.d.j;
                        if(z5 != null) {
                            v = z5.j;
                        }
                        if(v - v5 != 1 && (v - v5 != 0 || z1)) {
                            this.rotateLeft(z2);
                        }
                        this.rotateRight(z0);
                        if(z1) {
                            return;
                        }
                        break;
                    }
                    default: {
                        z0.j = Math.max(v1, v2) + 1;
                        if(!z1) {
                            break alab1;
                        }
                    }
                }
            }
            z0 = z0.b;
        }
    }

    @Override
    public Object remove(Object object0) {
        Z z0 = this.removeInternalByKey(object0);
        return z0 == null ? null : z0.i;
    }

    public void removeInternal(Z z0, boolean z1) {
        int v1;
        if(z1) {
            z0.f.e = z0.e;
            z0.e.f = z0.f;
            z0.f = null;
            z0.e = null;
        }
        Z z2 = z0.c;
        Z z3 = z0.d;
        Z z4 = z0.b;
        int v = 0;
        if(z2 != null && z3 != null) {
            Z z5 = z2.j <= z3.j ? z3.first() : z2.last();
            this.removeInternal(z5, false);
            Z z6 = z0.c;
            if(z6 == null) {
                v1 = 0;
            }
            else {
                v1 = z6.j;
                z5.c = z6;
                z6.b = z5;
                z0.c = null;
            }
            Z z7 = z0.d;
            if(z7 != null) {
                v = z7.j;
                z5.d = z7;
                z7.b = z5;
                z0.d = null;
            }
            z5.j = Math.max(v1, v) + 1;
            this.replaceInParent(z0, z5);
            return;
        }
        if(z2 != null) {
            this.replaceInParent(z0, z2);
            z0.c = null;
        }
        else if(z3 == null) {
            this.replaceInParent(z0, null);
        }
        else {
            this.replaceInParent(z0, z3);
            z0.d = null;
        }
        this.rebalance(z4, false);
        --this.size;
        ++this.modCount;
    }

    public Z removeInternalByKey(Object object0) {
        Z z0 = this.findByObject(object0);
        if(z0 != null) {
            this.removeInternal(z0, true);
        }
        return z0;
    }

    private void replaceInParent(Z z0, Z z1) {
        Z z2 = z0.b;
        z0.b = null;
        if(z1 != null) {
            z1.b = z2;
        }
        if(z2 != null) {
            if(z2.c == z0) {
                z2.c = z1;
                return;
            }
            z2.d = z1;
            return;
        }
        this.table[z0.h & this.table.length - 1] = z1;
    }

    private void rotateLeft(Z z0) {
        Z z1 = z0.c;
        Z z2 = z0.d;
        Z z3 = z2.c;
        Z z4 = z2.d;
        z0.d = z3;
        if(z3 != null) {
            z3.b = z0;
        }
        this.replaceInParent(z0, z2);
        z2.c = z0;
        z0.b = z2;
        int v = 0;
        int v1 = Math.max((z1 == null ? 0 : z1.j), (z3 == null ? 0 : z3.j));
        z0.j = v1 + 1;
        if(z4 != null) {
            v = z4.j;
        }
        z2.j = Math.max(v1 + 1, v) + 1;
    }

    private void rotateRight(Z z0) {
        Z z1 = z0.c;
        Z z2 = z0.d;
        Z z3 = z1.c;
        Z z4 = z1.d;
        z0.c = z4;
        if(z4 != null) {
            z4.b = z0;
        }
        this.replaceInParent(z0, z1);
        z1.d = z0;
        z0.b = z1;
        int v = 0;
        int v1 = Math.max((z2 == null ? 0 : z2.j), (z4 == null ? 0 : z4.j));
        z0.j = v1 + 1;
        if(z3 != null) {
            v = z3.j;
        }
        z1.j = Math.max(v1 + 1, v) + 1;
    }

    private static int secondaryHash(int v) {
        int v1 = v ^ (v >>> 20 ^ v >>> 12);
        return v1 >>> 4 ^ (v1 >>> 7 ^ v1);
    }

    @Override
    public int size() {
        return this.size;
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }
}

