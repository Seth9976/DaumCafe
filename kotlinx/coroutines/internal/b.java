package kotlinx.coroutines.internal;

import U7.l;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class B {
    public static final int ADD_CLOSED = 2;
    public static final int ADD_FROZEN = 1;
    public static final int ADD_SUCCESS = 0;
    public static final int CAPACITY_BITS = 30;
    public static final long CLOSED_MASK = 0x2000000000000000L;
    public static final int CLOSED_SHIFT = 61;
    public static final z Companion = null;
    public static final long FROZEN_MASK = 0x1000000000000000L;
    public static final int FROZEN_SHIFT = 60;
    public static final long HEAD_MASK = 0x3FFFFFFFL;
    public static final int HEAD_SHIFT = 0;
    public static final int INITIAL_CAPACITY = 8;
    public static final int MAX_CAPACITY_MASK = 0x3FFFFFFF;
    public static final int MIN_ADD_SPIN_CAPACITY = 0x400;
    public static final N REMOVE_FROZEN = null;
    public static final long TAIL_MASK = 0xFFFFFFFC0000000L;
    public static final int TAIL_SHIFT = 30;
    private volatile Object _next$volatile;
    private volatile long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;
    public static final AtomicReferenceFieldUpdater e;
    public static final AtomicLongFieldUpdater f;

    static {
        B.Companion = new z(null);
        B.e = AtomicReferenceFieldUpdater.newUpdater(B.class, Object.class, "_next$volatile");
        B.f = AtomicLongFieldUpdater.newUpdater(B.class, "_state$volatile");
        B.REMOVE_FROZEN = new N("REMOVE_FROZEN");
    }

    public B(int v, boolean z) {
        super();
        this.a = v;
        this.b = z;
        this.c = v - 1;
        this.d = new AtomicReferenceArray(v);
        if(v - 1 > 0x3FFFFFFF || (v & v - 1) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int addLast(Object object0) {
        AtomicReferenceArray atomicReferenceArray0;
        int v2;
        int v1;
        do {
            while(true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater0 = B.f;
                long v = atomicLongFieldUpdater0.get(this);
                if((0x3000000000000000L & v) != 0L) {
                    return B.Companion.addFailReason(v);
                }
                v1 = (int)((0xFFFFFFFC0000000L & v) >> 30);
                v2 = this.c;
                if((v1 + 2 & v2) == (((int)(0x3FFFFFFFL & v)) & v2)) {
                    return 1;
                }
                atomicReferenceArray0 = this.d;
                if(this.b || atomicReferenceArray0.get(v1 & v2) == null) {
                    break;
                }
                if(this.a < 0x400 || (v1 - ((int)(0x3FFFFFFFL & v)) & 0x3FFFFFFF) > this.a >> 1) {
                    return 1;
                }
            }
        }
        while(!B.f.compareAndSet(this, v, B.Companion.updateTail(v, v1 + 1 & 0x3FFFFFFF)));
        atomicReferenceArray0.set(v1 & v2, object0);
        B b0 = this;
        while((atomicLongFieldUpdater0.get(b0) & 0x1000000000000000L) != 0L) {
            b0 = b0.next();
            AtomicReferenceArray atomicReferenceArray1 = b0.d;
            int v3 = b0.c & v1;
            Object object1 = atomicReferenceArray1.get(v3);
            if(!(object1 instanceof A) || ((A)object1).index != v1) {
                b0 = null;
            }
            else {
                atomicReferenceArray1.set(v3, object0);
            }
            if(b0 == null) {
                break;
            }
        }
        return 0;
    }

    public final boolean close() {
        do {
            AtomicLongFieldUpdater atomicLongFieldUpdater0 = B.f;
            long v = atomicLongFieldUpdater0.get(this);
            if(Long.compare(v & 0x2000000000000000L, 0L) != 0) {
                return true;
            }
            if((0x1000000000000000L & v) != 0L) {
                return false;
            }
        }
        while(!atomicLongFieldUpdater0.compareAndSet(this, v, 0x2000000000000000L | v));
        return true;
    }

    public final int getSize() {
        long v = B.f.get(this);
        return ((int)((v & 0xFFFFFFFC0000000L) >> 30)) - ((int)(0x3FFFFFFFL & v)) & 0x3FFFFFFF;
    }

    public final boolean isClosed() {
        return (B.f.get(this) & 0x2000000000000000L) != 0L;
    }

    public final boolean isEmpty() {
        long v = B.f.get(this);
        return ((int)(0x3FFFFFFFL & v)) == ((int)((v & 0xFFFFFFFC0000000L) >> 30));
    }

    public final List map(l l0) {
        List list0 = new ArrayList(this.a);
        long v = B.f.get(this);
        for(int v1 = (int)(0x3FFFFFFFL & v); true; ++v1) {
            int v2 = this.c;
            if((v1 & v2) == (((int)((v & 0xFFFFFFFC0000000L) >> 30)) & v2)) {
                break;
            }
            Object object0 = this.d.get(v2 & v1);
            if(object0 != null && !(object0 instanceof A)) {
                ((ArrayList)list0).add(l0.invoke(object0));
            }
        }
        return list0;
    }

    public final B next() {
        B b0;
        long v;
        AtomicLongFieldUpdater atomicLongFieldUpdater0;
        while(true) {
            atomicLongFieldUpdater0 = B.f;
            v = atomicLongFieldUpdater0.get(this);
            if((v & 0x1000000000000000L) != 0L) {
                break;
            }
            if(atomicLongFieldUpdater0.compareAndSet(this, v, v | 0x1000000000000000L)) {
                v |= 0x1000000000000000L;
                break;
            }
        }
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = B.e;
            b0 = (B)atomicReferenceFieldUpdater0.get(this);
            if(b0 != null) {
                break;
            }
            B b1 = new B(this.a * 2, this.b);
            int v1 = (int)(0x3FFFFFFFL & v);
            int v2;
            while((v2 = v1 & this.c) != (this.c & ((int)((0xFFFFFFFC0000000L & v) >> 30)))) {
                Object object0 = this.d.get(v2);
                if(object0 == null) {
                    object0 = new A(v1);
                }
                b1.d.set(b1.c & v1, object0);
                ++v1;
            }
            atomicLongFieldUpdater0.set(b1, v & 0xEFFFFFFFFFFFFFFFL);
            while(!atomicReferenceFieldUpdater0.compareAndSet(this, null, b1) && atomicReferenceFieldUpdater0.get(this) == null) {
            }
        }
        return b0;
    }

    public final Object removeFirstOrNull() {
        int v6;
        int v3;
        Object object0;
        AtomicReferenceArray atomicReferenceArray0;
        int v1;
        long v;
        do {
            while(true) {
                v = B.f.get(this);
                if((v & 0x1000000000000000L) != 0L) {
                    return B.REMOVE_FROZEN;
                }
                v1 = this.c;
                if((((int)((0xFFFFFFFC0000000L & v) >> 30)) & v1) == (((int)(v & 0x3FFFFFFFL)) & v1)) {
                    return null;
                }
                atomicReferenceArray0 = this.d;
                object0 = atomicReferenceArray0.get(((int)(v & 0x3FFFFFFFL)) & v1);
                boolean z = this.b;
                if(object0 != null) {
                    break;
                }
                if(z) {
                    return null;
                }
            }
            if(object0 instanceof A) {
                return null;
            }
            int v2 = ((int)(v & 0x3FFFFFFFL)) + 1 & 0x3FFFFFFF;
            v3 = v2;
            if(B.f.compareAndSet(this, v, B.Companion.updateHead(v, v2))) {
                atomicReferenceArray0.set(((int)(v & 0x3FFFFFFFL)) & v1, null);
                return object0;
            }
        }
        while(!z);
        B b0 = this;
        while(true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater0 = B.f;
            long v4 = atomicLongFieldUpdater0.get(b0);
            int v5 = (int)(v4 & 0x3FFFFFFFL);
            if((v4 & 0x1000000000000000L) == 0L) {
                v6 = v3;
                if(atomicLongFieldUpdater0.compareAndSet(b0, v4, B.Companion.updateHead(v4, v6))) {
                    b0.d.set(b0.c & v5, null);
                    b0 = null;
                label_33:
                    if(b0 == null) {
                        return object0;
                    }
                }
            }
            else {
                b0 = b0.next();
                v6 = v3;
                goto label_33;
            }
            v3 = v6;
        }
    }
}

