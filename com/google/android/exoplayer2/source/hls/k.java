package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import j4.Q;
import java.util.List;
import java.util.Map;
import x3.m;
import x3.n;

public interface k {
    public static final k DEFAULT;

    static {
        k.DEFAULT = new c();
    }

    j createExtractor(m arg1, Uri arg2, Format arg3, List arg4, Q arg5, Map arg6, n arg7);
}

