package com.google.common.hash;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

final class LongAdder extends Striped64 implements J, Serializable {
    private static final long serialVersionUID = 0x6499DE12A37D0A3DL;

    public LongAdder() {
        super();
    }

    @Override  // com.google.common.hash.J
    public void add(long v) {
        X[] arr_x = this.cells;
        if(arr_x != null || !this.casBase(this.base, this.base + v)) {
            int[] arr_v = (int[])Striped64.threadHashCode.get();
            if(arr_v == null || arr_x == null || arr_x.length < 1) {
                this.retryUpdate(v, arr_v, true);
            }
            else {
                X x0 = arr_x[arr_x.length - 1 & arr_v[0]];
                if(x0 == null) {
                    this.retryUpdate(v, arr_v, true);
                }
                else if(!x0.a(x0.a, x0.a + v)) {
                    this.retryUpdate(v, arr_v, false);
                }
            }
        }
    }

    public void decrement() {
        this.add(-1L);
    }

    @Override
    public double doubleValue() {
        return (double)this.sum();
    }

    @Override
    public float floatValue() {
        return (float)this.sum();
    }

    @Override  // com.google.common.hash.Striped64
    public final long fn(long v, long v1) {
        return v + v1;
    }

    @Override  // com.google.common.hash.J
    public void increment() {
        this.add(1L);
    }

    @Override
    public int intValue() {
        return (int)this.sum();
    }

    @Override
    public long longValue() {
        return this.sum();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.busy = 0;
        this.cells = null;
        this.base = objectInputStream0.readLong();
    }

    public void reset() {
        this.internalReset(0L);
    }

    @Override  // com.google.common.hash.J
    public long sum() {
        long v = this.base;
        X[] arr_x = this.cells;
        if(arr_x != null) {
            for(int v1 = 0; v1 < arr_x.length; ++v1) {
                X x0 = arr_x[v1];
                if(x0 != null) {
                    v += x0.a;
                }
            }
        }
        return v;
    }

    public long sumThenReset() {
        long v = this.base;
        X[] arr_x = this.cells;
        this.base = 0L;
        if(arr_x != null) {
            for(int v1 = 0; v1 < arr_x.length; ++v1) {
                X x0 = arr_x[v1];
                if(x0 != null) {
                    v += x0.a;
                    x0.a = 0L;
                }
            }
        }
        return v;
    }

    @Override
    public String toString() {
        return Long.toString(this.sum());
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeLong(this.sum());
    }
}

