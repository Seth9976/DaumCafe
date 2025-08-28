package com.google.common.util.concurrent;

import com.google.common.primitives.ImmutableLongArray;
import com.google.common.primitives.k;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;

public class AtomicDoubleArray implements Serializable {
    private transient AtomicLongArray longs;
    private static final long serialVersionUID;

    public AtomicDoubleArray(int v) {
        super();
        this.longs = new AtomicLongArray(v);
    }

    public AtomicDoubleArray(double[] arr_f) {
        super();
        long[] arr_v = new long[arr_f.length];
        for(int v = 0; v < arr_f.length; ++v) {
            arr_v[v] = Double.doubleToRawLongBits(arr_f[v]);
        }
        this.longs = new AtomicLongArray(arr_v);
    }

    public double addAndGet(int v, double f) {
        double f1;
        do {
            long v1 = this.longs.get(v);
            f1 = Double.longBitsToDouble(v1) + f;
        }
        while(!this.longs.compareAndSet(v, v1, Double.doubleToRawLongBits(f1)));
        return f1;
    }

    public final boolean compareAndSet(int v, double f, double f1) {
        return this.longs.compareAndSet(v, Double.doubleToRawLongBits(f), Double.doubleToRawLongBits(f1));
    }

    public final double get(int v) {
        return Double.longBitsToDouble(this.longs.get(v));
    }

    public final double getAndAdd(int v, double f) {
        double f1;
        do {
            long v1 = this.longs.get(v);
            f1 = Double.longBitsToDouble(v1);
        }
        while(!this.longs.compareAndSet(v, v1, Double.doubleToRawLongBits(f1 + f)));
        return f1;
    }

    public final double getAndSet(int v, double f) {
        return Double.longBitsToDouble(this.longs.getAndSet(v, Double.doubleToRawLongBits(f)));
    }

    public final void lazySet(int v, double f) {
        this.longs.lazySet(v, Double.doubleToRawLongBits(f));
    }

    public final int length() {
        return this.longs.length();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        int v = objectInputStream0.readInt();
        k k0 = ImmutableLongArray.builder();
        for(int v1 = 0; v1 < v; ++v1) {
            k0.add(Double.doubleToRawLongBits(objectInputStream0.readDouble()));
        }
        this.longs = new AtomicLongArray(k0.build().toArray());
    }

    public final void set(int v, double f) {
        this.longs.set(v, Double.doubleToRawLongBits(f));
    }

    @Override
    public String toString() {
        int v = this.length();
        if(v - 1 == -1) {
            return "[]";
        }
        StringBuilder stringBuilder0 = new StringBuilder(v * 19);
        stringBuilder0.append('[');
        for(int v1 = 0; true; ++v1) {
            stringBuilder0.append(Double.longBitsToDouble(this.longs.get(v1)));
            if(v1 == v - 1) {
                break;
            }
            stringBuilder0.append(", ");
        }
        stringBuilder0.append(']');
        return stringBuilder0.toString();
    }

    public final boolean weakCompareAndSet(int v, double f, double f1) {
        return this.longs.weakCompareAndSet(v, Double.doubleToRawLongBits(f), Double.doubleToRawLongBits(f1));
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        int v = this.length();
        objectOutputStream0.writeInt(v);
        for(int v1 = 0; v1 < v; ++v1) {
            objectOutputStream0.writeDouble(this.get(v1));
        }
    }
}

