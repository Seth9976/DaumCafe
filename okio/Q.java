package okio;

import B.e;
import javax.crypto.Cipher;
import kotlin.jvm.internal.A;

public final class q implements g0 {
    public final n b;
    public final Cipher c;
    public final int d;
    public final l e;
    public boolean f;
    public boolean g;

    public q(n n0, Cipher cipher0) {
        A.checkNotNullParameter(n0, "source");
        A.checkNotNullParameter(cipher0, "cipher");
        super();
        this.b = n0;
        this.c = cipher0;
        int v = cipher0.getBlockSize();
        this.d = v;
        this.e = new l();
        if(v <= 0) {
            throw new IllegalArgumentException(("Block cipher required " + cipher0).toString());
        }
    }

    @Override  // okio.g0
    public void close() {
        this.g = true;
        this.b.close();
    }

    public final Cipher getCipher() {
        return this.c;
    }

    @Override  // okio.g0
    public long read(l l0, long v) {
        l l1;
        A.checkNotNullParameter(l0, "sink");
        int v1 = Long.compare(v, 0L);
        if(v1 < 0) {
            throw new IllegalArgumentException(e.m(v, "byteCount < 0: ").toString());
        }
        if(this.g) {
            throw new IllegalStateException("closed");
        }
        if(v1 == 0) {
            return 0L;
        }
    alab1:
        while(true) {
            l1 = this.e;
            if(l1.size() != 0L || this.f) {
                break;
            }
            n n0 = this.b;
            boolean z = n0.exhausted();
            Cipher cipher0 = this.c;
            if(z) {
                this.f = true;
                int v2 = cipher0.getOutputSize(0);
                if(v2 == 0) {
                    break;
                }
                c0 c00 = l1.writableSegment$okio(v2);
                int v3 = cipher0.doFinal(c00.data, c00.pos);
                c00.limit += v3;
                l1.setSize$okio(l1.size() + ((long)v3));
                if(c00.pos != c00.limit) {
                    break;
                }
                l1.head = c00.pop();
                d0.recycle(c00);
                return l1.read(l0, v);
            }
            c0 c01 = n0.getBuffer().head;
            A.checkNotNull(c01);
            int v4 = c01.limit - c01.pos;
            int v5 = cipher0.getOutputSize(v4);
            while(v5 > 0x2000) {
                int v6 = this.d;
                if(v4 <= v6) {
                    this.f = true;
                    byte[] arr_b = cipher0.doFinal(n0.readByteArray());
                    A.checkNotNullExpressionValue(arr_b, "doFinal(...)");
                    l1.write(arr_b);
                    continue alab1;
                }
                v4 -= v6;
                v5 = cipher0.getOutputSize(v4);
            }
            c0 c02 = l1.writableSegment$okio(v5);
            int v7 = this.c.update(c01.data, c01.pos, v4, c02.data, c02.pos);
            n0.skip(((long)v4));
            c02.limit += v7;
            l1.setSize$okio(l1.size() + ((long)v7));
            if(c02.pos == c02.limit) {
                l1.head = c02.pop();
                d0.recycle(c02);
            }
        }
        return l1.read(l0, v);
    }

    @Override  // okio.g0
    public j0 timeout() {
        return this.b.timeout();
    }
}

