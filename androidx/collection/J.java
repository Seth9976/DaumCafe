package androidx.collection;

import A.d;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public Object[] a;
    public int b;
    public int c;
    public int d;

    public j() {
        this(0, 1, null);
    }

    public j(int v) {
        super();
        if(v < 1) {
            d.throwIllegalArgumentException("capacity must be >= 1");
        }
        if(v > 0x40000000) {
            d.throwIllegalArgumentException("capacity must be <= 2^30");
        }
        if(Integer.bitCount(v) != 1) {
            v = Integer.highestOneBit(v - 1) << 1;
        }
        this.d = v - 1;
        this.a = new Object[v];
    }

    public j(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 8;
        }
        this(v);
    }

    public final void a() {
        Object[] arr_object = this.a;
        int v = this.b;
        int v1 = arr_object.length - v;
        int v2 = arr_object.length << 1;
        if(v2 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        Object[] arr_object1 = new Object[v2];
        G.copyInto(arr_object, arr_object1, 0, v, arr_object.length);
        G.copyInto(this.a, arr_object1, v1, 0, this.b);
        this.a = arr_object1;
        this.b = 0;
        this.c = arr_object.length;
        this.d = v2 - 1;
    }

    public final void addFirst(Object object0) {
        int v = this.b - 1 & this.d;
        this.b = v;
        this.a[v] = object0;
        if(v == this.c) {
            this.a();
        }
    }

    public final void addLast(Object object0) {
        int v = this.c;
        this.a[v] = object0;
        int v1 = this.d & v + 1;
        this.c = v1;
        if(v1 == this.b) {
            this.a();
        }
    }

    public final void clear() {
        this.removeFromStart(this.size());
    }

    public final Object get(int v) {
        if(v < 0 || v >= this.size()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        Object object0 = this.a[this.d & this.b + v];
        A.checkNotNull(object0);
        return object0;
    }

    public final Object getFirst() {
        int v = this.b;
        if(v == this.c) {
            throw new ArrayIndexOutOfBoundsException();
        }
        Object object0 = this.a[v];
        A.checkNotNull(object0);
        return object0;
    }

    public final Object getLast() {
        int v = this.c;
        if(this.b == v) {
            throw new ArrayIndexOutOfBoundsException();
        }
        Object object0 = this.a[v - 1 & this.d];
        A.checkNotNull(object0);
        return object0;
    }

    public final boolean isEmpty() {
        return this.b == this.c;
    }

    public final Object popFirst() {
        int v = this.b;
        if(v == this.c) {
            throw new ArrayIndexOutOfBoundsException();
        }
        Object[] arr_object = this.a;
        Object object0 = arr_object[v];
        arr_object[v] = null;
        this.b = v + 1 & this.d;
        return object0;
    }

    public final Object popLast() {
        int v = this.c;
        if(this.b == v) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int v1 = this.d & v - 1;
        Object[] arr_object = this.a;
        Object object0 = arr_object[v1];
        arr_object[v1] = null;
        this.c = v1;
        return object0;
    }

    public final void removeFromEnd(int v) {
        if(v <= 0) {
            return;
        }
        if(v > this.size()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int v1 = this.c;
        int v2 = v >= v1 ? 0 : v1 - v;
        for(int v3 = v2; v3 < v1; ++v3) {
            this.a[v3] = null;
        }
        int v4 = this.c - v2;
        int v5 = v - v4;
        this.c -= v4;
        if(v5 > 0) {
            int v6 = this.a.length;
            this.c = v6;
            int v7 = v6 - v5;
            for(int v8 = v7; v8 < v6; ++v8) {
                this.a[v8] = null;
            }
            this.c = v7;
        }
    }

    public final void removeFromStart(int v) {
        if(v <= 0) {
            return;
        }
        if(v > this.size()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int v1 = this.a.length;
        int v2 = this.b;
        if(v < v1 - v2) {
            v1 = v2 + v;
        }
        while(v2 < v1) {
            this.a[v2] = null;
            ++v2;
        }
        int v3 = v1 - this.b;
        int v4 = v - v3;
        this.b = this.d & this.b + v3;
        if(v4 > 0) {
            for(int v5 = 0; v5 < v4; ++v5) {
                this.a[v5] = null;
            }
            this.b = v4;
        }
    }

    public final int size() {
        return this.c - this.b & this.d;
    }
}

