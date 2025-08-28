package androidx.datastore.preferences.protobuf;

import java.io.InputStream;

public final class e2 extends InputStream {
    public d2 b;
    public LeafByteString c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final RopeByteString h;

    public e2(RopeByteString ropeByteString0) {
        this.h = ropeByteString0;
        super();
        d2 d20 = new d2(ropeByteString0);
        this.b = d20;
        LeafByteString byteString$LeafByteString0 = d20.next();
        this.c = byteString$LeafByteString0;
        this.d = byteString$LeafByteString0.size();
        this.e = 0;
        this.f = 0;
    }

    public final void a() {
        if(this.c != null) {
            int v = this.d;
            if(this.e == v) {
                this.f += v;
                this.e = 0;
                if(this.b.hasNext()) {
                    LeafByteString byteString$LeafByteString0 = this.b.next();
                    this.c = byteString$LeafByteString0;
                    this.d = byteString$LeafByteString0.size();
                    return;
                }
                this.c = null;
                this.d = 0;
            }
        }
    }

    @Override
    public int available() {
        return this.h.size() - (this.f + this.e);
    }

    public final int b(byte[] arr_b, int v, int v1) {
        int v2;
        for(v2 = v1; v2 > 0; v2 -= v3) {
            this.a();
            if(this.c == null) {
                break;
            }
            int v3 = Math.min(this.d - this.e, v2);
            if(arr_b != null) {
                this.c.copyTo(arr_b, this.e, v, v3);
                v += v3;
            }
            this.e += v3;
        }
        return v1 - v2;
    }

    @Override
    public void mark(int v) {
        this.g = this.f + this.e;
    }

    @Override
    public boolean markSupported() {
        return true;
    }

    @Override
    public int read() {
        this.a();
        LeafByteString byteString$LeafByteString0 = this.c;
        if(byteString$LeafByteString0 == null) {
            return -1;
        }
        int v = this.e;
        this.e = v + 1;
        return byteString$LeafByteString0.byteAt(v) & 0xFF;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        arr_b.getClass();
        if(v < 0 || v1 < 0 || v1 > arr_b.length - v) {
            throw new IndexOutOfBoundsException();
        }
        int v2 = this.b(arr_b, v, v1);
        return v2 != 0 || v1 <= 0 && this.h.size() - (this.f + this.e) != 0 ? v2 : -1;
    }

    @Override
    public void reset() {
        __monitor_enter(this);
        try {
            d2 d20 = new d2(this.h);
            this.b = d20;
            LeafByteString byteString$LeafByteString0 = d20.next();
            this.c = byteString$LeafByteString0;
            this.d = byteString$LeafByteString0.size();
            this.e = 0;
            this.f = 0;
            this.b(null, 0, this.g);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public long skip(long v) {
        if(v < 0L) {
            throw new IndexOutOfBoundsException();
        }
        if(v > 0x7FFFFFFFL) {
            v = 0x7FFFFFFFL;
        }
        return (long)this.b(null, 0, ((int)v));
    }
}

