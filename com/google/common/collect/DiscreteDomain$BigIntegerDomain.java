package com.google.common.collect;

import java.io.Serializable;
import java.math.BigInteger;

final class DiscreteDomain.BigIntegerDomain extends J0 implements Serializable {
    private static final DiscreteDomain.BigIntegerDomain INSTANCE;
    private static final BigInteger MAX_LONG;
    private static final BigInteger MIN_LONG;
    private static final long serialVersionUID;

    static {
        DiscreteDomain.BigIntegerDomain.INSTANCE = new DiscreteDomain.BigIntegerDomain();
        DiscreteDomain.BigIntegerDomain.MIN_LONG = BigInteger.valueOf(0x8000000000000000L);
        DiscreteDomain.BigIntegerDomain.MAX_LONG = BigInteger.valueOf(0x7FFFFFFFFFFFFFFFL);
    }

    public DiscreteDomain.BigIntegerDomain() {
        super(true);
    }

    public static DiscreteDomain.BigIntegerDomain access$300() {
        return DiscreteDomain.BigIntegerDomain.INSTANCE;
    }

    @Override  // com.google.common.collect.J0
    public long distance(Comparable comparable0, Comparable comparable1) {
        return this.distance(((BigInteger)comparable0), ((BigInteger)comparable1));
    }

    public long distance(BigInteger bigInteger0, BigInteger bigInteger1) {
        return bigInteger1.subtract(bigInteger0).max(DiscreteDomain.BigIntegerDomain.MIN_LONG).min(DiscreteDomain.BigIntegerDomain.MAX_LONG).longValue();
    }

    @Override  // com.google.common.collect.J0
    public Comparable next(Comparable comparable0) {
        return this.next(((BigInteger)comparable0));
    }

    public BigInteger next(BigInteger bigInteger0) {
        return bigInteger0.add(BigInteger.ONE);
    }

    @Override  // com.google.common.collect.J0
    public Comparable offset(Comparable comparable0, long v) {
        return this.offset(((BigInteger)comparable0), v);
    }

    public BigInteger offset(BigInteger bigInteger0, long v) {
        V6.g(v);
        return bigInteger0.add(BigInteger.valueOf(v));
    }

    @Override  // com.google.common.collect.J0
    public Comparable previous(Comparable comparable0) {
        return this.previous(((BigInteger)comparable0));
    }

    public BigInteger previous(BigInteger bigInteger0) {
        return bigInteger0.subtract(BigInteger.ONE);
    }

    private Object readResolve() {
        return DiscreteDomain.BigIntegerDomain.INSTANCE;
    }

    @Override
    public String toString() {
        return "DiscreteDomain.bigIntegers()";
    }
}

