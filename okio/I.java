package okio;

import B.e;
import java.io.Closeable;
import kotlin.jvm.internal.A;

public final class i implements Closeable {
    public c0 b;
    public l buffer;
    public byte[] data;
    public int end;
    public long offset;
    public boolean readWrite;
    public int start;

    public i() {
        super();
        this.offset = -1L;
        this.start = -1;
        this.end = -1;
    }

    @Override
    public void close() {
        if(this.buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        this.buffer = null;
        this.setSegment$okio(null);
        this.offset = -1L;
        this.data = null;
        this.start = -1;
        this.end = -1;
    }

    public final long expandBuffer(int v) {
        if(v <= 0) {
            throw new IllegalArgumentException(("minByteCount <= 0: " + v).toString());
        }
        if(v > 0x2000) {
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + v).toString());
        }
        l l0 = this.buffer;
        if(l0 == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if(!this.readWrite) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
        }
        long v1 = l0.size();
        c0 c00 = l0.writableSegment$okio(v);
        int v2 = 0x2000 - c00.limit;
        c00.limit = 0x2000;
        l0.setSize$okio(v1 + ((long)v2));
        this.setSegment$okio(c00);
        this.offset = v1;
        this.data = c00.data;
        this.start = 0x2000 - v2;
        this.end = 0x2000;
        return (long)v2;
    }

    public final c0 getSegment$okio() {
        return this.b;
    }

    public final int next() {
        long v = this.offset;
        l l0 = this.buffer;
        A.checkNotNull(l0);
        if(v == l0.size()) {
            throw new IllegalStateException("no more bytes");
        }
        return this.offset == -1L ? this.seek(0L) : this.seek(this.offset + ((long)(this.end - this.start)));
    }

    public final long resizeBuffer(long v) {
        l l0 = this.buffer;
        if(l0 == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if(!this.readWrite) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long v1 = l0.size();
        if(Long.compare(v, v1) <= 0) {
            if(v < 0L) {
                throw new IllegalArgumentException(e.m(v, "newSize < 0: ").toString());
            }
            long v2 = v1 - v;
            while(v2 > 0L) {
                c0 c00 = l0.head;
                A.checkNotNull(c00);
                c0 c01 = c00.prev;
                A.checkNotNull(c01);
                int v3 = c01.limit;
                long v4 = (long)(v3 - c01.pos);
                if(v4 <= v2) {
                    l0.head = c01.pop();
                    d0.recycle(c01);
                    v2 -= v4;
                }
                else {
                    c01.limit = v3 - ((int)v2);
                    if(true) {
                        break;
                    }
                }
            }
            this.setSegment$okio(null);
            this.offset = v;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }
        else {
            long v5 = v - v1;
            boolean z = true;
            while(v5 > 0L) {
                c0 c02 = l0.writableSegment$okio(1);
                int v6 = (int)Math.min(v5, 0x2000 - c02.limit);
                c02.limit += v6;
                v5 -= (long)v6;
                if(z) {
                    this.setSegment$okio(c02);
                    this.offset = v1;
                    this.data = c02.data;
                    this.start = c02.limit - v6;
                    this.end = c02.limit;
                    z = false;
                }
            }
        }
        l0.setSize$okio(v);
        return v1;
    }

    public final int seek(long v) {
        c0 c02;
        l l0 = this.buffer;
        if(l0 == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        int v1 = Long.compare(v, -1L);
        if(v1 < 0 || v > l0.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + v + " > size=" + l0.size());
        }
        if(v1 != 0 && v != l0.size()) {
            long v2 = l0.size();
            c0 c00 = l0.head;
            long v3 = 0L;
            if(this.getSegment$okio() == null) {
                c02 = c00;
            }
            else {
                long v4 = this.offset;
                int v5 = this.start;
                c0 c01 = this.getSegment$okio();
                A.checkNotNull(c01);
                long v6 = v4 - ((long)(v5 - c01.pos));
                if(v6 > v) {
                    c02 = c00;
                    c00 = this.getSegment$okio();
                    v2 = v6;
                }
                else {
                    c02 = this.getSegment$okio();
                    v3 = v6;
                }
            }
            if(v2 - v > v - v3) {
                while(true) {
                    A.checkNotNull(c02);
                    int v7 = c02.limit;
                    int v8 = c02.pos;
                    if(v < ((long)(v7 - v8)) + v3) {
                        break;
                    }
                    v3 += (long)(v7 - v8);
                    c02 = c02.next;
                }
            }
            else {
                while(v2 > v) {
                    A.checkNotNull(c00);
                    c00 = c00.prev;
                    A.checkNotNull(c00);
                    v2 -= (long)(c00.limit - c00.pos);
                }
                v3 = v2;
                c02 = c00;
            }
            if(this.readWrite) {
                A.checkNotNull(c02);
                if(c02.shared) {
                    c0 c03 = c02.unsharedCopy();
                    if(l0.head == c02) {
                        l0.head = c03;
                    }
                    c02 = c02.push(c03);
                    c0 c04 = c02.prev;
                    A.checkNotNull(c04);
                    c04.pop();
                }
            }
            this.setSegment$okio(c02);
            this.offset = v;
            A.checkNotNull(c02);
            this.data = c02.data;
            int v9 = c02.pos + ((int)(v - v3));
            this.start = v9;
            this.end = c02.limit;
            return c02.limit - v9;
        }
        this.setSegment$okio(null);
        this.offset = v;
        this.data = null;
        this.start = -1;
        this.end = -1;
        return -1;
    }

    public final void setSegment$okio(c0 c00) {
        this.b = c00;
    }
}

