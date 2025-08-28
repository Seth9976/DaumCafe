package com.google.common.collect;

import java.io.Serializable;

final class Count implements Serializable {
    private int value;

    public Count(int v) {
        super();
        this.value = v;
    }

    public void add(int v) {
        this.value += v;
    }

    public int addAndGet(int v) {
        int v1 = this.value + v;
        this.value = v1;
        return v1;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Count && ((Count)object0).value == this.value;
    }

    public int get() {
        return this.value;
    }

    public int getAndSet(int v) {
        int v1 = this.value;
        this.value = v;
        return v1;
    }

    @Override
    public int hashCode() {
        return this.value;
    }

    public void set(int v) {
        this.value = v;
    }

    @Override
    public String toString() {
        return Integer.toString(this.value);
    }
}

