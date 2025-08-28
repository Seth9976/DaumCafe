package com.google.common.math;

import com.google.common.base.c0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class PairedStats implements Serializable {
    private static final int BYTES = 88;
    private static final long serialVersionUID;
    private final double sumOfProductsOfDeltas;
    private final Stats xStats;
    private final Stats yStats;

    public PairedStats(Stats stats0, Stats stats1, double f) {
        super();
        this.xStats = stats0;
        this.yStats = stats1;
        this.sumOfProductsOfDeltas = f;
    }

    public long count() {
        return this.xStats.count();
    }

    private static double ensureInUnitRange(double f) {
        if(f >= 1.0) {
            return 1.0;
        }
        return f <= -1.0 ? -1.0 : f;
    }

    private static double ensurePositive(double f) {
        return f > 0.0 ? f : 4.900000E-324;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == null) {
            return false;
        }
        Class class0 = object0.getClass();
        return PairedStats.class == class0 ? this.xStats.equals(((PairedStats)object0).xStats) && this.yStats.equals(((PairedStats)object0).yStats) && Double.doubleToLongBits(this.sumOfProductsOfDeltas) == Double.doubleToLongBits(((PairedStats)object0).sumOfProductsOfDeltas) : false;
    }

    public static PairedStats fromByteArray(byte[] arr_b) {
        j0.checkNotNull(arr_b);
        j0.checkArgument(arr_b.length == 88, "Expected PairedStats.BYTES = %s, got %s", 88, arr_b.length);
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(arr_b).order(ByteOrder.LITTLE_ENDIAN);
        return new PairedStats(Stats.readFrom(byteBuffer0), Stats.readFrom(byteBuffer0), byteBuffer0.getDouble());
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.xStats, this.yStats, this.sumOfProductsOfDeltas});
    }

    public i leastSquaresFit() {
        boolean z = false;
        j0.checkState(Long.compare(this.count(), 1L) > 0);
        if(Double.isNaN(this.sumOfProductsOfDeltas)) {
            return i.forNaN();
        }
        double f = this.xStats.sumOfSquaresOfDeltas();
        if(f > 0.0) {
            return this.yStats.sumOfSquaresOfDeltas() > 0.0 ? i.mapping(this.xStats.mean(), this.yStats.mean()).withSlope(this.sumOfProductsOfDeltas / f) : i.horizontal(this.yStats.mean());
        }
        if(this.yStats.sumOfSquaresOfDeltas() > 0.0) {
            z = true;
        }
        j0.checkState(z);
        return i.vertical(this.xStats.mean());
    }

    public double pearsonsCorrelationCoefficient() {
        boolean z = false;
        j0.checkState(Long.compare(this.count(), 1L) > 0);
        if(Double.isNaN(this.sumOfProductsOfDeltas)) {
            return NaN;
        }
        double f = this.xStats().sumOfSquaresOfDeltas();
        double f1 = this.yStats().sumOfSquaresOfDeltas();
        j0.checkState(f > 0.0);
        if(f1 > 0.0) {
            z = true;
        }
        j0.checkState(z);
        return PairedStats.ensureInUnitRange(this.sumOfProductsOfDeltas / Math.sqrt(PairedStats.ensurePositive(f * f1)));
    }

    public double populationCovariance() {
        j0.checkState(this.count() != 0L);
        double f = (double)this.count();
        return this.sumOfProductsOfDeltas / f;
    }

    public double sampleCovariance() {
        j0.checkState(this.count() > 1L);
        long v = this.count();
        return this.sumOfProductsOfDeltas / ((double)(v - 1L));
    }

    public double sumOfProductsOfDeltas() {
        return this.sumOfProductsOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
        this.xStats.writeTo(byteBuffer0);
        this.yStats.writeTo(byteBuffer0);
        byteBuffer0.putDouble(this.sumOfProductsOfDeltas);
        return byteBuffer0.array();
    }

    @Override
    public String toString() {
        return Long.compare(this.count(), 0L) <= 0 ? c0.toStringHelper(this).add("xStats", this.xStats).add("yStats", this.yStats).toString() : c0.toStringHelper(this).add("xStats", this.xStats).add("yStats", this.yStats).add("populationCovariance", this.populationCovariance()).toString();
    }

    public Stats xStats() {
        return this.xStats;
    }

    public Stats yStats() {
        return this.yStats;
    }
}

