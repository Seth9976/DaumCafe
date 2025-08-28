package com.google.common.math;

import com.google.common.base.c0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.primitives.d;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import kotlin.jvm.internal.z;

public final class Stats implements Serializable {
    static final int BYTES = 40;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private static final long serialVersionUID;
    private final double sumOfSquaresOfDeltas;

    public Stats(long v, double f, double f1, double f2, double f3) {
        super();
        this.count = v;
        this.mean = f;
        this.sumOfSquaresOfDeltas = f1;
        this.min = f2;
        this.max = f3;
    }

    public long count() {
        return this.count;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == null) {
            return false;
        }
        Class class0 = object0.getClass();
        return Stats.class == class0 ? this.count == ((Stats)object0).count && Double.doubleToLongBits(this.mean) == Double.doubleToLongBits(((Stats)object0).mean) && Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == Double.doubleToLongBits(((Stats)object0).sumOfSquaresOfDeltas) && Double.doubleToLongBits(this.min) == Double.doubleToLongBits(((Stats)object0).min) && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(((Stats)object0).max) : false;
    }

    public static Stats fromByteArray(byte[] arr_b) {
        j0.checkNotNull(arr_b);
        j0.checkArgument(arr_b.length == 40, "Expected Stats.BYTES = %s remaining , got %s", 40, arr_b.length);
        return Stats.readFrom(ByteBuffer.wrap(arr_b).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.count, this.mean, this.sumOfSquaresOfDeltas, this.min, this.max});
    }

    public double max() {
        j0.checkState(this.count != 0L);
        return this.max;
    }

    public double mean() {
        j0.checkState(this.count != 0L);
        return this.mean;
    }

    public static double meanOf(Iterable iterable0) {
        return Stats.meanOf(iterable0.iterator());
    }

    public static double meanOf(Iterator iterator0) {
        j0.checkArgument(iterator0.hasNext());
        Object object0 = iterator0.next();
        double f = ((Number)object0).doubleValue();
        long v = 1L;
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            double f1 = ((Number)object1).doubleValue();
            ++v;
            f = d.isFinite(f1) && d.isFinite(f) ? (f1 - f) / ((double)v) + f : l.a(f, f1);
        }
        return f;
    }

    public static double meanOf(double[] arr_f) {
        j0.checkArgument(arr_f.length > 0);
        double f = arr_f[0];
        for(int v = 1; v < arr_f.length; ++v) {
            double f1 = arr_f[v];
            f = !d.isFinite(f1) || !d.isFinite(f) ? l.a(f, f1) : (f1 - f) / ((double)(v + 1)) + f;
        }
        return f;
    }

    public static double meanOf(int[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        double f = (double)arr_v[0];
        for(int v = 1; v < arr_v.length; ++v) {
            double f1 = (double)arr_v[v];
            f = !d.isFinite(f1) || !d.isFinite(f) ? l.a(f, f1) : (f1 - f) / ((double)(v + 1)) + f;
        }
        return f;
    }

    public static double meanOf(long[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        double f = (double)arr_v[0];
        for(int v = 1; v < arr_v.length; ++v) {
            double f1 = (double)arr_v[v];
            f = !d.isFinite(f1) || !d.isFinite(f) ? l.a(f, f1) : (f1 - f) / ((double)(v + 1)) + f;
        }
        return f;
    }

    public double min() {
        j0.checkState(this.count != 0L);
        return this.min;
    }

    public static Stats of(Iterable iterable0) {
        l l0 = new l();
        l0.addAll(iterable0);
        return l0.snapshot();
    }

    public static Stats of(Iterator iterator0) {
        l l0 = new l();
        l0.addAll(iterator0);
        return l0.snapshot();
    }

    public static Stats of(double[] arr_f) {
        l l0 = new l();
        l0.addAll(arr_f);
        return l0.snapshot();
    }

    public static Stats of(int[] arr_v) {
        l l0 = new l();
        l0.addAll(arr_v);
        return l0.snapshot();
    }

    public static Stats of(long[] arr_v) {
        l l0 = new l();
        l0.addAll(arr_v);
        return l0.snapshot();
    }

    public double populationStandardDeviation() {
        return Math.sqrt(this.populationVariance());
    }

    public double populationVariance() {
        j0.checkState(this.count > 0L);
        if(Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return NaN;
        }
        return this.count == 1L ? 0.0 : z.q(this.sumOfSquaresOfDeltas) / ((double)this.count());
    }

    public static Stats readFrom(ByteBuffer byteBuffer0) {
        j0.checkNotNull(byteBuffer0);
        j0.checkArgument(byteBuffer0.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, byteBuffer0.remaining());
        return new Stats(byteBuffer0.getLong(), byteBuffer0.getDouble(), byteBuffer0.getDouble(), byteBuffer0.getDouble(), byteBuffer0.getDouble());
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(this.sampleVariance());
    }

    public double sampleVariance() {
        j0.checkState(this.count > 1L);
        return Double.isNaN(this.sumOfSquaresOfDeltas) ? NaN : z.q(this.sumOfSquaresOfDeltas) / ((double)(this.count - 1L));
    }

    public double sum() {
        return this.mean * ((double)this.count);
    }

    public double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        this.writeTo(byteBuffer0);
        return byteBuffer0.array();
    }

    @Override
    public String toString() {
        return Long.compare(this.count(), 0L) <= 0 ? c0.toStringHelper(this).add("count", this.count).toString() : c0.toStringHelper(this).add("count", this.count).add("mean", this.mean).add("populationStandardDeviation", this.populationStandardDeviation()).add("min", this.min).add("max", this.max).toString();
    }

    public void writeTo(ByteBuffer byteBuffer0) {
        j0.checkNotNull(byteBuffer0);
        j0.checkArgument(byteBuffer0.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, byteBuffer0.remaining());
        byteBuffer0.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
    }
}

