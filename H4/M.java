package h4;

import j4.l;
import s3.c;

public final class m implements l {
    public final int b;
    public final long c;
    public final long d;

    public m(int v, long v1, long v2) {
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
    }

    @Override  // j4.l
    public final void sendTo(Object object0) {
        ((c)(((h4.c)object0))).onBandwidthSample(this.b, this.c, this.d);
    }
}

