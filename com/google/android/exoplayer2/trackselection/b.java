package com.google.android.exoplayer2.trackselection;

import h4.d;
import h4.p;

public final class b implements a {
    public final d a;
    public final float b;
    public final long c;
    public long[][] d;

    public b(d d0, float f, long v) {
        super();
        this.a = d0;
        this.b = f;
        this.c = v;
    }

    @Override  // com.google.android.exoplayer2.trackselection.a
    public long getAllocatedBandwidth() {
        long[][] arr2_v;
        long v = Math.max(0L, ((long)(((float)((p)this.a).getBitrateEstimate()) * this.b)) - this.c);
        if(this.d == null) {
            return v;
        }
        int v1;
        for(v1 = 1; true; ++v1) {
            arr2_v = this.d;
            if(v1 >= arr2_v.length - 1 || arr2_v[v1][0] >= v) {
                break;
            }
        }
        long[] arr_v = arr2_v[v1 - 1];
        long[] arr_v1 = arr2_v[v1];
        long v2 = arr_v[0];
        float f = ((float)(v - v2)) / ((float)(arr_v1[0] - v2));
        long v3 = arr_v[1];
        return v3 + ((long)(f * ((float)(arr_v1[1] - v3))));
    }
}

