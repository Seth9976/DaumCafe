package retrofit2;

import B.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import jeb.synthetic.TWR;
import net.daum.android.cafe.widget.errorlayout.d;
import okhttp3.B0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.U;
import okhttp3.X;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.internal.connection.j;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.q;
import okhttp3.r;
import okhttp3.t0;
import okhttp3.v0;
import okhttp3.w0;
import okio.l;

public final class H implements h {
    public final c0 b;
    public final Object[] c;
    public final q d;
    public final s e;
    public volatile boolean f;
    public r g;
    public Throwable h;
    public boolean i;

    public H(c0 c00, Object[] arr_object, q q0, s s0) {
        super();
        this.b = c00;
        this.c = arr_object;
        this.d = q0;
        this.e = s0;
    }

    public final r a() {
        d0 d00;
        c0 c00 = this.b;
        Object[] arr_object = this.c;
        int v = arr_object.length;
        m0[] arr_m0 = c00.j;
        if(v == arr_m0.length) {
            a0 a00 = new a0(c00.c, c00.b, c00.d, c00.e, c00.f, c00.g, c00.h, c00.i);
            if(c00.k) {
                --v;
            }
            ArrayList arrayList0 = new ArrayList(v);
            for(int v1 = 0; v1 < v; ++v1) {
                arrayList0.add(arr_object[v1]);
                arr_m0[v1].a(a00, arr_object[v1]);
            }
            b0 b00 = a00.d;
            if(b00 == null) {
                d0 d01 = a00.b;
                d00 = d01.resolve(a00.c);
                if(d00 == null) {
                    throw new IllegalArgumentException("Malformed URL. Base: " + d01 + ", Relative: " + a00.c);
                }
            }
            else {
                d00 = b00.build();
            }
            B0 b01 = a00.k;
            if(b01 == null) {
                U u0 = a00.j;
                if(u0 == null) {
                    k0 k00 = a00.i;
                    if(k00 != null) {
                        b01 = k00.build();
                    }
                    else if(a00.h) {
                        b01 = B0.create(null, new byte[0]);
                    }
                }
                else {
                    b01 = u0.build();
                }
            }
            j0 j00 = a00.g;
            X x0 = a00.f;
            if(j00 != null) {
                if(b01 == null) {
                    x0.add("Content-Type", j00.toString());
                }
                else {
                    b01 = new Z(b01, j00);
                }
            }
            v0 v00 = a00.e.url(d00).headers(x0.build()).method(a00.a, b01);
            y y0 = new y(c00.a, arrayList0);
            w0 w00 = v00.tag(y.class, y0).build();
            r r0 = ((t0)this.d).newCall(w00);
            if(r0 == null) {
                throw new NullPointerException("Call.Factory returned null.");
            }
            return r0;
        }
        StringBuilder stringBuilder0 = d.f(v, "Argument count (", ") doesn\'t match expected count (");
        throw new IllegalArgumentException(e.l(arr_m0.length, ")", stringBuilder0));
    }

    public final r b() {
        r r0 = this.g;
        if(r0 != null) {
            return r0;
        }
        Throwable throwable0 = this.h;
        if(throwable0 != null) {
            if(throwable0 instanceof IOException) {
                throw (IOException)throwable0;
            }
            if(throwable0 instanceof RuntimeException) {
                throw (RuntimeException)throwable0;
            }
            throw (Error)throwable0;
        }
        try {
            r r1 = this.a();
            this.g = r1;
            return r1;
        }
        catch(RuntimeException | Error | IOException runtimeException0) {
            m0.n(runtimeException0);
            this.h = runtimeException0;
            throw runtimeException0;
        }
    }

    public final retrofit2.d0 c(D0 d00) {
        retrofit2.d0 d02;
        H0 h00 = d00.body();
        D0 d01 = d00.newBuilder().body(new G(h00.contentType(), h00.contentLength())).build();
        int v = d01.code();
        if(v >= 200 && v < 300) {
            if(v != 204 && v != 205) {
                F f0 = new F(h00);
                try {
                    return retrofit2.d0.success(this.e.convert(f0), d01);
                }
                catch(RuntimeException runtimeException0) {
                    IOException iOException0 = f0.e;
                    if(iOException0 == null) {
                        throw runtimeException0;
                    }
                    throw iOException0;
                }
            }
            h00.close();
            return retrofit2.d0.success(null, d01);
        }
        try {
            l l0 = new l();
            h00.source().readAll(l0);
            d02 = retrofit2.d0.error(H0.create(h00.contentType(), h00.contentLength(), l0), d01);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(h00, throwable0);
            throw throwable0;
        }
        h00.close();
        return d02;
    }

    @Override  // retrofit2.h
    public void cancel() {
        this.f = true;
        __monitor_enter(this);
        r r0 = this.g;
        __monitor_exit(this);
        if(r0 != null) {
            ((j)r0).cancel();
        }
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public H clone() {
        return new H(this.b, this.c, this.d, this.e);
    }

    @Override  // retrofit2.h
    public h clone() {
        return this.clone();
    }

    @Override  // retrofit2.h
    public void enqueue(k k0) {
        Throwable throwable1;
        r r0;
        Objects.requireNonNull(k0, "callback == null");
        __monitor_enter(this);
        try {
            if(this.i) {
                throw new IllegalStateException("Already executed.");
            }
            this.i = true;
            r0 = this.g;
            throwable1 = this.h;
            if(r0 == null && throwable1 == null) {
                try {
                    r r1 = this.a();
                    this.g = r1;
                    r0 = r1;
                }
                catch(Throwable throwable1) {
                    m0.n(throwable1);
                    this.h = throwable1;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(throwable1 != null) {
            k0.onFailure(this, throwable1);
            return;
        }
        if(this.f) {
            ((j)r0).cancel();
        }
        ((j)r0).enqueue(new D(this, k0));
    }

    @Override  // retrofit2.h
    public retrofit2.d0 execute() {
        r r0;
        __monitor_enter(this);
        try {
            if(this.i) {
                throw new IllegalStateException("Already executed.");
            }
            this.i = true;
            r0 = this.b();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(this.f) {
            ((j)r0).cancel();
        }
        return this.c(((j)r0).execute());
    }

    @Override  // retrofit2.h
    public boolean isCanceled() {
        boolean z = true;
        if(this.f) {
            return true;
        }
        __monitor_enter(this);
        try {
            if(this.g == null || !((j)this.g).isCanceled()) {
                z = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z;
    }

    @Override  // retrofit2.h
    public boolean isExecuted() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.i;
    }

    @Override  // retrofit2.h
    public w0 request() {
        w0 w00;
        __monitor_enter(this);
        try {
            try {
                w00 = ((j)this.b()).request();
            }
            catch(IOException iOException0) {
                throw new RuntimeException("Unable to create request.", iOException0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return w00;
    }

    @Override  // retrofit2.h
    public okio.j0 timeout() {
        okio.j0 j00;
        __monitor_enter(this);
        try {
            try {
                j00 = ((j)this.b()).timeout();
            }
            catch(IOException iOException0) {
                throw new RuntimeException("Unable to create call.", iOException0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return j00;
    }
}

