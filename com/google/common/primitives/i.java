package com.google.common.primitives;

import java.util.Arrays;
import java.util.Collection;

public final class i {
    public int[] a;
    public int b;

    public i(int v) {
        super();
        this.b = 0;
        this.a = new int[v];
    }

    public final void a(int v) {
        int v1 = this.b + v;
        int[] arr_v = this.a;
        if(v1 > arr_v.length) {
            if(v1 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int v2 = arr_v.length + (arr_v.length >> 1) + 1 >= v1 ? arr_v.length + (arr_v.length >> 1) + 1 : Integer.highestOneBit(v1 - 1) << 1;
            if(v2 < 0) {
                v2 = 0x7FFFFFFF;
            }
            this.a = Arrays.copyOf(arr_v, v2);
        }
    }

    public i add(int v) {
        this.a(1);
        int v1 = this.b;
        this.a[v1] = v;
        this.b = v1 + 1;
        return this;
    }

    public i addAll(ImmutableIntArray immutableIntArray0) {
        this.a(immutableIntArray0.length());
        System.arraycopy(immutableIntArray0.array, immutableIntArray0.start, this.a, this.b, immutableIntArray0.length());
        this.b = immutableIntArray0.length() + this.b;
        return this;
    }

    public i addAll(Iterable iterable0) {
        if(iterable0 instanceof Collection) {
            return this.addAll(((Collection)iterable0));
        }
        for(Object object0: iterable0) {
            this.add(((int)(((Integer)object0))));
        }
        return this;
    }

    public i addAll(Collection collection0) {
        this.a(collection0.size());
        for(Object object0: collection0) {
            int v = this.b;
            this.b = v + 1;
            this.a[v] = (int)(((Integer)object0));
        }
        return this;
    }

    public i addAll(int[] arr_v) {
        this.a(arr_v.length);
        System.arraycopy(arr_v, 0, this.a, this.b, arr_v.length);
        this.b += arr_v.length;
        return this;
    }

    public ImmutableIntArray build() {
        return this.b == 0 ? ImmutableIntArray.EMPTY : new ImmutableIntArray(this.a, 0, this.b, null);
    }
}

