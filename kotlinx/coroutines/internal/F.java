package kotlinx.coroutines.internal;

import U7.p;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public abstract class f {
    public static final N a;

    static {
        f.a = new N("CLOSED");
    }

    public static final g close(g g0) {
        while(true) {
            Object object0 = g.access$getNextOrClosed(g0);
            if(object0 == f.a) {
                return g0;
            }
            if(((g)object0) == null) {
                if(!g0.markAsClosed()) {
                    continue;
                }
                return g0;
            }
            g0 = (g)object0;
        }
    }

    public static final Object findSegmentAndMoveForward$atomicfu(Object object0, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0, long v, K k0, p p0) {
        Object object1;
    alab1:
        while(true) {
            object1 = f.findSegmentInternal(k0, v, p0);
            if(L.isClosed-impl(object1)) {
                break;
            }
            K k1 = L.getSegment-impl(object1);
            while(true) {
                K k2 = (K)atomicReferenceFieldUpdater0.get(object0);
                if(k2.id >= k1.id) {
                    break alab1;
                }
                if(!k1.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(object0, k2, k1)) {
                        if(!k2.decPointers$kotlinx_coroutines_core()) {
                            break alab1;
                        }
                        k2.remove();
                        return object1;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(object0) == k2);
                if(k1.decPointers$kotlinx_coroutines_core()) {
                    k1.remove();
                }
            }
        }
        return object1;
    }

    public static final Object findSegmentAndMoveForward$atomicfu$array(AtomicReferenceArray atomicReferenceArray0, int v, long v1, K k0, p p0) {
        Object object0;
    alab1:
        while(true) {
            object0 = f.findSegmentInternal(k0, v1, p0);
            if(L.isClosed-impl(object0)) {
                break;
            }
            K k1 = L.getSegment-impl(object0);
            while(true) {
                K k2 = (K)atomicReferenceArray0.get(v);
                if(k2.id >= k1.id) {
                    break alab1;
                }
                if(!k1.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                do {
                    if(atomicReferenceArray0.compareAndSet(v, k2, k1)) {
                        if(!k2.decPointers$kotlinx_coroutines_core()) {
                            break alab1;
                        }
                        k2.remove();
                        return object0;
                    }
                }
                while(atomicReferenceArray0.get(v) == k2);
                if(k1.decPointers$kotlinx_coroutines_core()) {
                    k1.remove();
                }
            }
        }
        return object0;
    }

    public static final Object findSegmentInternal(K k0, long v, p p0) {
        while(true) {
            if(k0.id >= v && !k0.isRemoved()) {
                return k0;
            }
            Object object0 = g.access$getNextOrClosed(k0);
            if(object0 == f.a) {
                return f.a;
            }
            K k1 = (K)(((g)object0));
            if(k1 == null) {
                k1 = (K)p0.invoke(((long)(k0.id + 1L)), k0);
                if(!k0.trySetNext(k1)) {
                    continue;
                }
                if(k0.isRemoved()) {
                    k0.remove();
                }
            }
            k0 = k1;
        }
    }

    public static final boolean moveForward$atomicfu(Object object0, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0, K k0) {
        while(true) {
            K k1 = (K)atomicReferenceFieldUpdater0.get(object0);
            if(Long.compare(k1.id, k0.id) >= 0) {
                return true;
            }
            if(!k0.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(object0, k1, k0)) {
                    if(k1.decPointers$kotlinx_coroutines_core()) {
                        k1.remove();
                    }
                    return true;
                }
            }
            while(atomicReferenceFieldUpdater0.get(object0) == k1);
            if(k0.decPointers$kotlinx_coroutines_core()) {
                k0.remove();
            }
        }
    }

    public static final boolean moveForward$atomicfu$array(AtomicReferenceArray atomicReferenceArray0, int v, K k0) {
        while(true) {
            K k1 = (K)atomicReferenceArray0.get(v);
            if(Long.compare(k1.id, k0.id) >= 0) {
                return true;
            }
            if(!k0.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            do {
                if(atomicReferenceArray0.compareAndSet(v, k1, k0)) {
                    if(k1.decPointers$kotlinx_coroutines_core()) {
                        k1.remove();
                    }
                    return true;
                }
            }
            while(atomicReferenceArray0.get(v) == k1);
            if(k0.decPointers$kotlinx_coroutines_core()) {
                k0.remove();
            }
        }
    }
}

