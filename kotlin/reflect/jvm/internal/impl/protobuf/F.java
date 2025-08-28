package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;

public final class f extends OutputStream {
    public final int b;
    public final ArrayList c;
    public int d;
    public byte[] e;
    public int f;
    public static final byte[] g;

    static {
        f.g = new byte[0];
    }

    public f() {
        super();
        this.b = 0x80;
        this.c = new ArrayList();
        this.e = new byte[0x80];
    }

    public final void a(int v) {
        C c0 = new C(this.e);
        this.c.add(c0);
        int v1 = this.d + this.e.length;
        this.d = v1;
        this.e = new byte[Math.max(this.b, Math.max(v, v1 >>> 1))];
        this.f = 0;
    }

    public final void b() {
        int v = this.f;
        byte[] arr_b = this.e;
        ArrayList arrayList0 = this.c;
        if(v >= arr_b.length) {
            arrayList0.add(new C(this.e));
            this.e = f.g;
        }
        else if(v > 0) {
            byte[] arr_b1 = new byte[v];
            System.arraycopy(arr_b, 0, arr_b1, 0, Math.min(arr_b.length, v));
            arrayList0.add(new C(arr_b1));
        }
        this.d += this.f;
        this.f = 0;
    }

    public int size() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.d + this.f;
    }

    public g toByteString() {
        g g0;
        __monitor_enter(this);
        try {
            this.b();
            g0 = g.copyFrom(this.c);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return g0;
    }

    @Override
    public String toString() {
        return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
    }

    @Override
    public void write(int v) {
        __monitor_enter(this);
        try {
            if(this.f == this.e.length) {
                this.a(1);
            }
            int v1 = this.f;
            this.f = v1 + 1;
            this.e[v1] = (byte)v;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        __monitor_enter(this);
        try {
            byte[] arr_b1 = this.e;
            int v2 = this.f;
            if(v1 <= arr_b1.length - v2) {
                System.arraycopy(arr_b, v, arr_b1, v2, v1);
                this.f += v1;
            }
            else {
                int v3 = arr_b1.length - v2;
                System.arraycopy(arr_b, v, arr_b1, v2, v3);
                int v4 = v1 - v3;
                this.a(v4);
                System.arraycopy(arr_b, v + v3, this.e, 0, v4);
                this.f = v4;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

