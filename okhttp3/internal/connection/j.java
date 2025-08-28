package okhttp3.internal.connection;

import Bd.g;
import Zd.c;
import ce.b;
import ce.m;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import okhttp3.CertificatePinner;
import okhttp3.D0;
import okhttp3.T;
import okhttp3.a;
import okhttp3.d0;
import okhttp3.r;
import okhttp3.s;
import okhttp3.t0;
import okhttp3.w0;
import okio.j0;

public final class j implements r {
    public final t0 b;
    public final w0 c;
    public final boolean d;
    public final q e;
    public final T f;
    public final i g;
    public final AtomicBoolean h;
    public Object i;
    public f j;
    public n k;
    public boolean l;
    public e m;
    public boolean n;
    public boolean o;
    public boolean p;
    public volatile boolean q;
    public volatile e r;
    public volatile n s;

    public j(t0 t00, w0 w00, boolean z) {
        A.checkNotNullParameter(t00, "client");
        A.checkNotNullParameter(w00, "originalRequest");
        super();
        this.b = t00;
        this.c = w00;
        this.d = z;
        this.e = t00.connectionPool().getDelegate$okhttp();
        this.f = ((g)t00.eventListenerFactory()).create(this);
        i i0 = new i(this);
        i0.timeout(((long)t00.callTimeoutMillis()), TimeUnit.MILLISECONDS);
        this.g = i0;
        this.h = new AtomicBoolean();
        this.p = true;
    }

    public final IOException a(IOException iOException0) {
        IOException iOException1;
        Socket socket0;
        boolean z = c.assertionsEnabled;
        if(z && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        n n0 = this.k;
        if(n0 != null) {
            if(z && Thread.holdsLock(n0)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + n0);
            }
            __monitor_enter(n0);
            try {
                socket0 = this.releaseConnectionNoEvents$okhttp();
            }
            catch(Throwable throwable0) {
                __monitor_exit(n0);
                throw throwable0;
            }
            __monitor_exit(n0);
            if(this.k == null) {
                if(socket0 != null) {
                    c.closeQuietly(socket0);
                }
                this.f.connectionReleased(this, n0);
            }
            else if(socket0 != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if(this.l) {
            iOException1 = iOException0;
        }
        else if(this.g.exit()) {
            iOException1 = new InterruptedIOException("timeout");
            if(iOException0 != null) {
                iOException1.initCause(iOException0);
            }
        }
        else {
            iOException1 = iOException0;
        }
        if(iOException0 != null) {
            A.checkNotNull(iOException1);
            this.f.callFailed(this, iOException1);
            return iOException1;
        }
        this.f.callEnd(this);
        return iOException1;
    }

    public static final i access$getTimeout$p(j j0) {
        return j0.g;
    }

    // 去混淆评级： 低(40)
    public static final String access$toLoggableString(j j0) {
        return (j0.isCanceled() ? "canceled " : "") + (j0.d ? "web socket" : "call") + " to " + j0.redactedUrl$okhttp();
    }

    public final void acquireConnectionNoEvents(n n0) {
        A.checkNotNullParameter(n0, "connection");
        if(c.assertionsEnabled && !Thread.holdsLock(n0)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + n0);
        }
        if(this.k != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.k = n0;
        n0.getCalls().add(new h(this, this.i));
    }

    @Override  // okhttp3.r
    public void cancel() {
        if(this.q) {
            return;
        }
        this.q = true;
        e e0 = this.r;
        if(e0 != null) {
            e0.cancel();
        }
        n n0 = this.s;
        if(n0 != null) {
            n0.cancel();
        }
        this.f.canceled(this);
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public j clone() {
        return new j(this.b, this.c, this.d);
    }

    @Override  // okhttp3.r
    public r clone() {
        return this.clone();
    }

    @Override  // okhttp3.r
    public void enqueue(s s0) {
        A.checkNotNullParameter(s0, "responseCallback");
        if(!this.h.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.i = ge.s.Companion.get().getStackTraceForCloseable("response.body().close()");
        this.f.callStart(this);
        okhttp3.internal.connection.g g0 = new okhttp3.internal.connection.g(this, s0);
        this.b.dispatcher().enqueue$okhttp(g0);
    }

    public final void enterNetworkInterceptorExchange(w0 w00, boolean z) {
        CertificatePinner certificatePinner0;
        HostnameVerifier hostnameVerifier0;
        SSLSocketFactory sSLSocketFactory0;
        A.checkNotNullParameter(w00, "request");
        if(this.m != null) {
            throw new IllegalStateException("Check failed.");
        }
        __monitor_enter(this);
        try {
            if(this.o) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        if(!this.n) {
            __monitor_exit(this);
            if(z) {
                q q0 = this.e;
                d0 d00 = w00.url();
                t0 t00 = this.b;
                if(d00.isHttps()) {
                    sSLSocketFactory0 = t00.sslSocketFactory();
                    hostnameVerifier0 = t00.hostnameVerifier();
                    certificatePinner0 = t00.certificatePinner();
                }
                else {
                    sSLSocketFactory0 = null;
                    hostnameVerifier0 = null;
                    certificatePinner0 = null;
                }
                this.j = new f(q0, new a(d00.host(), d00.port(), t00.dns(), t00.socketFactory(), sSLSocketFactory0, hostnameVerifier0, certificatePinner0, t00.proxyAuthenticator(), t00.proxy(), t00.protocols(), t00.connectionSpecs(), t00.proxySelector()), this, this.f);
            }
            return;
        }
        try {
            throw new IllegalStateException("Check failed.");
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(this);
        throw throwable0;
    }

    @Override  // okhttp3.r
    public D0 execute() {
        D0 d00;
        t0 t00 = this.b;
        if(!this.h.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.g.enter();
        this.i = ge.s.Companion.get().getStackTraceForCloseable("response.body().close()");
        this.f.callStart(this);
        try {
            t00.dispatcher().executed$okhttp(this);
            d00 = this.getResponseWithInterceptorChain$okhttp();
        }
        catch(Throwable throwable0) {
            t00.dispatcher().finished$okhttp(this);
            throw throwable0;
        }
        t00.dispatcher().finished$okhttp(this);
        return d00;
    }

    public final void exitNetworkInterceptorExchange$okhttp(boolean z) {
        __monitor_enter(this);
        try {
            if(!this.p) {
                throw new IllegalStateException("released");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(z) {
            e e0 = this.r;
            if(e0 != null) {
                e0.detachWithViolence();
            }
        }
        this.m = null;
    }

    public final t0 getClient() {
        return this.b;
    }

    public final n getConnection() {
        return this.k;
    }

    public final n getConnectionToCancel() {
        return this.s;
    }

    public final T getEventListener$okhttp() {
        return this.f;
    }

    public final boolean getForWebSocket() {
        return this.d;
    }

    public final e getInterceptorScopedExchange$okhttp() {
        return this.m;
    }

    public final w0 getOriginalRequest() {
        return this.c;
    }

    public final D0 getResponseWithInterceptorChain$okhttp() {
        D0 d00;
        ArrayList arrayList0 = new ArrayList();
        t0 t00 = this.b;
        n0.addAll(arrayList0, t00.interceptors());
        arrayList0.add(new m(t00));
        arrayList0.add(new ce.a(t00.cookieJar()));
        arrayList0.add(new okhttp3.internal.cache.c(t00.cache()));
        arrayList0.add(okhttp3.internal.connection.a.INSTANCE);
        boolean z = this.d;
        if(!z) {
            n0.addAll(arrayList0, t00.networkInterceptors());
        }
        arrayList0.add(new b(z));
        ce.i i0 = new ce.i(this, arrayList0, 0, null, this.c, t00.connectTimeoutMillis(), t00.readTimeoutMillis(), t00.writeTimeoutMillis());
        boolean z1 = false;
        try {
            d00 = i0.proceed(this.c);
            if(this.isCanceled()) {
                c.closeQuietly(d00);
                throw new IOException("Canceled");
            }
            goto label_29;
        }
        catch(IOException iOException0) {
            try {
                IOException iOException1 = this.noMoreExchanges$okhttp(iOException0);
                A.checkNotNull(iOException1, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOException1;
            }
            catch(Throwable throwable1) {
                throwable0 = throwable1;
                z1 = true;
            }
        }
        catch(Throwable throwable0) {
        }
        if(!z1) {
            this.noMoreExchanges$okhttp(null);
        }
        throw throwable0;
    label_29:
        this.noMoreExchanges$okhttp(null);
        return d00;
    }

    public final e initExchange$okhttp(ce.i i0) {
        A.checkNotNullParameter(i0, "chain");
        __monitor_enter(this);
        try {
            if(!this.p) {
                throw new IllegalStateException("released");
            }
            if(this.o) {
                throw new IllegalStateException("Check failed.");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        if(!this.n) {
            __monitor_exit(this);
            f f0 = this.j;
            A.checkNotNull(f0);
            ce.f f1 = f0.find(this.b, i0);
            e e0 = new e(this, this.f, f0, f1);
            this.m = e0;
            this.r = e0;
            __monitor_enter(this);
            this.n = true;
            this.o = true;
            __monitor_exit(this);
            if(this.q) {
                throw new IOException("Canceled");
            }
            return e0;
        }
        try {
            throw new IllegalStateException("Check failed.");
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(this);
        throw throwable0;
    }

    @Override  // okhttp3.r
    public boolean isCanceled() {
        return this.q;
    }

    @Override  // okhttp3.r
    public boolean isExecuted() {
        return this.h.get();
    }

    public final IOException messageDone$okhttp(e e0, boolean z, boolean z1, IOException iOException0) {
        int v2;
        A.checkNotNullParameter(e0, "exchange");
        if(!A.areEqual(e0, this.r)) {
            return iOException0;
        }
        __monitor_enter(this);
        int v = 0;
        if((!z || !this.n) && (!z1 || !this.o)) {
            v2 = 0;
        }
        else {
            if(z) {
                this.n = false;
            }
            if(z1) {
                this.o = false;
            }
            int v1 = this.n || this.o ? 0 : 1;
            if(!this.n && !this.o && !this.p) {
                v = 1;
            }
            v2 = v;
            v = v1;
        }
        __monitor_exit(this);
        if(v != 0) {
            this.r = null;
            n n0 = this.k;
            if(n0 != null) {
                n0.incrementSuccessCount$okhttp();
            }
        }
        return v2 == 0 ? iOException0 : this.a(iOException0);
    }

    public final IOException noMoreExchanges$okhttp(IOException iOException0) {
        __monitor_enter(this);
        boolean z = false;
        if(this.p) {
            this.p = false;
            if(!this.n && !this.o) {
                z = true;
            }
        }
        __monitor_exit(this);
        return z ? this.a(iOException0) : iOException0;
    }

    public final String redactedUrl$okhttp() {
        return this.c.url().redact();
    }

    public final Socket releaseConnectionNoEvents$okhttp() {
        n n0 = this.k;
        A.checkNotNull(n0);
        if(c.assertionsEnabled && !Thread.holdsLock(n0)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + n0);
        }
        List list0 = n0.getCalls();
        int v = 0;
        Iterator iterator0 = list0.iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                v = -1;
                break;
            }
            Object object0 = iterator0.next();
            if(A.areEqual(((Reference)object0).get(), this)) {
                break;
            }
            ++v;
        }
        if(v == -1) {
            throw new IllegalStateException("Check failed.");
        }
        list0.remove(v);
        this.k = null;
        if(list0.isEmpty()) {
            n0.setIdleAtNs$okhttp(System.nanoTime());
            return this.e.connectionBecameIdle(n0) ? n0.socket() : null;
        }
        return null;
    }

    @Override  // okhttp3.r
    public w0 request() {
        return this.c;
    }

    public final boolean retryAfterFailure() {
        f f0 = this.j;
        A.checkNotNull(f0);
        return f0.retryAfterFailure();
    }

    public final void setConnectionToCancel(n n0) {
        this.s = n0;
    }

    public okio.g timeout() {
        return this.g;
    }

    @Override  // okhttp3.r
    public j0 timeout() {
        return this.timeout();
    }

    public final void timeoutEarlyExit() {
        if(this.l) {
            throw new IllegalStateException("Check failed.");
        }
        this.l = true;
        this.g.exit();
    }
}

