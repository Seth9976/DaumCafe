package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.A;

public final class r implements e0 {
    public final m b;
    public final Deflater c;
    public boolean d;

    public r(e0 e00, Deflater deflater0) {
        A.checkNotNullParameter(e00, "sink");
        A.checkNotNullParameter(deflater0, "deflater");
        this(N.buffer(e00), deflater0);
    }

    public r(m m0, Deflater deflater0) {
        A.checkNotNullParameter(m0, "sink");
        A.checkNotNullParameter(deflater0, "deflater");
        super();
        this.b = m0;
        this.c = deflater0;
    }

    public final void a(boolean z) {
        int v;
        c0 c00;
        m m0 = this.b;
        l l0 = m0.getBuffer();
        while(true) {
            c00 = l0.writableSegment$okio(1);
            Deflater deflater0 = this.c;
            try {
                v = z ? deflater0.deflate(c00.data, c00.limit, 0x2000 - c00.limit, 2) : deflater0.deflate(c00.data, c00.limit, 0x2000 - c00.limit);
            }
            catch(NullPointerException nullPointerException0) {
                throw new IOException("Deflater already closed", nullPointerException0);
            }
            if(v > 0) {
                c00.limit += v;
                l0.setSize$okio(l0.size() + ((long)v));
                m0.emitCompleteSegments();
            }
            else if(deflater0.needsInput()) {
                break;
            }
        }
        if(c00.pos == c00.limit) {
            l0.head = c00.pop();
            d0.recycle(c00);
        }
    }

    @Override  // okio.e0
    public void close() {
        try {
            if(this.d) {
                return;
            }
            this.finishDeflate$okio();
            throwable0 = null;
        }
        catch(Throwable throwable0) {
        }
        try {
            this.c.end();
        }
        catch(Throwable throwable1) {
            if(throwable0 == null) {
                throwable0 = throwable1;
            }
        }
        try {
            this.b.close();
        }
        catch(Throwable throwable2) {
            if(throwable0 == null) {
                throwable0 = throwable2;
            }
        }
        this.d = true;
        if(throwable0 != null) {
            throw throwable0;
        }
    }

    public final void finishDeflate$okio() {
        this.c.finish();
        this.a(false);
    }

    @Override  // okio.e0
    public void flush() {
        this.a(true);
        this.b.flush();
    }

    @Override  // okio.e0
    public j0 timeout() {
        return this.b.timeout();
    }

    @Override
    public String toString() {
        return "DeflaterSink(" + this.b + ')';
    }

    @Override  // okio.e0
    public void write(l l0, long v) {
        A.checkNotNullParameter(l0, "source");
        b.checkOffsetAndCount(l0.size(), 0L, v);
        while(v > 0L) {
            c0 c00 = l0.head;
            A.checkNotNull(c00);
            int v1 = (int)Math.min(v, c00.limit - c00.pos);
            this.c.setInput(c00.data, c00.pos, v1);
            this.a(false);
            l0.setSize$okio(l0.size() - ((long)v1));
            int v2 = c00.pos + v1;
            c00.pos = v2;
            if(v2 == c00.limit) {
                l0.head = c00.pop();
                d0.recycle(c00);
            }
            v -= (long)v1;
        }
    }
}

