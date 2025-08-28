package com.google.common.hash;

import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.math.b;
import com.google.common.primitives.r;
import com.google.common.primitives.u;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicLongArray;

public final class BloomFilter implements k0, Serializable {
    static class SerialForm implements Serializable {
        final long[] data;
        final Funnel funnel;
        final int numHashFunctions;
        private static final long serialVersionUID = 1L;
        final Strategy strategy;

        public SerialForm(BloomFilter bloomFilter0) {
            super();
            this.data = k.toPlainArray(bloomFilter0.bits.a);
            this.numHashFunctions = bloomFilter0.numHashFunctions;
            this.funnel = bloomFilter0.funnel;
            this.strategy = bloomFilter0.strategy;
        }

        public Object readResolve() {
            return new BloomFilter(new k(this.data), this.numHashFunctions, this.funnel, this.strategy, null);
        }
    }

    interface Strategy extends Serializable {
        boolean mightContain(Object arg1, Funnel arg2, int arg3, k arg4);

        int ordinal();

        boolean put(Object arg1, Funnel arg2, int arg3, k arg4);
    }

    private final k bits;
    private final Funnel funnel;
    private final int numHashFunctions;
    private final Strategy strategy;

    private BloomFilter(k k0, int v, Funnel funnel0, Strategy bloomFilter$Strategy0) {
        super();
        boolean z = false;
        j0.checkArgument(v > 0, "numHashFunctions (%s) must be > 0", v);
        if(v <= 0xFF) {
            z = true;
        }
        j0.checkArgument(z, "numHashFunctions (%s) must be <= 255", v);
        this.bits = (k)j0.checkNotNull(k0);
        this.numHashFunctions = v;
        this.funnel = (Funnel)j0.checkNotNull(funnel0);
        this.strategy = (Strategy)j0.checkNotNull(bloomFilter$Strategy0);
    }

    public BloomFilter(k k0, int v, Funnel funnel0, Strategy bloomFilter$Strategy0, j j0) {
        this(k0, v, funnel0, bloomFilter$Strategy0);
    }

    @Override  // com.google.common.base.k0
    @Deprecated
    public boolean apply(Object object0) {
        return this.mightContain(object0);
    }

    public long approximateElementCount() {
        long v = this.bits.a();
        return b.roundToLong(-Math.log1p(-(((double)this.bits.b.sum()) / ((double)v))) * ((double)v) / ((double)this.numHashFunctions), RoundingMode.HALF_UP);
    }

    public long bitSize() {
        return this.bits.a();
    }

    public BloomFilter copy() {
        return new BloomFilter(new k(k.toPlainArray(this.bits.a)), this.numHashFunctions, this.funnel, this.strategy);
    }

    public static BloomFilter create(Funnel funnel0, int v) {
        return BloomFilter.create(funnel0, ((long)v));
    }

    public static BloomFilter create(Funnel funnel0, int v, double f) {
        return BloomFilter.create(funnel0, ((long)v), f);
    }

    public static BloomFilter create(Funnel funnel0, long v) {
        return BloomFilter.create(funnel0, v, 0.03);
    }

    public static BloomFilter create(Funnel funnel0, long v, double f) {
        return BloomFilter.create(funnel0, v, f, BloomFilterStrategies.MURMUR128_MITZ_64);
    }

    public static BloomFilter create(Funnel funnel0, long v, double f, Strategy bloomFilter$Strategy0) {
        long v2;
        j0.checkNotNull(funnel0);
        int v1 = Long.compare(v, 0L);
        boolean z = false;
        j0.checkArgument(v1 >= 0, "Expected insertions (%s) must be >= 0", v);
        j0.checkArgument(f > 0.0, "False positive probability (%s) must be > 0.0", f);
        if(f < 1.0) {
            z = true;
        }
        j0.checkArgument(z, "False positive probability (%s) must be < 1.0", f);
        j0.checkNotNull(bloomFilter$Strategy0);
        if(v1 == 0) {
            v = 1L;
        }
        try {
            v2 = BloomFilter.optimalNumOfBits(v, f);
            return new BloomFilter(new k(v2), BloomFilter.optimalNumOfHashFunctions(v, v2), funnel0, bloomFilter$Strategy0);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            throw new IllegalArgumentException("Could not create BloomFilter of " + v2 + " bits", illegalArgumentException0);
        }
    }

    // 去混淆评级： 中等(50)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 == this ? true : object0 instanceof BloomFilter && (this.numHashFunctions == ((BloomFilter)object0).numHashFunctions && this.funnel.equals(((BloomFilter)object0).funnel) && this.bits.equals(((BloomFilter)object0).bits) && this.strategy.equals(((BloomFilter)object0).strategy));
    }

    public double expectedFpp() {
        return Math.pow(((double)this.bits.b.sum()) / ((double)this.bitSize()), this.numHashFunctions);
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.numHashFunctions, this.funnel, this.strategy, this.bits});
    }

    public boolean isCompatible(BloomFilter bloomFilter0) {
        j0.checkNotNull(bloomFilter0);
        return this != bloomFilter0 && this.numHashFunctions == bloomFilter0.numHashFunctions && this.bitSize() == bloomFilter0.bitSize() && this.strategy.equals(bloomFilter0.strategy) && this.funnel.equals(bloomFilter0.funnel);
    }

    public boolean mightContain(Object object0) {
        return this.strategy.mightContain(object0, this.funnel, this.numHashFunctions, this.bits);
    }

    public static long optimalNumOfBits(long v, double f) {
        if(f == 0.0) {
            f = 4.900000E-324;
        }
        return (long)(Math.log(f) * ((double)(-v)) / 0.480453);
    }

    public static int optimalNumOfHashFunctions(long v, long v1) {
        return Math.max(1, ((int)Math.round(0.693147 * (((double)v1) / ((double)v)))));
    }

    public boolean put(Object object0) {
        return this.strategy.put(object0, this.funnel, this.numHashFunctions, this.bits);
    }

    public void putAll(BloomFilter bloomFilter0) {
        j0.checkNotNull(bloomFilter0);
        boolean z = true;
        j0.checkArgument(this != bloomFilter0, "Cannot combine a BloomFilter with itself.");
        j0.checkArgument(this.numHashFunctions == bloomFilter0.numHashFunctions, "BloomFilters must have the same number of hash functions (%s != %s)", this.numHashFunctions, bloomFilter0.numHashFunctions);
        j0.checkArgument(this.bitSize() == bloomFilter0.bitSize(), "BloomFilters must have the same size underlying bit arrays (%s != %s)", this.bitSize(), bloomFilter0.bitSize());
        j0.checkArgument(this.strategy.equals(bloomFilter0.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, bloomFilter0.strategy);
        j0.checkArgument(this.funnel.equals(bloomFilter0.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, bloomFilter0.funnel);
        k k0 = this.bits;
        k k1 = bloomFilter0.bits;
        AtomicLongArray atomicLongArray0 = k0.a;
        if(atomicLongArray0.length() != k1.a.length()) {
            z = false;
        }
        int v1 = atomicLongArray0.length();
        AtomicLongArray atomicLongArray1 = k1.a;
        j0.checkArgument(z, "BitArrays must be of equal length (%s != %s)", v1, atomicLongArray1.length());
        for(int v = 0; v < atomicLongArray0.length(); ++v) {
            k0.c(v, atomicLongArray1.get(v));
        }
    }

    public static BloomFilter readFrom(InputStream inputStream0, Funnel funnel0) {
        int v3;
        int v2;
        int v1;
        DataInputStream dataInputStream0;
        j0.checkNotNull(inputStream0, "InputStream");
        j0.checkNotNull(funnel0, "Funnel");
        int v = -1;
        try {
            dataInputStream0 = new DataInputStream(inputStream0);
            v1 = dataInputStream0.readByte();
        }
        catch(RuntimeException runtimeException0) {
            v2 = -1;
            v3 = -1;
            throw new IOException("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: " + v + " numHashFunctions: " + v3 + " dataLength: " + v2, runtimeException0);
        }
        try {
            v3 = u.toInt(dataInputStream0.readByte());
        }
        catch(RuntimeException runtimeException0) {
            v3 = -1;
            v = v1;
            v2 = -1;
            throw new IOException("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: " + v + " numHashFunctions: " + v3 + " dataLength: " + v2, runtimeException0);
        }
        try {
            v = dataInputStream0.readInt();
            BloomFilterStrategies bloomFilterStrategies0 = BloomFilterStrategies.values()[v1];
            k k0 = new k(com.google.common.math.k.checkedMultiply(v, 0x40L));
            for(int v4 = 0; v4 < v; ++v4) {
                k0.c(v4, dataInputStream0.readLong());
            }
            return new BloomFilter(k0, v3, funnel0, bloomFilterStrategies0);
        }
        catch(RuntimeException runtimeException0) {
            int v5 = v;
            v = v1;
            v2 = v5;
        }
        throw new IOException("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: " + v + " numHashFunctions: " + v3 + " dataLength: " + v2, runtimeException0);
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    public void writeTo(OutputStream outputStream0) {
        DataOutputStream dataOutputStream0 = new DataOutputStream(outputStream0);
        dataOutputStream0.writeByte(r.checkedCast(this.strategy.ordinal()));
        dataOutputStream0.writeByte(u.checkedCast(this.numHashFunctions));
        dataOutputStream0.writeInt(this.bits.a.length());
        for(int v = 0; v < this.bits.a.length(); ++v) {
            dataOutputStream0.writeLong(this.bits.a.get(v));
        }
    }
}

