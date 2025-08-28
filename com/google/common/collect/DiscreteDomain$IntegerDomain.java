package com.google.common.collect;

import com.google.common.primitives.l;
import java.io.Serializable;

final class DiscreteDomain.IntegerDomain extends J0 implements Serializable {
    private static final DiscreteDomain.IntegerDomain INSTANCE;
    private static final long serialVersionUID;

    static {
        DiscreteDomain.IntegerDomain.INSTANCE = new DiscreteDomain.IntegerDomain();
    }

    public DiscreteDomain.IntegerDomain() {
        super(true);
    }

    public static DiscreteDomain.IntegerDomain access$000() {
        return DiscreteDomain.IntegerDomain.INSTANCE;
    }

    @Override  // com.google.common.collect.J0
    public long distance(Comparable comparable0, Comparable comparable1) {
        return this.distance(((Integer)comparable0), ((Integer)comparable1));
    }

    public long distance(Integer integer0, Integer integer1) {
        return ((long)(((int)integer1))) - ((long)(((int)integer0)));
    }

    @Override  // com.google.common.collect.J0
    public Comparable maxValue() {
        return this.maxValue();
    }

    public Integer maxValue() {
        return 0x7FFFFFFF;
    }

    @Override  // com.google.common.collect.J0
    public Comparable minValue() {
        return this.minValue();
    }

    public Integer minValue() {
        return 0x80000000;
    }

    @Override  // com.google.common.collect.J0
    public Comparable next(Comparable comparable0) {
        return this.next(((Integer)comparable0));
    }

    public Integer next(Integer integer0) {
        int v = (int)integer0;
        return v == 0x7FFFFFFF ? null : ((int)(v + 1));
    }

    @Override  // com.google.common.collect.J0
    public Comparable offset(Comparable comparable0, long v) {
        return this.offset(((Integer)comparable0), v);
    }

    public Integer offset(Integer integer0, long v) {
        V6.g(v);
        return l.checkedCast(integer0.longValue() + v);
    }

    @Override  // com.google.common.collect.J0
    public Comparable previous(Comparable comparable0) {
        return this.previous(((Integer)comparable0));
    }

    public Integer previous(Integer integer0) {
        int v = (int)integer0;
        return v == 0x80000000 ? null : ((int)(v - 1));
    }

    private Object readResolve() {
        return DiscreteDomain.IntegerDomain.INSTANCE;
    }

    @Override
    public String toString() {
        return "DiscreteDomain.integers()";
    }
}

