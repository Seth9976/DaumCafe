package okio;

import javax.crypto.Cipher;
import kotlin.jvm.internal.A;

public final class p implements e0 {
    public final m b;
    public final Cipher c;
    public final int d;
    public boolean e;

    public p(m m0, Cipher cipher0) {
        A.checkNotNullParameter(m0, "sink");
        A.checkNotNullParameter(cipher0, "cipher");
        super();
        this.b = m0;
        this.c = cipher0;
        int v = cipher0.getBlockSize();
        this.d = v;
        if(v <= 0) {
            throw new IllegalArgumentException(("Block cipher required " + cipher0).toString());
        }
    }

    @Override  // okio.e0
    public void close() {
        if(this.e) {
            return;
        }
        this.e = true;
        Cipher cipher0 = this.c;
        int v = cipher0.getOutputSize(0);
        m m0 = this.b;
        Throwable throwable0 = null;
        if(v != 0) {
            if(v > 0x2000) {
                try {
                    byte[] arr_b = cipher0.doFinal();
                    A.checkNotNullExpressionValue(arr_b, "doFinal(...)");
                    m0.write(arr_b);
                }
                catch(Throwable throwable1) {
                    throwable0 = throwable1;
                }
            }
            else {
                l l0 = m0.getBuffer();
                c0 c00 = l0.writableSegment$okio(v);
                try {
                    int v1 = cipher0.doFinal(c00.data, c00.limit);
                    c00.limit += v1;
                    l0.setSize$okio(l0.size() + ((long)v1));
                }
                catch(Throwable throwable2) {
                    throwable0 = throwable2;
                }
                if(c00.pos == c00.limit) {
                    l0.head = c00.pop();
                    d0.recycle(c00);
                }
            }
        }
        try {
            m0.close();
        }
        catch(Throwable throwable3) {
            if(throwable0 == null) {
                throwable0 = throwable3;
            }
        }
        if(throwable0 != null) {
            throw throwable0;
        }
    }

    @Override  // okio.e0
    public void flush() {
        this.b.flush();
    }

    public final Cipher getCipher() {
        return this.c;
    }

    @Override  // okio.e0
    public j0 timeout() {
        return this.b.timeout();
    }

    @Override  // okio.e0
    public void write(l l0, long v) {
        A.checkNotNullParameter(l0, "source");
        b.checkOffsetAndCount(l0.size(), 0L, v);
        if(this.e) {
            throw new IllegalStateException("closed");
        }
        while(v > 0L) {
            c0 c00 = l0.head;
            A.checkNotNull(c00);
            int v1 = (int)Math.min(v, c00.limit - c00.pos);
            m m0 = this.b;
            l l1 = m0.getBuffer();
            Cipher cipher0 = this.c;
            int v2 = cipher0.getOutputSize(v1);
            while(true) {
                if(v2 > 0x2000) {
                    int v3 = this.d;
                    if(v1 <= v3) {
                        byte[] arr_b = cipher0.update(l0.readByteArray(v));
                        A.checkNotNullExpressionValue(arr_b, "update(...)");
                        m0.write(arr_b);
                        v1 = (int)v;
                        break;
                    }
                    else {
                        v1 -= v3;
                        v2 = cipher0.getOutputSize(v1);
                        continue;
                    }
                }
                c0 c01 = l1.writableSegment$okio(v2);
                int v4 = this.c.update(c00.data, c00.pos, v1, c01.data, c01.limit);
                c01.limit += v4;
                l1.setSize$okio(l1.size() + ((long)v4));
                if(c01.pos == c01.limit) {
                    l1.head = c01.pop();
                    d0.recycle(c01);
                }
                m0.emitCompleteSegments();
                l0.setSize$okio(l0.size() - ((long)v1));
                int v5 = c00.pos + v1;
                c00.pos = v5;
                if(v5 != c00.limit) {
                    break;
                }
                l0.head = c00.pop();
                d0.recycle(c00);
                break;
            }
            v -= (long)v1;
        }
    }
}

