package com.google.android.exoplayer2.source.hls;

import S3.n;
import com.google.android.exoplayer2.Format;
import h4.i;
import h4.k;
import java.util.Arrays;

public final class d extends n {
    public byte[] d;

    public d(i i0, k k0, Format format0, int v, Object object0, byte[] arr_b) {
        super(i0, k0, 3, format0, v, object0, arr_b);
    }

    @Override  // S3.n
    public final void a(int v, byte[] arr_b) {
        this.d = Arrays.copyOf(arr_b, v);
    }

    public byte[] getResult() {
        return this.d;
    }
}

