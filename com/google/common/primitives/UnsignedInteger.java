package com.google.common.primitives;

import com.google.common.base.j0;
import java.math.BigInteger;

public final class UnsignedInteger extends Number implements Comparable {
    public static final UnsignedInteger MAX_VALUE;
    public static final UnsignedInteger ONE;
    public static final UnsignedInteger ZERO;
    private final int value;

    static {
        UnsignedInteger.ZERO = UnsignedInteger.fromIntBits(0);
        UnsignedInteger.ONE = UnsignedInteger.fromIntBits(1);
        UnsignedInteger.MAX_VALUE = UnsignedInteger.fromIntBits(-1);
    }

    private UnsignedInteger(int v) {
        super();
        this.value = v;
    }

    public BigInteger bigIntegerValue() {
        return BigInteger.valueOf(this.longValue());
    }

    public int compareTo(UnsignedInteger unsignedInteger0) {
        j0.checkNotNull(unsignedInteger0);
        return v.compare(this.value, unsignedInteger0.value);
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((UnsignedInteger)object0));
    }

    public UnsignedInteger dividedBy(UnsignedInteger unsignedInteger0) {
        int v = ((UnsignedInteger)j0.checkNotNull(unsignedInteger0)).value;
        return UnsignedInteger.fromIntBits(v.divide(this.value, v));
    }

    @Override
    public double doubleValue() {
        return (double)this.longValue();
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof UnsignedInteger && this.value == ((UnsignedInteger)object0).value;
    }

    @Override
    public float floatValue() {
        return (float)this.longValue();
    }

    public static UnsignedInteger fromIntBits(int v) {
        return new UnsignedInteger(v);
    }

    @Override
    public int hashCode() {
        return this.value;
    }

    @Override
    public int intValue() {
        return this.value;
    }

    @Override
    public long longValue() {
        return ((long)this.value) & 0xFFFFFFFFL;
    }

    public UnsignedInteger minus(UnsignedInteger unsignedInteger0) {
        int v = ((UnsignedInteger)j0.checkNotNull(unsignedInteger0)).value;
        return UnsignedInteger.fromIntBits(this.value - v);
    }

    public UnsignedInteger mod(UnsignedInteger unsignedInteger0) {
        int v = ((UnsignedInteger)j0.checkNotNull(unsignedInteger0)).value;
        return UnsignedInteger.fromIntBits(v.remainder(this.value, v));
    }

    public UnsignedInteger plus(UnsignedInteger unsignedInteger0) {
        int v = ((UnsignedInteger)j0.checkNotNull(unsignedInteger0)).value;
        return UnsignedInteger.fromIntBits(this.value + v);
    }

    public UnsignedInteger times(UnsignedInteger unsignedInteger0) {
        int v = ((UnsignedInteger)j0.checkNotNull(unsignedInteger0)).value;
        return UnsignedInteger.fromIntBits(this.value * v);
    }

    @Override
    public String toString() {
        return this.toString(10);
    }

    public String toString(int v) {
        return v.toString(this.value, v);
    }

    public static UnsignedInteger valueOf(long v) {
        j0.checkArgument((0xFFFFFFFFL & v) == v, "value (%s) is outside the range for an unsigned integer value", v);
        return UnsignedInteger.fromIntBits(((int)v));
    }

    public static UnsignedInteger valueOf(String s) {
        return UnsignedInteger.valueOf(s, 10);
    }

    public static UnsignedInteger valueOf(String s, int v) {
        return UnsignedInteger.fromIntBits(v.parseUnsignedInt(s, v));
    }

    public static UnsignedInteger valueOf(BigInteger bigInteger0) {
        j0.checkNotNull(bigInteger0);
        j0.checkArgument(bigInteger0.signum() >= 0 && bigInteger0.bitLength() <= 0x20, "value (%s) is outside the range for an unsigned integer value", bigInteger0);
        return UnsignedInteger.fromIntBits(bigInteger0.intValue());
    }
}

