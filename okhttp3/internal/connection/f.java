package okhttp3.internal.connection;

import Zd.c;
import ce.i;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.jvm.internal.A;
import okhttp3.I0;
import okhttp3.T;
import okhttp3.a;
import okhttp3.d0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.t0;

public final class f {
    public final q a;
    public final a b;
    public final j c;
    public final T d;
    public t e;
    public u f;
    public int g;
    public int h;
    public int i;
    public I0 j;

    public f(q q0, a a0, j j0, T t0) {
        A.checkNotNullParameter(q0, "connectionPool");
        A.checkNotNullParameter(a0, "address");
        A.checkNotNullParameter(j0, "call");
        A.checkNotNullParameter(t0, "eventListener");
        super();
        this.a = q0;
        this.b = a0;
        this.c = j0;
        this.d = t0;
    }

    public final n a(int v, int v1, int v2, int v3, boolean z, boolean z1) {
        Socket socket0;
        List list0;
        while(!this.c.isCanceled()) {
            n n0 = this.c.getConnection();
            boolean z2 = true;
            if(n0 == null) {
            label_20:
                this.g = 0;
                this.h = 0;
                this.i = 0;
                if(this.a.callAcquirePooledConnection(this.b, this.c, null, false)) {
                    n0 = this.c.getConnection();
                    A.checkNotNull(n0);
                    this.d.connectionAcquired(this.c, n0);
                }
                else {
                    I0 i00 = this.j;
                    if(i00 == null) {
                        t t0 = this.e;
                        if(t0 != null) {
                            A.checkNotNull(t0);
                            if(t0.hasNext()) {
                                t t1 = this.e;
                                A.checkNotNull(t1);
                                i00 = t1.next();
                                list0 = null;
                                goto label_58;
                            }
                        }
                        u u0 = this.f;
                        if(u0 == null) {
                            r r0 = this.c.getClient().getRouteDatabase();
                            u0 = new u(this.b, r0, this.c, this.d);
                            this.f = u0;
                        }
                        t t2 = u0.next();
                        this.e = t2;
                        list0 = t2.getRoutes();
                        if(this.c.isCanceled()) {
                            throw new IOException("Canceled");
                        }
                        if(this.a.callAcquirePooledConnection(this.b, this.c, list0, false)) {
                            n0 = this.c.getConnection();
                            A.checkNotNull(n0);
                            this.d.connectionAcquired(this.c, n0);
                            goto label_84;
                        }
                        else {
                            i00 = t2.next();
                        }
                    }
                    else {
                        A.checkNotNull(i00);
                        this.j = null;
                        list0 = null;
                    }
                label_58:
                    n0 = new n(this.a, i00);
                    this.c.setConnectionToCancel(n0);
                    try {
                        n0.connect(v, v1, v2, v3, z, this.c, this.d);
                    }
                    catch(Throwable throwable1) {
                        this.c.setConnectionToCancel(null);
                        throw throwable1;
                    }
                    this.c.setConnectionToCancel(null);
                    this.c.getClient().getRouteDatabase().connected(n0.route());
                    if(this.a.callAcquirePooledConnection(this.b, this.c, list0, true)) {
                        n n1 = this.c.getConnection();
                        A.checkNotNull(n1);
                        this.j = i00;
                        c.closeQuietly(n0.socket());
                        this.d.connectionAcquired(this.c, n1);
                        n0 = n1;
                    }
                    else {
                        __monitor_enter(n0);
                        try {
                            this.a.put(n0);
                            this.c.acquireConnectionNoEvents(n0);
                        }
                        catch(Throwable throwable2) {
                            __monitor_exit(n0);
                            throw throwable2;
                        }
                        __monitor_exit(n0);
                        this.d.connectionAcquired(this.c, n0);
                    }
                }
            }
            else {
                __monitor_enter(n0);
                try {
                    socket0 = n0.getNoNewExchanges() || !this.sameHostAndPort(n0.route().address().url()) ? this.c.releaseConnectionNoEvents$okhttp() : null;
                }
                catch(Throwable throwable0) {
                    __monitor_exit(n0);
                    throw throwable0;
                }
                __monitor_exit(n0);
                if(this.c.getConnection() == null) {
                    if(socket0 != null) {
                        c.closeQuietly(socket0);
                    }
                    this.d.connectionReleased(this.c, n0);
                    goto label_20;
                }
                else if(socket0 != null) {
                    throw new IllegalStateException("Check failed.");
                }
            }
        label_84:
            if(n0.isHealthy(z1)) {
                return n0;
            }
            n0.noNewExchanges$okhttp();
            if(this.j == null && !(this.e == null ? true : this.e.hasNext())) {
                u u1 = this.f;
                if(u1 != null) {
                    z2 = u1.hasNext();
                }
                if(!z2) {
                    throw new IOException("exhausted all routes");
                }
            }
        }
        throw new IOException("Canceled");
    }

    public final ce.f find(t0 t00, i i0) {
        A.checkNotNullParameter(t00, "client");
        A.checkNotNullParameter(i0, "chain");
        try {
            return this.a(i0.getConnectTimeoutMillis$okhttp(), i0.getReadTimeoutMillis$okhttp(), i0.getWriteTimeoutMillis$okhttp(), t00.pingIntervalMillis(), t00.retryOnConnectionFailure(), !A.areEqual(i0.getRequest$okhttp().method(), "GET")).newCodec$okhttp(t00, i0);
        }
        catch(RouteException routeException0) {
            this.trackFailure(routeException0.getLastConnectException());
            throw routeException0;
        }
        catch(IOException iOException0) {
            this.trackFailure(iOException0);
            throw new RouteException(iOException0);
        }
    }

    public final a getAddress$okhttp() {
        return this.b;
    }

    public final boolean retryAfterFailure() {
        I0 i00 = null;
        int v = this.g;
        if(v == 0 && this.h == 0 && this.i == 0) {
            return false;
        }
        if(this.j != null) {
            return true;
        }
        if(v <= 1 && this.h <= 1 && this.i <= 0) {
            n n0 = this.c.getConnection();
            if(n0 != null) {
                __monitor_enter(n0);
                try {
                    if(n0.getRouteFailureCount$okhttp() == 0) {
                        if(c.canReuseConnectionFor(n0.route().address().url(), this.b.url())) {
                            i00 = n0.route();
                        }
                        goto label_17;
                    }
                    else {
                        goto label_19;
                    }
                    goto label_20;
                }
                catch(Throwable throwable0) {
                    __monitor_exit(n0);
                    throw throwable0;
                }
            label_17:
                __monitor_exit(n0);
                goto label_20;
            label_19:
                __monitor_exit(n0);
            }
        }
    label_20:
        if(i00 != null) {
            this.j = i00;
            return true;
        }
        if(this.e != null && this.e.hasNext()) {
            return true;
        }
        return this.f == null ? true : this.f.hasNext();
    }

    public final boolean sameHostAndPort(d0 d00) {
        A.checkNotNullParameter(d00, "url");
        d0 d01 = this.b.url();
        return d00.port() == d01.port() && A.areEqual(d00.host(), d01.host());
    }

    public final void trackFailure(IOException iOException0) {
        A.checkNotNullParameter(iOException0, "e");
        this.j = null;
        if(iOException0 instanceof StreamResetException && ((StreamResetException)iOException0).errorCode == ErrorCode.REFUSED_STREAM) {
            ++this.g;
            return;
        }
        if(iOException0 instanceof ConnectionShutdownException) {
            ++this.h;
            return;
        }
        ++this.i;
    }
}

