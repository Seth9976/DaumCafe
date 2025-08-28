package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

public final class k1 extends InputStream {
    public final Iterator b;
    public ByteBuffer c;
    public final int d;
    public int e;
    public int f;
    public boolean g;
    public byte[] h;
    public int i;
    public long j;

    public k1(Iterable iterable0) {
        super();
        this.b = iterable0.iterator();
        this.d = 0;
        for(Object object0: iterable0) {
            ByteBuffer byteBuffer0 = (ByteBuffer)object0;
            ++this.d;
        }
        this.e = -1;
        if(!this.a()) {
            this.c = j1.EMPTY_BYTE_BUFFER;
            this.e = 0;
            this.f = 0;
            this.j = 0L;
        }
    }

    public final boolean a() {
        ++this.e;
        Iterator iterator0 = this.b;
        if(!iterator0.hasNext()) {
            return false;
        }
        Object object0 = iterator0.next();
        this.c = (ByteBuffer)object0;
        this.f = ((ByteBuffer)object0).position();
        if(this.c.hasArray()) {
            this.g = true;
            this.h = this.c.array();
            this.i = this.c.arrayOffset();
            return true;
        }
        this.g = false;
        this.j = D2.b(this.c);
        this.h = null;
        return true;
    }

    public final void b(int v) {
        int v1 = this.f + v;
        this.f = v1;
        if(v1 == this.c.limit()) {
            this.a();
        }
    }

    @Override
    public int read() {
        if(this.e == this.d) {
            return -1;
        }
        if(this.g) {
            int v = this.h[this.f + this.i] & 0xFF;
            this.b(1);
            return v;
        }
        int v1 = D2.c.getByte(((long)this.f) + this.j);
        this.b(1);
        return v1 & 0xFF;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        if(this.e == this.d) {
            return -1;
        }
        int v2 = this.f;
        int v3 = this.c.limit() - v2;
        if(v1 > v3) {
            v1 = v3;
        }
        if(this.g) {
            System.arraycopy(this.h, v2 + this.i, arr_b, v, v1);
            this.b(v1);
            return v1;
        }
        int v4 = this.c.position();
        this.c.position(this.f);
        this.c.get(arr_b, v, v1);
        this.c.position(v4);
        this.b(v1);
        return v1;
    }
}

