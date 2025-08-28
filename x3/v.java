package x3;

import j4.Y;
import j4.a;
import j4.q;

public final class v implements C {
    public final q a;
    public final long b;

    public v(q q0, long v) {
        super();
        this.a = q0;
        this.b = v;
    }

    @Override  // x3.C
    public long getDurationUs() {
        return this.a.getDurationUs();
    }

    @Override  // x3.C
    public A getSeekPoints(long v) {
        q q0 = this.a;
        a.checkNotNull(q0.seekTable);
        long[] arr_v = q0.seekTable.pointSampleNumbers;
        long[] arr_v1 = q0.seekTable.pointOffsets;
        int v1 = Y.binarySearchFloor(arr_v, q0.getSampleNumber(v), true, false);
        long v2 = 0L;
        long v3 = v1 == -1 ? 0L : arr_v[v1];
        if(v1 != -1) {
            v2 = arr_v1[v1];
        }
        D d0 = new D(v3 * 1000000L / ((long)q0.sampleRate), v2 + this.b);
        return d0.timeUs == v || v1 == arr_v.length - 1 ? new A(d0) : new A(d0, new D(arr_v[v1 + 1] * 1000000L / ((long)q0.sampleRate), this.b + arr_v1[v1 + 1]));
    }

    @Override  // x3.C
    public boolean isSeekable() {
        return true;
    }
}

