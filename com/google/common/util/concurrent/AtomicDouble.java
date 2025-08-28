package com.google.common.util.concurrent;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

public class AtomicDouble extends Number implements Serializable {
    private static final long serialVersionUID;
    private transient AtomicLong value;

    public AtomicDouble() {
        this(0.0);
    }

    public AtomicDouble(double f) {
        super();
        this.value = new AtomicLong(Double.doubleToRawLongBits(f));
    }

    public final double addAndGet(double f) {
        double f1;
        do {
            long v = this.value.get();
            f1 = Double.longBitsToDouble(v) + f;
        }
        while(!this.value.compareAndSet(v, Double.doubleToRawLongBits(f1)));
        return f1;
    }

    public final boolean compareAndSet(double f, double f1) {
        return this.value.compareAndSet(Double.doubleToRawLongBits(f), Double.doubleToRawLongBits(f1));
    }

    @Override
    public double doubleValue() {
        return this.get();
    }

    @Override
    public float floatValue() {
        return (float)this.get();
    }

    public final double get() {
        return Double.longBitsToDouble(this.value.get());
    }

    public final double getAndAdd(double f) {
        double f1;
        do {
            long v = this.value.get();
            f1 = Double.longBitsToDouble(v);
        }
        while(!this.value.compareAndSet(v, Double.doubleToRawLongBits(f1 + f)));
        return f1;
    }

    public final double getAndSet(double f) {
        return Double.longBitsToDouble(this.value.getAndSet(Double.doubleToRawLongBits(f)));
    }

    @Override
    public int intValue() {
        return (int)this.get();
    }

    public final void lazySet(double f) {
        this.value.lazySet(Double.doubleToRawLongBits(f));
    }

    @Override
    public long longValue() {
        return (long)this.get();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.value = new AtomicLong();
        this.set(objectInputStream0.readDouble());
    }

    public final void set(double f) {
        this.value.set(Double.doubleToRawLongBits(f));
    }

    @Override
    public String toString() {
        return Double.toString(this.get());
    }

    public final boolean weakCompareAndSet(double f, double f1) {
        return this.value.weakCompareAndSet(Double.doubleToRawLongBits(f), Double.doubleToRawLongBits(f1));
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeDouble(this.get());
    }
}

