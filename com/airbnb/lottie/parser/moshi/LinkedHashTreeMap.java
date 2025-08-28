package com.airbnb.lottie.parser.moshi;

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
    private h entrySet;
    final l header;
    private j keySet;
    int modCount;
    int size;
    l[] table;
    int threshold;

    static {
        LinkedHashTreeMap.NATURAL_ORDER = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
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
        this.header = new l();
        this.table = new l[16];
        this.threshold = 12;
    }

    @Override
    public void clear() {
        Arrays.fill(this.table, null);
        this.size = 0;
        ++this.modCount;
        l l0 = this.header;
        for(l l1 = l0.e; l1 != l0; l1 = l2) {
            l l2 = l1.e;
            l1.f = null;
            l1.e = null;
        }
        l0.f = l0;
        l0.e = l0;
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.findByObject(object0) != null;
    }

    private void doubleCapacity() {
        l[] arr_l = LinkedHashTreeMap.doubleCapacity(this.table);
        this.table = arr_l;
        this.threshold = arr_l.length / 4 + arr_l.length / 2;
    }

    public static l[] doubleCapacity(l[] arr_l) {
        l l7;
        l[] arr_l1 = new l[arr_l.length * 2];
        f f0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        e e0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e e1 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        for(int v = 0; v < arr_l.length; ++v) {
            l l0 = arr_l[v];
            if(l0 != null) {
                l l1 = null;
                l l2 = l0;
                l l3 = null;
                while(l2 != null) {
                    l2.b = l3;
                    l3 = l2;
                    l2 = l2.c;
                }
                f0.a = l3;
                int v1 = 0;
                int v2 = 0;
                l l4;
                while((l4 = f0.next()) != null) {
                    if((l4.h & arr_l.length) == 0) {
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
                l l5 = null;
                while(l0 != null) {
                    l0.b = l5;
                    l5 = l0;
                    l0 = l0.c;
                }
                f0.a = l5;
                l l6;
                while((l6 = f0.next()) != null) {
                    if((l6.h & arr_l.length) == 0) {
                        e0.a(l6);
                    }
                    else {
                        e1.a(l6);
                    }
                }
                if(v1 > 0) {
                    l7 = (l)e0.d;
                    if(l7.b != null) {
                        throw new IllegalStateException();
                    }
                }
                else {
                    l7 = null;
                }
                arr_l1[v] = l7;
                int v3 = v + arr_l.length;
                if(v2 > 0) {
                    l1 = (l)e1.d;
                    if(l1.b != null) {
                        throw new IllegalStateException();
                    }
                }
                arr_l1[v3] = l1;
            }
        }
        return arr_l1;
    }

    @Override
    public Set entrySet() {
        h h0 = this.entrySet;
        if(h0 == null) {
            h0 = new h(this);
            this.entrySet = h0;
        }
        return h0;
    }

    // 去混淆评级： 低(20)
    private boolean equal(Object object0, Object object1) {
        return object0 == object1 || object0 != null && object0.equals(object1);
    }

    public l find(Object object0, boolean z) {
        l l3;
        int v2;
        Comparator comparator0 = this.comparator;
        l[] arr_l = this.table;
        int v = LinkedHashTreeMap.secondaryHash(object0.hashCode());
        int v1 = arr_l.length - 1 & v;
        l l0 = arr_l[v1];
        if(l0 == null) {
            v2 = 0;
        }
        else {
            Comparable comparable0 = comparator0 == LinkedHashTreeMap.NATURAL_ORDER ? ((Comparable)object0) : null;
            while(true) {
                v2 = comparable0 == null ? comparator0.compare(object0, l0.g) : comparable0.compareTo(l0.g);
                if(v2 == 0) {
                    return l0;
                }
                l l1 = v2 >= 0 ? l0.d : l0.c;
                if(l1 == null) {
                    break;
                }
                l0 = l1;
            }
        }
        if(!z) {
            return null;
        }
        l l2 = this.header;
        if(l0 == null) {
            if(comparator0 == LinkedHashTreeMap.NATURAL_ORDER && !(object0 instanceof Comparable)) {
                throw new ClassCastException(object0.getClass().getName() + " is not Comparable");
            }
            l3 = new l(null, object0, v, l2, l2.f);
            arr_l[v1] = l3;
        }
        else {
            l3 = new l(l0, object0, v, l2, l2.f);
            if(v2 < 0) {
                l0.c = l3;
            }
            else {
                l0.d = l3;
            }
            this.rebalance(l0, true);
        }
        int v3 = this.size;
        this.size = v3 + 1;
        if(v3 > this.threshold) {
            this.doubleCapacity();
        }
        ++this.modCount;
        return l3;
    }

    public l findByEntry(Map.Entry map$Entry0) {
        l l0 = this.findByObject(map$Entry0.getKey());
        return l0 != null && this.equal(l0.i, map$Entry0.getValue()) ? l0 : null;
    }

    public l findByObject(Object object0) {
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
        l l0 = this.findByObject(object0);
        return l0 == null ? null : l0.i;
    }

    @Override
    public Set keySet() {
        j j0 = this.keySet;
        if(j0 == null) {
            j0 = new j(this);
            this.keySet = j0;
        }
        return j0;
    }

    @Override
    public Object put(Object object0, Object object1) {
        if(object0 == null) {
            throw new NullPointerException("key == null");
        }
        l l0 = this.find(object0, true);
        Object object2 = l0.i;
        l0.i = object1;
        return object2;
    }

    private void rebalance(l l0, boolean z) {
    alab1:
        while(l0 != null) {
            l l1 = l0.c;
            l l2 = l0.d;
            int v = 0;
            int v1 = l1 == null ? 0 : l1.j;
            int v2 = l2 == null ? 0 : l2.j;
            int v3 = v1 - v2;
            if(v3 == -2) {
                l l3 = l2.c;
                int v4 = l2.d == null ? 0 : l2.d.j;
                if(l3 != null) {
                    v = l3.j;
                }
                if(v - v4 != -1 && (v - v4 != 0 || z)) {
                    this.rotateRight(l2);
                }
                this.rotateLeft(l0);
                if(z) {
                    return;
                }
            }
            else {
                switch(v3) {
                    case 0: {
                        l0.j = v1 + 1;
                        if(z) {
                            return;
                        }
                        break;
                    }
                    case 2: {
                        l l4 = l1.c;
                        int v5 = l1.d == null ? 0 : l1.d.j;
                        if(l4 != null) {
                            v = l4.j;
                        }
                        if(v - v5 != 1 && (v - v5 != 0 || z)) {
                            this.rotateLeft(l1);
                        }
                        this.rotateRight(l0);
                        if(z) {
                            return;
                        }
                        break;
                    }
                    default: {
                        l0.j = Math.max(v1, v2) + 1;
                        if(!z) {
                            break alab1;
                        }
                    }
                }
            }
            l0 = l0.b;
        }
    }

    @Override
    public Object remove(Object object0) {
        l l0 = this.removeInternalByKey(object0);
        return l0 == null ? null : l0.i;
    }

    public void removeInternal(l l0, boolean z) {
        int v1;
        if(z) {
            l0.f.e = l0.e;
            l0.e.f = l0.f;
            l0.f = null;
            l0.e = null;
        }
        l l1 = l0.c;
        l l2 = l0.d;
        l l3 = l0.b;
        int v = 0;
        if(l1 != null && l2 != null) {
            l l4 = l1.j <= l2.j ? l2.first() : l1.last();
            this.removeInternal(l4, false);
            l l5 = l0.c;
            if(l5 == null) {
                v1 = 0;
            }
            else {
                v1 = l5.j;
                l4.c = l5;
                l5.b = l4;
                l0.c = null;
            }
            l l6 = l0.d;
            if(l6 != null) {
                v = l6.j;
                l4.d = l6;
                l6.b = l4;
                l0.d = null;
            }
            l4.j = Math.max(v1, v) + 1;
            this.replaceInParent(l0, l4);
            return;
        }
        if(l1 != null) {
            this.replaceInParent(l0, l1);
            l0.c = null;
        }
        else if(l2 == null) {
            this.replaceInParent(l0, null);
        }
        else {
            this.replaceInParent(l0, l2);
            l0.d = null;
        }
        this.rebalance(l3, false);
        --this.size;
        ++this.modCount;
    }

    public l removeInternalByKey(Object object0) {
        l l0 = this.findByObject(object0);
        if(l0 != null) {
            this.removeInternal(l0, true);
        }
        return l0;
    }

    private void replaceInParent(l l0, l l1) {
        l l2 = l0.b;
        l0.b = null;
        if(l1 != null) {
            l1.b = l2;
        }
        if(l2 != null) {
            if(l2.c == l0) {
                l2.c = l1;
                return;
            }
            l2.d = l1;
            return;
        }
        this.table[l0.h & this.table.length - 1] = l1;
    }

    private void rotateLeft(l l0) {
        l l1 = l0.c;
        l l2 = l0.d;
        l l3 = l2.c;
        l l4 = l2.d;
        l0.d = l3;
        if(l3 != null) {
            l3.b = l0;
        }
        this.replaceInParent(l0, l2);
        l2.c = l0;
        l0.b = l2;
        int v = 0;
        int v1 = Math.max((l1 == null ? 0 : l1.j), (l3 == null ? 0 : l3.j));
        l0.j = v1 + 1;
        if(l4 != null) {
            v = l4.j;
        }
        l2.j = Math.max(v1 + 1, v) + 1;
    }

    private void rotateRight(l l0) {
        l l1 = l0.c;
        l l2 = l0.d;
        l l3 = l1.c;
        l l4 = l1.d;
        l0.c = l4;
        if(l4 != null) {
            l4.b = l0;
        }
        this.replaceInParent(l0, l1);
        l1.d = l0;
        l0.b = l1;
        int v = 0;
        int v1 = Math.max((l2 == null ? 0 : l2.j), (l4 == null ? 0 : l4.j));
        l0.j = v1 + 1;
        if(l3 != null) {
            v = l3.j;
        }
        l1.j = Math.max(v1 + 1, v) + 1;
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

