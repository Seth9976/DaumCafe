package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import j4.Q;

public final class x {
    public final SparseArray a;

    public x() {
        super();
        this.a = new SparseArray();
    }

    public Q getAdjuster(int v) {
        SparseArray sparseArray0 = this.a;
        Q q0 = (Q)sparseArray0.get(v);
        if(q0 == null) {
            q0 = new Q(0x7FFFFFFFFFFFFFFFL);
            sparseArray0.put(v, q0);
        }
        return q0;
    }

    public void reset() {
        this.a.clear();
    }
}

