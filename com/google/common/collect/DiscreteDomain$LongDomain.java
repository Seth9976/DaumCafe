package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;

final class DiscreteDomain.LongDomain extends J0 implements Serializable {
    private static final DiscreteDomain.LongDomain INSTANCE;
    private static final long serialVersionUID;

    static {
        DiscreteDomain.LongDomain.INSTANCE = new DiscreteDomain.LongDomain();
    }

    public DiscreteDomain.LongDomain() {
        super(true);
    }

    public static DiscreteDomain.LongDomain access$200() {
        return DiscreteDomain.LongDomain.INSTANCE;
    }

    @Override  // com.google.common.collect.J0
    public long distance(Comparable comparable0, Comparable comparable1) {
        return this.distance(((Long)comparable0), ((Long)comparable1));
    }

    public long distance(Long long0, Long long1) {
        long v = ((long)long1) - ((long)long0);
        if(Long.compare(((long)long1), ((long)long0)) > 0 && v < 0L) {
            return 0x7FFFFFFFFFFFFFFFL;
        }
        return ((long)long1) >= ((long)long0) || v <= 0L ? v : 0x8000000000000000L;
    }

    @Override  // com.google.common.collect.J0
    public Comparable maxValue() {
        return this.maxValue();
    }

    public Long maxValue() {
        return 0x7FFFFFFFFFFFFFFFL;
    }

    @Override  // com.google.common.collect.J0
    public Comparable minValue() {
        return this.minValue();
    }

    public Long minValue() {
        return 0x8000000000000000L;
    }

    @Override  // com.google.common.collect.J0
    public Comparable next(Comparable comparable0) {
        return this.next(((Long)comparable0));
    }

    public Long next(Long long0) {
        long v = (long)long0;
        return v == 0x7FFFFFFFFFFFFFFFL ? null : ((long)(v + 1L));
    }

    @Override  // com.google.common.collect.J0
    public Comparable offset(Comparable comparable0, long v) {
        return this.offset(((Long)comparable0), v);
    }

    public Long offset(Long long0, long v) {
        V6.g(v);
        long v1 = ((long)long0) + v;
        if(v1 < 0L) {
            j0.checkArgument(((long)long0) < 0L, "overflow");
        }
        return v1;
    }

    @Override  // com.google.common.collect.J0
    public Comparable previous(Comparable comparable0) {
        return this.previous(((Long)comparable0));
    }

    public Long previous(Long long0) {
        long v = (long)long0;
        return v == 0x8000000000000000L ? null : ((long)(v - 1L));
    }

    private Object readResolve() {
        return DiscreteDomain.LongDomain.INSTANCE;
    }

    @Override
    public String toString() {
        return "DiscreteDomain.longs()";
    }
}

