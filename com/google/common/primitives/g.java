package com.google.common.primitives;

import java.util.Arrays;
import java.util.Collection;

public final class g {
    public double[] a;
    public int b;

    public g(int v) {
        super();
        this.b = 0;
        this.a = new double[v];
    }

    public final void a(int v) {
        int v1 = this.b + v;
        double[] arr_f = this.a;
        if(v1 > arr_f.length) {
            if(v1 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int v2 = arr_f.length + (arr_f.length >> 1) + 1 >= v1 ? arr_f.length + (arr_f.length >> 1) + 1 : Integer.highestOneBit(v1 - 1) << 1;
            if(v2 < 0) {
                v2 = 0x7FFFFFFF;
            }
            this.a = Arrays.copyOf(arr_f, v2);
        }
    }

    public g add(double f) {
        this.a(1);
        int v = this.b;
        this.a[v] = f;
        this.b = v + 1;
        return this;
    }

    public g addAll(ImmutableDoubleArray immutableDoubleArray0) {
        this.a(immutableDoubleArray0.length());
        System.arraycopy(immutableDoubleArray0.array, immutableDoubleArray0.start, this.a, this.b, immutableDoubleArray0.length());
        this.b = immutableDoubleArray0.length() + this.b;
        return this;
    }

    public g addAll(Iterable iterable0) {
        if(iterable0 instanceof Collection) {
            return this.addAll(((Collection)iterable0));
        }
        for(Object object0: iterable0) {
            this.add(((double)(((Double)object0))));
        }
        return this;
    }

    public g addAll(Collection collection0) {
        this.a(collection0.size());
        for(Object object0: collection0) {
            int v = this.b;
            this.b = v + 1;
            this.a[v] = (double)(((Double)object0));
        }
        return this;
    }

    public g addAll(double[] arr_f) {
        this.a(arr_f.length);
        System.arraycopy(arr_f, 0, this.a, this.b, arr_f.length);
        this.b += arr_f.length;
        return this;
    }

    public ImmutableDoubleArray build() {
        return this.b == 0 ? ImmutableDoubleArray.EMPTY : new ImmutableDoubleArray(this.a, 0, this.b, null);
    }
}

