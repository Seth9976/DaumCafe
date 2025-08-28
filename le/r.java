package le;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.A;
import okio.ByteString;
import okio.i;
import okio.l;
import okio.m;

public final class r implements Closeable {
    public final boolean b;
    public final m c;
    public final Random d;
    public final boolean e;
    public final boolean f;
    public final long g;
    public final l h;
    public final l i;
    public boolean j;
    public a k;
    public final byte[] l;
    public final i m;

    public r(boolean z, m m0, Random random0, boolean z1, boolean z2, long v) {
        A.checkNotNullParameter(m0, "sink");
        A.checkNotNullParameter(random0, "random");
        super();
        this.b = z;
        this.c = m0;
        this.d = random0;
        this.e = z1;
        this.f = z2;
        this.g = v;
        this.h = new l();
        this.i = m0.getBuffer();
        i i0 = null;
        this.l = z ? new byte[4] : null;
        if(z) {
            i0 = new i();
        }
        this.m = i0;
    }

    public final void a(int v, ByteString byteString0) {
        if(this.j) {
            throw new IOException("closed");
        }
        int v1 = byteString0.size();
        if(((long)v1) > 0x7DL) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        l l0 = this.i;
        l0.writeByte(v | 0x80);
        if(this.b) {
            l0.writeByte(v1 | 0x80);
            byte[] arr_b = this.l;
            A.checkNotNull(arr_b);
            this.d.nextBytes(arr_b);
            l0.write(arr_b);
            if(v1 > 0) {
                l0.write(byteString0);
                A.checkNotNull(this.m);
                l0.readAndWriteUnsafe(this.m);
                this.m.seek(l0.size());
                o.INSTANCE.toggleMask(this.m, arr_b);
                this.m.close();
            }
        }
        else {
            l0.writeByte(v1);
            l0.write(byteString0);
        }
        this.c.flush();
    }

    @Override
    public void close() {
        a a0 = this.k;
        if(a0 != null) {
            a0.close();
        }
    }

    public final Random getRandom() {
        return this.d;
    }

    public final m getSink() {
        return this.c;
    }

    public final void writeClose(int v, ByteString byteString0) {
        ByteString byteString1 = ByteString.EMPTY;
        if(v != 0 || byteString0 != null) {
            if(v != 0) {
                o.INSTANCE.validateCloseCode(v);
            }
            l l0 = new l();
            l0.writeShort(v);
            if(byteString0 != null) {
                l0.write(byteString0);
            }
            byteString1 = l0.readByteString();
        }
        try {
            this.a(8, byteString1);
            this.j = true;
        }
        catch(Throwable throwable0) {
            this.j = true;
            throw throwable0;
        }
    }

    public final void writeMessageFrame(int v, ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "data");
        if(this.j) {
            throw new IOException("closed");
        }
        l l0 = this.h;
        l0.write(byteString0);
        int v1 = v | 0x80;
        if(this.e && ((long)byteString0.size()) >= this.g) {
            a a0 = this.k;
            if(a0 == null) {
                a0 = new a(this.f);
                this.k = a0;
            }
            a0.deflate(l0);
            v1 = v | 0xC0;
        }
        long v2 = l0.size();
        l l1 = this.i;
        l1.writeByte(v1);
        boolean z = this.b;
        if(v2 <= 0x7DL) {
            l1.writeByte((z ? 0x80 : 0) | ((int)v2));
        }
        else if(v2 <= 0xFFFFL) {
            l1.writeByte((z ? 0x80 : 0) | 0x7E);
            l1.writeShort(((int)v2));
        }
        else {
            l1.writeByte((z ? 0x80 : 0) | 0x7F);
            l1.writeLong(v2);
        }
        if(z) {
            byte[] arr_b = this.l;
            A.checkNotNull(arr_b);
            this.d.nextBytes(arr_b);
            l1.write(arr_b);
            if(v2 > 0L) {
                A.checkNotNull(this.m);
                l0.readAndWriteUnsafe(this.m);
                this.m.seek(0L);
                o.INSTANCE.toggleMask(this.m, arr_b);
                this.m.close();
            }
        }
        l1.write(l0, v2);
        this.c.emit();
    }

    public final void writePing(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "payload");
        this.a(9, byteString0);
    }

    public final void writePong(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "payload");
        this.a(10, byteString0);
    }
}

