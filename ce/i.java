package ce;

import Zd.c;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import okhttp3.D0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.internal.connection.e;
import okhttp3.internal.connection.j;
import okhttp3.r;
import okhttp3.w0;

public final class i implements e0 {
    public final j a;
    public final List b;
    public final int c;
    public final e d;
    public final w0 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public i(j j0, List list0, int v, e e0, w0 w00, int v1, int v2, int v3) {
        A.checkNotNullParameter(j0, "call");
        A.checkNotNullParameter(list0, "interceptors");
        A.checkNotNullParameter(w00, "request");
        super();
        this.a = j0;
        this.b = list0;
        this.c = v;
        this.d = e0;
        this.e = w00;
        this.f = v1;
        this.g = v2;
        this.h = v3;
    }

    @Override  // okhttp3.e0
    public r call() {
        return this.a;
    }

    @Override  // okhttp3.e0
    public int connectTimeoutMillis() {
        return this.f;
    }

    @Override  // okhttp3.e0
    public okhttp3.A connection() {
        e e0 = this.d;
        return e0 != null ? e0.getConnection$okhttp() : null;
    }

    public final i copy$okhttp(int v, e e0, w0 w00, int v1, int v2, int v3) {
        A.checkNotNullParameter(w00, "request");
        return new i(this.a, this.b, v, e0, w00, v1, v2, v3);
    }

    public static i copy$okhttp$default(i i0, int v, e e0, w0 w00, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = i0.c;
        }
        if((v4 & 2) != 0) {
            e0 = i0.d;
        }
        if((v4 & 4) != 0) {
            w00 = i0.e;
        }
        if((v4 & 8) != 0) {
            v1 = i0.f;
        }
        if((v4 & 16) != 0) {
            v2 = i0.g;
        }
        if((v4 & 0x20) != 0) {
            v3 = i0.h;
        }
        return i0.copy$okhttp(v, e0, w00, v1, v2, v3);
    }

    public final j getCall$okhttp() {
        return this.a;
    }

    public final int getConnectTimeoutMillis$okhttp() {
        return this.f;
    }

    public final e getExchange$okhttp() {
        return this.d;
    }

    public final int getReadTimeoutMillis$okhttp() {
        return this.g;
    }

    public final w0 getRequest$okhttp() {
        return this.e;
    }

    public final int getWriteTimeoutMillis$okhttp() {
        return this.h;
    }

    @Override  // okhttp3.e0
    public D0 proceed(w0 w00) {
        A.checkNotNullParameter(w00, "request");
        List list0 = this.b;
        int v = this.c;
        if(v >= list0.size()) {
            throw new IllegalStateException("Check failed.");
        }
        ++this.i;
        e e0 = this.d;
        if(e0 != null) {
            if(!e0.getFinder$okhttp().sameHostAndPort(w00.url())) {
                throw new IllegalStateException(("network interceptor " + list0.get(v - 1) + " must retain the same host and port").toString());
            }
            if(this.i != 1) {
                throw new IllegalStateException(("network interceptor " + list0.get(v - 1) + " must call proceed() exactly once").toString());
            }
        }
        i i0 = i.copy$okhttp$default(this, v + 1, null, w00, 0, 0, 0, 58, null);
        h0 h00 = (h0)list0.get(v);
        D0 d00 = h00.intercept(i0);
        if(d00 == null) {
            throw new NullPointerException("interceptor " + h00 + " returned null");
        }
        if(e0 != null && v + 1 < list0.size() && i0.i != 1) {
            throw new IllegalStateException(("network interceptor " + h00 + " must call proceed() exactly once").toString());
        }
        if(d00.body() == null) {
            throw new IllegalStateException(("interceptor " + h00 + " returned a response with no body").toString());
        }
        return d00;
    }

    @Override  // okhttp3.e0
    public int readTimeoutMillis() {
        return this.g;
    }

    @Override  // okhttp3.e0
    public w0 request() {
        return this.e;
    }

    @Override  // okhttp3.e0
    public e0 withConnectTimeout(int v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        if(this.d != null) {
            throw new IllegalStateException("Timeouts can\'t be adjusted in a network interceptor");
        }
        return i.copy$okhttp$default(this, 0, null, null, c.checkDuration("connectTimeout", ((long)v), timeUnit0), 0, 0, 55, null);
    }

    @Override  // okhttp3.e0
    public e0 withReadTimeout(int v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        if(this.d != null) {
            throw new IllegalStateException("Timeouts can\'t be adjusted in a network interceptor");
        }
        return i.copy$okhttp$default(this, 0, null, null, 0, c.checkDuration("readTimeout", ((long)v), timeUnit0), 0, 0x2F, null);
    }

    @Override  // okhttp3.e0
    public e0 withWriteTimeout(int v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        if(this.d != null) {
            throw new IllegalStateException("Timeouts can\'t be adjusted in a network interceptor");
        }
        return i.copy$okhttp$default(this, 0, null, null, 0, 0, c.checkDuration("writeTimeout", ((long)v), timeUnit0), 0x1F, null);
    }

    @Override  // okhttp3.e0
    public int writeTimeoutMillis() {
        return this.h;
    }
}

