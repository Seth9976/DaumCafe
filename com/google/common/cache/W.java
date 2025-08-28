package com.google.common.cache;

import com.google.common.base.c0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.math.k;

public final class w {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public w(long v, long v1, long v2, long v3, long v4, long v5) {
        super();
        boolean z = false;
        j0.checkArgument(Long.compare(v, 0L) >= 0);
        j0.checkArgument(v1 >= 0L);
        j0.checkArgument(v2 >= 0L);
        j0.checkArgument(v3 >= 0L);
        j0.checkArgument(v4 >= 0L);
        if(v5 >= 0L) {
            z = true;
        }
        j0.checkArgument(z);
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = v5;
    }

    public double averageLoadPenalty() {
        long v = k.saturatedAdd(this.c, this.d);
        return v == 0L ? 0.0 : ((double)this.e) / ((double)v);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof w && this.a == ((w)object0).a && this.b == ((w)object0).b && this.c == ((w)object0).c && this.d == ((w)object0).d && this.e == ((w)object0).e && this.f == ((w)object0).f;
    }

    public long evictionCount() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public long hitCount() {
        return this.a;
    }

    public double hitRate() {
        long v = this.requestCount();
        return v == 0L ? 1.0 : ((double)this.a) / ((double)v);
    }

    public long loadCount() {
        return k.saturatedAdd(this.c, this.d);
    }

    public long loadExceptionCount() {
        return this.d;
    }

    public double loadExceptionRate() {
        long v = k.saturatedAdd(this.c, this.d);
        return v == 0L ? 0.0 : ((double)this.d) / ((double)v);
    }

    public long loadSuccessCount() {
        return this.c;
    }

    public w minus(w w0) {
        return new w(Math.max(0L, k.saturatedSubtract(this.a, w0.a)), Math.max(0L, k.saturatedSubtract(this.b, w0.b)), Math.max(0L, k.saturatedSubtract(this.c, w0.c)), Math.max(0L, k.saturatedSubtract(this.d, w0.d)), Math.max(0L, k.saturatedSubtract(this.e, w0.e)), Math.max(0L, k.saturatedSubtract(this.f, w0.f)));
    }

    public long missCount() {
        return this.b;
    }

    public double missRate() {
        long v = this.requestCount();
        return v == 0L ? 0.0 : ((double)this.b) / ((double)v);
    }

    public w plus(w w0) {
        return new w(k.saturatedAdd(this.a, w0.a), k.saturatedAdd(this.b, w0.b), k.saturatedAdd(this.c, w0.c), k.saturatedAdd(this.d, w0.d), k.saturatedAdd(this.e, w0.e), k.saturatedAdd(this.f, w0.f));
    }

    public long requestCount() {
        return k.saturatedAdd(this.a, this.b);
    }

    @Override
    public String toString() {
        return c0.toStringHelper(this).add("hitCount", this.a).add("missCount", this.b).add("loadSuccessCount", this.c).add("loadExceptionCount", this.d).add("totalLoadTime", this.e).add("evictionCount", this.f).toString();
    }

    public long totalLoadTime() {
        return this.e;
    }
}

