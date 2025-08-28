package com.google.common.collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class l0 extends h {
    public final ArrayList d;
    public final int[] e;
    public final int[] f;
    public int g;

    public l0(List list0) {
        super();
        this.d = new ArrayList(list0);
        int v = list0.size();
        int[] arr_v = new int[v];
        this.e = arr_v;
        int[] arr_v1 = new int[v];
        this.f = arr_v1;
        Arrays.fill(arr_v, 0);
        Arrays.fill(arr_v1, 1);
        this.g = 0x7FFFFFFF;
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        if(this.g <= 0) {
            this.b = AbstractIterator.State.DONE;
            return null;
        }
        ArrayList arrayList0 = this.d;
        ImmutableList immutableList0 = ImmutableList.copyOf(arrayList0);
        int v = arrayList0.size();
        this.g = v - 1;
        if(v - 1 != -1) {
            int v1 = 0;
            while(true) {
                int v2 = this.g;
                int[] arr_v = this.e;
                int v3 = arr_v[v2];
                int[] arr_v1 = this.f;
                int v4 = arr_v1[v2];
                int v5 = v3 + v4;
                if(v5 >= 0) {
                    if(v5 != v2 + 1) {
                        Collections.swap(arrayList0, v2 - v3 + v1, v2 - v5 + v1);
                        arr_v[this.g] = v5;
                        break;
                    }
                    if(v2 == 0) {
                        break;
                    }
                    ++v1;
                }
                arr_v1[v2] = -v4;
                this.g = v2 - 1;
            }
        }
        return immutableList0;
    }
}

