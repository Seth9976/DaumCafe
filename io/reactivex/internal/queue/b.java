package io.reactivex.internal.queue;

import C7.n;
import io.reactivex.internal.util.m;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class b implements n {
    public final AtomicLong b;
    public final int c;
    public long d;
    public final int e;
    public AtomicReferenceArray f;
    public final int g;
    public AtomicReferenceArray h;
    public final AtomicLong i;
    public static final int j;
    public static final Object k;

    static {
        b.j = 0x1000;
        b.k = new Object();
    }

    public b(int v) {
        super();
        AtomicLong atomicLong0 = new AtomicLong();
        this.b = atomicLong0;
        this.i = new AtomicLong();
        int v1 = m.roundToPowerOfTwo(Math.max(8, v));
        AtomicReferenceArray atomicReferenceArray0 = new AtomicReferenceArray(v1 + 1);
        this.f = atomicReferenceArray0;
        this.e = v1 - 1;
        this.c = Math.min(v1 / 4, b.j);
        this.h = atomicReferenceArray0;
        this.g = v1 - 1;
        this.d = (long)(v1 - 2);
        atomicLong0.lazySet(0L);
    }

    @Override  // C7.n
    public void clear() {
        while(true) {
            if(this.poll() != null) {
            }
            else if(this.isEmpty()) {
                break;
            }
        }
    }

    @Override  // C7.n
    public boolean isEmpty() {
        return this.b.get() == this.i.get();
    }

    @Override  // C7.n
    public boolean offer(Object object0) {
        if(object0 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray0 = this.f;
        AtomicLong atomicLong0 = this.b;
        long v = atomicLong0.get();
        int v1 = this.e;
        int v2 = ((int)v) & v1;
        if(Long.compare(v, this.d) < 0) {
            atomicReferenceArray0.lazySet(v2, object0);
            atomicLong0.lazySet(v + 1L);
            return true;
        }
        long v3 = ((long)this.c) + v;
        if(atomicReferenceArray0.get(((int)v3) & v1) == null) {
            this.d = v3 - 1L;
            atomicReferenceArray0.lazySet(v2, object0);
            atomicLong0.lazySet(v + 1L);
            return true;
        }
        if(atomicReferenceArray0.get(((int)(v + 1L)) & v1) == null) {
            atomicReferenceArray0.lazySet(v2, object0);
            atomicLong0.lazySet(v + 1L);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray1 = new AtomicReferenceArray(atomicReferenceArray0.length());
        this.f = atomicReferenceArray1;
        this.d = v + ((long)v1) - 1L;
        atomicReferenceArray1.lazySet(v2, object0);
        atomicReferenceArray0.lazySet(atomicReferenceArray0.length() - 1, atomicReferenceArray1);
        atomicReferenceArray0.lazySet(v2, b.k);
        atomicLong0.lazySet(v + 1L);
        return true;
    }

    @Override  // C7.n
    public boolean offer(Object object0, Object object1) {
        AtomicReferenceArray atomicReferenceArray0 = this.f;
        AtomicLong atomicLong0 = this.b;
        long v = atomicLong0.get();
        int v1 = this.e;
        if(atomicReferenceArray0.get(((int)(v + 2L)) & v1) == null) {
            int v2 = ((int)v) & v1;
            atomicReferenceArray0.lazySet(v2 + 1, object1);
            atomicReferenceArray0.lazySet(v2, object0);
            atomicLong0.lazySet(v + 2L);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray1 = new AtomicReferenceArray(atomicReferenceArray0.length());
        this.f = atomicReferenceArray1;
        int v3 = ((int)v) & v1;
        atomicReferenceArray1.lazySet(v3 + 1, object1);
        atomicReferenceArray1.lazySet(v3, object0);
        atomicReferenceArray0.lazySet(atomicReferenceArray0.length() - 1, atomicReferenceArray1);
        atomicReferenceArray0.lazySet(v3, b.k);
        atomicLong0.lazySet(v + 2L);
        return true;
    }

    public Object peek() {
        AtomicReferenceArray atomicReferenceArray0 = this.h;
        int v = (int)this.i.get();
        int v1 = this.g;
        int v2 = v & v1;
        Object object0 = atomicReferenceArray0.get(v2);
        if(object0 == b.k) {
            AtomicReferenceArray atomicReferenceArray1 = (AtomicReferenceArray)atomicReferenceArray0.get(v1 + 1);
            atomicReferenceArray0.lazySet(v1 + 1, null);
            this.h = atomicReferenceArray1;
            return atomicReferenceArray1.get(v2);
        }
        return object0;
    }

    @Override  // C7.n
    public Object poll() {
        AtomicReferenceArray atomicReferenceArray0 = this.h;
        AtomicLong atomicLong0 = this.i;
        long v = atomicLong0.get();
        int v1 = this.g;
        int v2 = ((int)v) & v1;
        Object object0 = atomicReferenceArray0.get(v2);
        boolean z = object0 == b.k;
        if(object0 != null && !z) {
            atomicReferenceArray0.lazySet(v2, null);
            atomicLong0.lazySet(v + 1L);
            return object0;
        }
        if(z) {
            AtomicReferenceArray atomicReferenceArray1 = (AtomicReferenceArray)atomicReferenceArray0.get(v1 + 1);
            atomicReferenceArray0.lazySet(v1 + 1, null);
            this.h = atomicReferenceArray1;
            Object object1 = atomicReferenceArray1.get(v2);
            if(object1 != null) {
                atomicReferenceArray1.lazySet(v2, null);
                atomicLong0.lazySet(v + 1L);
            }
            return object1;
        }
        return null;
    }

    public int size() {
        long v2;
        long v1;
        AtomicLong atomicLong0 = this.i;
        for(long v = atomicLong0.get(); true; v = v2) {
            v1 = this.b.get();
            v2 = atomicLong0.get();
            if(v == v2) {
                break;
            }
        }
        return (int)(v1 - v2);
    }
}

