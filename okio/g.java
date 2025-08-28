package okio;

import B.e;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.A;

public final class G implements g0 {
    public final n b;
    public final Inflater c;
    public int d;
    public boolean e;

    public G(g0 g00, Inflater inflater0) {
        A.checkNotNullParameter(g00, "source");
        A.checkNotNullParameter(inflater0, "inflater");
        this(N.buffer(g00), inflater0);
    }

    public G(n n0, Inflater inflater0) {
        A.checkNotNullParameter(n0, "source");
        A.checkNotNullParameter(inflater0, "inflater");
        super();
        this.b = n0;
        this.c = inflater0;
    }

    @Override  // okio.g0
    public void close() {
        if(this.e) {
            return;
        }
        this.c.end();
        this.e = true;
        this.b.close();
    }

    @Override  // okio.g0
    public long read(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        while(true) {
            long v1 = this.readOrInflate(l0, v);
            if(v1 > 0L) {
                return v1;
            }
            if(this.c.finished() || this.c.needsDictionary()) {
                break;
            }
            if(this.b.exhausted()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        return -1L;
    }

    public final long readOrInflate(l l0, long v) {
        Inflater inflater0 = this.c;
        A.checkNotNullParameter(l0, "sink");
        int v1 = Long.compare(v, 0L);
        if(v1 < 0) {
            throw new IllegalArgumentException(e.m(v, "byteCount < 0: ").toString());
        }
        if(this.e) {
            throw new IllegalStateException("closed");
        }
        if(v1 == 0) {
            return 0L;
        }
        try {
            c0 c00 = l0.writableSegment$okio(1);
            int v2 = (int)Math.min(v, 0x2000 - c00.limit);
            this.refill();
            int v3 = inflater0.inflate(c00.data, c00.limit, v2);
            int v4 = this.d;
            if(v4 != 0) {
                int v5 = v4 - inflater0.getRemaining();
                this.d -= v5;
                this.b.skip(((long)v5));
            }
            if(v3 > 0) {
                c00.limit += v3;
                l0.setSize$okio(l0.size() + ((long)v3));
                return (long)v3;
            }
            if(c00.pos == c00.limit) {
                l0.head = c00.pop();
                d0.recycle(c00);
            }
            return 0L;
        }
        catch(DataFormatException dataFormatException0) {
        }
        throw new IOException(dataFormatException0);
    }

    public final boolean refill() {
        Inflater inflater0 = this.c;
        if(!inflater0.needsInput()) {
            return false;
        }
        n n0 = this.b;
        if(n0.exhausted()) {
            return true;
        }
        c0 c00 = n0.getBuffer().head;
        A.checkNotNull(c00);
        int v = c00.limit - c00.pos;
        this.d = v;
        inflater0.setInput(c00.data, c00.pos, v);
        return false;
    }

    @Override  // okio.g0
    public j0 timeout() {
        return this.b.timeout();
    }
}

