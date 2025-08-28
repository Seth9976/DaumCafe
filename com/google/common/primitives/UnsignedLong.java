package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.math.BigInteger;

public final class UnsignedLong extends Number implements Serializable, Comparable {
    public static final UnsignedLong MAX_VALUE = null;
    public static final UnsignedLong ONE = null;
    private static final long UNSIGNED_MASK = 0x7FFFFFFFFFFFFFFFL;
    public static final UnsignedLong ZERO;
    private final long value;

    static {
        UnsignedLong.ZERO = new UnsignedLong(0L);
        UnsignedLong.ONE = new UnsignedLong(1L);
        UnsignedLong.MAX_VALUE = new UnsignedLong(-1L);
    }

    private UnsignedLong(long v) {
        super();
        this.value = v;
    }

    public BigInteger bigIntegerValue() {
        BigInteger bigInteger0 = BigInteger.valueOf(this.value & 0x7FFFFFFFFFFFFFFFL);
        return this.value >= 0L ? bigInteger0 : bigInteger0.setBit(0x3F);
    }

    public int compareTo(UnsignedLong unsignedLong0) {
        j0.checkNotNull(unsignedLong0);
        return x.compare(this.value, unsignedLong0.value);
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((UnsignedLong)object0));
    }

    public UnsignedLong dividedBy(UnsignedLong unsignedLong0) {
        long v = ((UnsignedLong)j0.checkNotNull(unsignedLong0)).value;
        return UnsignedLong.fromLongBits(x.divide(this.value, v));
    }

    @Override
    public double doubleValue() {
        return this.value < 0L ? ((double)(this.value & 1L | this.value >>> 1)) * 2.0 : ((double)this.value);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof UnsignedLong && this.value == ((UnsignedLong)object0).value;
    }

    @Override
    public float floatValue() {
        return this.value < 0L ? ((float)(this.value & 1L | this.value >>> 1)) * 2.0f : ((float)this.value);
    }

    public static UnsignedLong fromLongBits(long v) {
        return new UnsignedLong(v);
    }

    @Override
    public int hashCode() {
        return n.hashCode(this.value);
    }

    @Override
    public int intValue() {
        return (int)this.value;
    }

    @Override
    public long longValue() {
        return this.value;
    }

    public UnsignedLong minus(UnsignedLong unsignedLong0) {
        long v = ((UnsignedLong)j0.checkNotNull(unsignedLong0)).value;
        return UnsignedLong.fromLongBits(this.value - v);
    }

    public UnsignedLong mod(UnsignedLong unsignedLong0) {
        long v = ((UnsignedLong)j0.checkNotNull(unsignedLong0)).value;
        return UnsignedLong.fromLongBits(x.remainder(this.value, v));
    }

    public UnsignedLong plus(UnsignedLong unsignedLong0) {
        long v = ((UnsignedLong)j0.checkNotNull(unsignedLong0)).value;
        return UnsignedLong.fromLongBits(this.value + v);
    }

    public UnsignedLong times(UnsignedLong unsignedLong0) {
        long v = ((UnsignedLong)j0.checkNotNull(unsignedLong0)).value;
        return UnsignedLong.fromLongBits(this.value * v);
    }

    @Override
    public String toString() {
        return x.toString(this.value);
    }

    public String toString(int v) {
        return x.toString(this.value, v);
    }

    public static UnsignedLong valueOf(long v) {
        j0.checkArgument(v >= 0L, "value (%s) is outside the range for an unsigned long value", v);
        return UnsignedLong.fromLongBits(v);
    }

    public static UnsignedLong valueOf(String s) {
        return UnsignedLong.valueOf(s, 10);
    }

    public static UnsignedLong valueOf(String s, int v) {
        return UnsignedLong.fromLongBits(x.parseUnsignedLong(s, v));
    }

    public static UnsignedLong valueOf(BigInteger bigInteger0) {
        j0.checkNotNull(bigInteger0);
        j0.checkArgument(bigInteger0.signum() >= 0 && bigInteger0.bitLength() <= 0x40, "value (%s) is outside the range for an unsigned long value", bigInteger0);
        return UnsignedLong.fromLongBits(bigInteger0.longValue());
    }
}

