package z3;

import j4.q;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;
import x3.g;

public final class b extends g {
    public b(q q0, int v, long v1, long v2) {
        q0.getClass();
        d d0 = new d(q0, 13);
        a a0 = new a(q0, v);
        long v3 = q0.getDurationUs();
        long v4 = q0.getApproxBytesPerFrame();
        super(d0, a0, v3, q0.totalSamples, v1, v2, v4, Math.max(6, q0.minFrameSize));
    }
}

