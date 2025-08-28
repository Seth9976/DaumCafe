package le;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import okio.i;
import okio.l;
import okio.n;

public final class q implements Closeable {
    public final boolean b;
    public final n c;
    public final p d;
    public final boolean e;
    public final boolean f;
    public boolean g;
    public int h;
    public long i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final l m;
    public final l n;
    public c o;
    public final byte[] p;
    public final i q;

    public q(boolean z, n n0, p p0, boolean z1, boolean z2) {
        A.checkNotNullParameter(n0, "source");
        A.checkNotNullParameter(p0, "frameCallback");
        super();
        this.b = z;
        this.c = n0;
        this.d = p0;
        this.e = z1;
        this.f = z2;
        this.m = new l();
        this.n = new l();
        i i0 = null;
        this.p = z ? null : new byte[4];
        if(!z) {
            i0 = new i();
        }
        this.q = i0;
    }

    public final void a() {
        String s;
        int v2;
        long v = this.i;
        l l0 = this.m;
        if(Long.compare(v, 0L) > 0) {
            this.c.readFully(l0, v);
            if(!this.b) {
                A.checkNotNull(this.q);
                l0.readAndWriteUnsafe(this.q);
                this.q.seek(0L);
                A.checkNotNull(this.p);
                o.INSTANCE.toggleMask(this.q, this.p);
                this.q.close();
            }
        }
        p p0 = this.d;
        switch(this.h) {
            case 8: {
                long v1 = l0.size();
                if(v1 == 1L) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if(v1 == 0L) {
                    v2 = 1005;
                    s = "";
                }
                else {
                    v2 = l0.readShort();
                    s = l0.readUtf8();
                    String s1 = o.INSTANCE.closeCodeExceptionMessage(v2);
                    if(s1 != null) {
                        throw new ProtocolException(s1);
                    }
                }
                ((le.l)p0).onReadClose(v2, s);
                this.g = true;
                return;
            }
            case 9: {
                ((le.l)p0).onReadPing(l0.readByteString());
                return;
            }
            case 10: {
                ((le.l)p0).onReadPong(l0.readByteString());
                return;
            }
            default: {
                throw new ProtocolException("Unknown control opcode: " + Zd.c.toHexString(this.h));
            }
        }
    }

    public final void b() {
        boolean z4;
        int v1;
        if(this.g) {
            throw new IOException("closed");
        }
        n n0 = this.c;
        long v = n0.timeout().timeoutNanos();
        n0.timeout().clearTimeout();
        try {
            v1 = Zd.c.and(n0.readByte(), ((byte)0xFF));
        }
        catch(Throwable throwable0) {
            n0.timeout().timeout(v, TimeUnit.NANOSECONDS);
            throw throwable0;
        }
        n0.timeout().timeout(v, TimeUnit.NANOSECONDS);
        this.h = v1 & 15;
        boolean z = false;
        boolean z1 = (v1 & 0x80) != 0;
        this.j = z1;
        boolean z2 = (v1 & 8) != 0;
        this.k = z2;
        if(z2 && !z1) {
            throw new ProtocolException("Control frames must be final.");
        }
        boolean z3 = (v1 & 0x40) != 0;
        if((v1 & 15) == 1 || (v1 & 15) == 2) {
            if(z3) {
                if(!this.e) {
                    throw new ProtocolException("Unexpected rsv1 flag");
                }
                z4 = true;
            }
            else {
                z4 = false;
            }
            this.l = z4;
        }
        else if(z3) {
            throw new ProtocolException("Unexpected rsv1 flag");
        }
        if((v1 & 0x20) != 0) {
            throw new ProtocolException("Unexpected rsv2 flag");
        }
        if((v1 & 16) != 0) {
            throw new ProtocolException("Unexpected rsv3 flag");
        }
        int v2 = Zd.c.and(n0.readByte(), ((byte)0xFF));
        if((v2 & 0x80) != 0) {
            z = true;
        }
        boolean z5 = this.b;
        if(z == z5) {
            throw new ProtocolException((z5 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked."));
        }
        this.i = (long)(v2 & 0x7F);
        if(((long)(v2 & 0x7F)) == 0x7EL) {
            this.i = (long)Zd.c.and(n0.readShort(), ((short)0xFFFF));
        }
        else if(((long)(v2 & 0x7F)) == 0x7FL) {
            long v3 = n0.readLong();
            this.i = v3;
            if(v3 < 0L) {
                throw new ProtocolException("Frame length 0x" + Zd.c.toHexString(this.i) + " > 0x7FFFFFFFFFFFFFFF");
            }
        }
        if(this.k && this.i > 0x7DL) {
            throw new ProtocolException("Control frame must be less than 125B.");
        }
        if(z) {
            A.checkNotNull(this.p);
            n0.readFully(this.p);
        }
    }

    @Override
    public void close() {
        c c0 = this.o;
        if(c0 != null) {
            c0.close();
        }
    }

    public final n getSource() {
        return this.c;
    }

    public final void processNextFrame() {
        this.b();
        if(this.k) {
            this.a();
            return;
        }
        int v = this.h;
        if(v != 1 && v != 2) {
            throw new ProtocolException("Unknown opcode: " + Zd.c.toHexString(v));
        }
        while(!this.g) {
            long v1 = this.i;
            l l0 = this.n;
            if(Long.compare(v1, 0L) > 0) {
                this.c.readFully(l0, v1);
                if(!this.b) {
                    A.checkNotNull(this.q);
                    l0.readAndWriteUnsafe(this.q);
                    this.q.seek(l0.size() - this.i);
                    A.checkNotNull(this.p);
                    o.INSTANCE.toggleMask(this.q, this.p);
                    this.q.close();
                }
            }
            if(!this.j) {
                while(!this.g) {
                    this.b();
                    if(!this.k) {
                        break;
                    }
                    this.a();
                }
                if(this.h != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + Zd.c.toHexString(this.h));
                }
                continue;
            }
            if(this.l) {
                c c0 = this.o;
                if(c0 == null) {
                    c0 = new c(this.f);
                    this.o = c0;
                }
                c0.inflate(l0);
            }
            p p0 = this.d;
            if(v == 1) {
                ((le.l)p0).onReadMessage(l0.readUtf8());
                return;
            }
            ((le.l)p0).onReadMessage(l0.readByteString());
            return;
        }
        throw new IOException("closed");
    }
}

