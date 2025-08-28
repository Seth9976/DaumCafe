package androidx.datastore.preferences.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;

public final class u extends OutputStream {
    public final int b;
    public final ArrayList c;
    public int d;
    public byte[] e;
    public int f;
    public static final byte[] g;

    static {
        u.g = new byte[0];
    }

    public u(int v) {
        super();
        if(v < 0) {
            throw new IllegalArgumentException("Buffer size < 0");
        }
        this.b = v;
        this.c = new ArrayList();
        this.e = new byte[v];
    }

    public final void a(int v) {
        LiteralByteString byteString$LiteralByteString0 = new LiteralByteString(this.e);
        this.c.add(byteString$LiteralByteString0);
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
            arrayList0.add(new LiteralByteString(this.e));
            this.e = u.g;
        }
        else if(v > 0) {
            arrayList0.add(new LiteralByteString(Arrays.copyOf(arr_b, v)));
        }
        this.d += this.f;
        this.f = 0;
    }

    public void reset() {
        __monitor_enter(this);
        try {
            this.c.clear();
            this.d = 0;
            this.f = 0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public int size() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.d + this.f;
    }

    public ByteString toByteString() {
        ByteString byteString0;
        __monitor_enter(this);
        try {
            this.b();
            byteString0 = ByteString.copyFrom(this.c);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return byteString0;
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

    public void writeTo(OutputStream outputStream0) {
        int v1;
        byte[] arr_b;
        ByteString[] arr_byteString;
        __monitor_enter(this);
        try {
            arr_byteString = (ByteString[])this.c.toArray(new ByteString[0]);
            arr_b = this.e;
            v1 = this.f;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        for(int v = 0; v < arr_byteString.length; ++v) {
            arr_byteString[v].writeTo(outputStream0);
        }
        outputStream0.write(Arrays.copyOf(arr_b, v1));
    }
}

