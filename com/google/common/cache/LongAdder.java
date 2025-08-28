package com.google.common.cache;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

final class LongAdder extends Striped64 implements l0, Serializable {
    private static final long serialVersionUID = 0x6499DE12A37D0A3DL;

    public LongAdder() {
        super();
    }

    @Override  // com.google.common.cache.l0
    public void add(long v) {
        s0[] arr_s0 = this.cells;
        if(arr_s0 != null || !this.casBase(this.base, this.base + v)) {
            int[] arr_v = (int[])Striped64.threadHashCode.get();
            if(arr_v == null || arr_s0 == null || arr_s0.length < 1) {
                this.retryUpdate(v, arr_v, true);
            }
            else {
                s0 s00 = arr_s0[arr_s0.length - 1 & arr_v[0]];
                if(s00 == null) {
                    this.retryUpdate(v, arr_v, true);
                }
                else if(!s00.a(s00.a, s00.a + v)) {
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

    @Override  // com.google.common.cache.Striped64
    public final long fn(long v, long v1) {
        return v + v1;
    }

    @Override  // com.google.common.cache.l0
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

    @Override  // com.google.common.cache.l0
    public long sum() {
        long v = this.base;
        s0[] arr_s0 = this.cells;
        if(arr_s0 != null) {
            for(int v1 = 0; v1 < arr_s0.length; ++v1) {
                s0 s00 = arr_s0[v1];
                if(s00 != null) {
                    v += s00.a;
                }
            }
        }
        return v;
    }

    public long sumThenReset() {
        long v = this.base;
        s0[] arr_s0 = this.cells;
        this.base = 0L;
        if(arr_s0 != null) {
            for(int v1 = 0; v1 < arr_s0.length; ++v1) {
                s0 s00 = arr_s0[v1];
                if(s00 != null) {
                    v += s00.a;
                    s00.a = 0L;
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

