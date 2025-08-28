package G3;

import j4.D;
import j4.E;
import j4.Q;

public final class z {
    public final j a;
    public final Q b;
    public final D c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;

    public z(j j0, Q q0) {
        super();
        this.a = j0;
        this.b = q0;
        this.c = new D(new byte[0x40]);
    }

    public void consume(E e0) {
        D d0 = this.c;
        e0.readBytes(d0.data, 0, 3);
        d0.setPosition(0);
        d0.skipBits(8);
        this.d = d0.readBit();
        this.e = d0.readBit();
        d0.skipBits(6);
        int v = d0.readBits(8);
        e0.readBytes(d0.data, 0, v);
        d0.setPosition(0);
        this.g = 0L;
        if(this.d) {
            d0.skipBits(4);
            long v1 = ((long)d0.readBits(3)) << 30;
            d0.skipBits(1);
            int v2 = d0.readBits(15);
            d0.skipBits(1);
            long v3 = v1 | ((long)(v2 << 15)) | ((long)d0.readBits(15));
            d0.skipBits(1);
            Q q0 = this.b;
            if(!this.f && this.e) {
                d0.skipBits(4);
                long v4 = ((long)d0.readBits(3)) << 30;
                d0.skipBits(1);
                int v5 = d0.readBits(15);
                d0.skipBits(1);
                long v6 = ((long)d0.readBits(15)) | (v4 | ((long)(v5 << 15)));
                d0.skipBits(1);
                q0.adjustTsTimestamp(v6);
                this.f = true;
            }
            this.g = q0.adjustTsTimestamp(v3);
        }
        this.a.packetStarted(this.g, 4);
        this.a.consume(e0);
        this.a.packetFinished();
    }

    public void seek() {
        this.f = false;
        this.a.seek();
    }
}

