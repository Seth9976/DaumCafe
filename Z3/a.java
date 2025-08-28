package z3;

import j4.q;
import x3.e;
import x3.f;
import x3.j;
import x3.n;
import x3.r;
import x3.s;

public final class a implements f {
    public final q a;
    public final int b;
    public final r c;

    public a(q q0, int v) {
        super();
        this.a = q0;
        this.b = v;
        this.c = new r();
    }

    public final long a(n n0) {
        q q0;
        r r0;
        while(true) {
            r0 = this.c;
            q0 = this.a;
            if(Long.compare(((j)n0).getPeekPosition(), ((j)n0).getLength() - 6L) >= 0 || s.checkFrameHeaderFromPeek(((j)n0), q0, this.b, r0)) {
                break;
            }
            ((j)n0).advancePeekPosition(1);
        }
        if(((j)n0).getPeekPosition() >= ((j)n0).getLength() - 6L) {
            ((j)n0).advancePeekPosition(((int)(((j)n0).getLength() - ((j)n0).getPeekPosition())));
            return q0.totalSamples;
        }
        return r0.sampleNumber;
    }

    @Override  // x3.f
    public void onSeekFinished() {
        f.super.onSeekFinished();
    }

    @Override  // x3.f
    public e searchForTimestamp(n n0, long v) {
        long v1 = ((j)n0).getPosition();
        long v2 = this.a(((j)n0));
        long v3 = ((j)n0).getPeekPosition();
        ((j)n0).advancePeekPosition(Math.max(6, this.a.minFrameSize));
        long v4 = this.a(((j)n0));
        long v5 = ((j)n0).getPeekPosition();
        if(v2 <= v && v4 > v) {
            return e.targetFoundResult(v3);
        }
        return v4 > v ? e.overestimatedResult(v2, v1) : e.underestimatedResult(v4, v5);
    }
}

