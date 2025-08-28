package com.google.common.collect;

import com.google.common.primitives.a;
import com.google.common.primitives.l;
import com.google.common.primitives.n;
import java.util.Comparator;

public final class v0 extends x0 {
    public static x0 a(int v) {
        if(v < 0) {
            return x0.b;
        }
        return v > 0 ? x0.c : x0.a;
    }

    @Override  // com.google.common.collect.x0
    public x0 compare(double f, double f1) {
        return v0.a(Double.compare(f, f1));
    }

    @Override  // com.google.common.collect.x0
    public x0 compare(float f, float f1) {
        return v0.a(Float.compare(f, f1));
    }

    @Override  // com.google.common.collect.x0
    public x0 compare(int v, int v1) {
        return v0.a(l.compare(v, v1));
    }

    @Override  // com.google.common.collect.x0
    public x0 compare(long v, long v1) {
        return v0.a(n.compare(v, v1));
    }

    @Override  // com.google.common.collect.x0
    public x0 compare(Comparable comparable0, Comparable comparable1) {
        return v0.a(comparable0.compareTo(comparable1));
    }

    @Override  // com.google.common.collect.x0
    public x0 compare(Object object0, Object object1, Comparator comparator0) {
        return v0.a(comparator0.compare(object0, object1));
    }

    @Override  // com.google.common.collect.x0
    public x0 compareFalseFirst(boolean z, boolean z1) {
        return v0.a(a.compare(z, z1));
    }

    @Override  // com.google.common.collect.x0
    public x0 compareTrueFirst(boolean z, boolean z1) {
        return v0.a(a.compare(z1, z));
    }

    @Override  // com.google.common.collect.x0
    public int result() {
        return 0;
    }
}

