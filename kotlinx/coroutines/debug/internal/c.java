package kotlinx.coroutines.debug.internal;

import U7.p;
import Z7.B;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.A;

public final class c {
    public final int a;
    public final int b;
    public final int c;
    public final AtomicReferenceArray d;
    public final AtomicReferenceArray e;
    public final ConcurrentWeakMap f;
    public static final AtomicIntegerFieldUpdater g;
    private volatile int load$volatile;

    static {
        c.g = AtomicIntegerFieldUpdater.newUpdater(c.class, "load$volatile");
    }

    public c(ConcurrentWeakMap concurrentWeakMap0, int v) {
        this.f = concurrentWeakMap0;
        super();
        this.a = v;
        this.b = Integer.numberOfLeadingZeros(v) + 1;
        this.c = v * 2 / 3;
        this.d = new AtomicReferenceArray(v);
        this.e = new AtomicReferenceArray(v);
    }

    public final void a(int v) {
        while(true) {
            AtomicReferenceArray atomicReferenceArray0 = this.e;
            Object object0 = atomicReferenceArray0.get(v);
            if(object0 == null) {
                return;
            }
            if(object0 instanceof o) {
                return;
            }
            do {
                if(atomicReferenceArray0.compareAndSet(v, object0, null)) {
                    ConcurrentWeakMap.access$decrementSize(this.f);
                    return;
                }
            }
            while(atomicReferenceArray0.get(v) == object0);
        }
    }

    public static final int access$getAllocated$p(c c0) {
        return c0.a;
    }

    public static final AtomicReferenceArray access$getKeys(c c0) {
        return c0.d;
    }

    public static final AtomicReferenceArray access$getValues(c c0) {
        return c0.e;
    }

    public final void cleanWeakRef(n n0) {
        for(int v = n0.hash * -1640531527 >>> this.b; true; --v) {
            n n1 = (n)this.d.get(v);
            if(n1 == null) {
                return;
            }
            if(n1 == n0) {
                this.a(v);
                return;
            }
            if(v == 0) {
                v = this.a;
            }
        }
    }

    public final Object getImpl(Object object0) {
        for(int v = object0.hashCode() * -1640531527 >>> this.b; true; --v) {
            n n0 = (n)this.d.get(v);
            if(n0 == null) {
                return null;
            }
            Object object1 = n0.get();
            if(A.areEqual(object0, object1)) {
                Object object2 = this.e.get(v);
                return object2 instanceof o ? ((o)object2).ref : object2;
            }
            if(object1 == null) {
                this.a(v);
            }
            if(v == 0) {
                v = this.a;
            }
        }
    }

    public final Iterator keyValueIterator(p p0) {
        return new b(this, p0);
    }

    public final Object putImpl(Object object0, Object object1, n n0) {
        int v = object0.hashCode() * -1640531527 >>> this.b;
        boolean z = false;
    alab1:
        while(true) {
            AtomicReferenceArray atomicReferenceArray0 = this.d;
            n n1 = (n)atomicReferenceArray0.get(v);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = c.g;
            if(n1 == null) {
                if(object1 == null) {
                    return null;
                }
                if(!z) {
                    do {
                        int v1 = atomicIntegerFieldUpdater0.get(this);
                        if(v1 >= this.c) {
                            return f.access$getREHASH$p();
                        }
                    }
                    while(!atomicIntegerFieldUpdater0.compareAndSet(this, v1, v1 + 1));
                    z = true;
                }
                if(n0 == null) {
                    n0 = new n(object0, this.f.b);
                }
                n n2 = n0;
                while(!atomicReferenceArray0.compareAndSet(v, null, n2)) {
                    if(atomicReferenceArray0.get(v) == null) {
                        continue;
                    }
                    continue alab1;
                }
            }
            else {
                Object object2 = n1.get();
                if(!A.areEqual(object0, object2)) {
                    goto label_32;
                }
                else if(z) {
                    atomicIntegerFieldUpdater0.decrementAndGet(this);
                }
            }
            while(true) {
                AtomicReferenceArray atomicReferenceArray1 = this.e;
                Object object3 = atomicReferenceArray1.get(v);
                if(object3 instanceof o) {
                    return f.access$getREHASH$p();
                }
                do {
                    if(atomicReferenceArray1.compareAndSet(v, object3, object1)) {
                        return object3;
                    }
                }
                while(atomicReferenceArray1.get(v) == object3);
            }
        label_32:
            if(object2 == null) {
                this.a(v);
            }
            if(v == 0) {
                v = this.a;
            }
            --v;
        }
    }

    public static Object putImpl$default(c c0, Object object0, Object object1, n n0, int v, Object object2) {
        if((v & 4) != 0) {
            n0 = null;
        }
        return c0.putImpl(object0, object1, n0);
    }

    public final c rehash() {
        c c0;
    alab1:
        while(true) {
            c0 = new c(this.f, Integer.highestOneBit(B.coerceAtLeast(this.f.size(), 4)) * 4);
            int v = 0;
            while(true) {
                if(v >= this.a) {
                    break alab1;
                }
                n n0 = (n)this.d.get(v);
                Object object0 = n0 == null ? null : n0.get();
                if(n0 != null && object0 == null) {
                    this.a(v);
                }
                while(true) {
                    AtomicReferenceArray atomicReferenceArray0 = this.e;
                    Object object1 = atomicReferenceArray0.get(v);
                    if(object1 instanceof o) {
                        object1 = ((o)object1).ref;
                        break;
                    }
                    o o0 = f.access$mark(object1);
                label_13:
                    if(atomicReferenceArray0.compareAndSet(v, object1, o0)) {
                        break;
                    }
                    if(atomicReferenceArray0.get(v) != object1) {
                        continue;
                    }
                    if(false) {
                        break;
                    }
                    goto label_13;
                }
                if(object0 != null && object1 != null && c0.putImpl(object0, object1, n0) == f.access$getREHASH$p()) {
                    break;
                }
                ++v;
            }
        }
        return c0;
    }
}

