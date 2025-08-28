package ce;

import Zd.c;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy.Type;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;
import okhttp3.B0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.I0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.e;
import okhttp3.internal.connection.j;
import okhttp3.internal.connection.n;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.t0;
import okhttp3.v0;
import okhttp3.w0;

public final class m implements h0 {
    public static final l Companion;
    public final t0 a;

    static {
        m.Companion = new l(null);
    }

    public m(t0 t00) {
        A.checkNotNullParameter(t00, "client");
        super();
        this.a = t00;
    }

    public final w0 a(D0 d00, e e0) {
        I0 i00;
        w0 w00 = null;
        if(e0 == null) {
            i00 = null;
        }
        else {
            n n0 = e0.getConnection$okhttp();
            i00 = n0 == null ? null : n0.route();
        }
        int v = d00.code();
        String s = d00.request().method();
        boolean z = false;
        t0 t00 = this.a;
        if(v != 307 && v != 308) {
            switch(v) {
                case 401: {
                    return t00.authenticator().authenticate(i00, d00);
                label_37:
                    if(v != 300 && v != 301 && v != 302 && v != 303) {
                        return null;
                    }
                    break;
                }
                case 407: {
                    A.checkNotNull(i00);
                    if(i00.proxy().type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    return t00.proxyAuthenticator().authenticate(i00, d00);
                }
                case 408: {
                    if(!t00.retryOnConnectionFailure()) {
                        return null;
                    }
                    boolean z1 = d00.request().body() == null;
                    D0 d01 = d00.priorResponse();
                    if(d01 != null && d01.code() == 408) {
                        return null;
                    }
                    return m.c(d00, 0) <= 0 ? d00.request() : null;
                }
                case 421: {
                    boolean z2 = d00.request().body() == null;
                    if(e0 != null && e0.isCoalescedConnection$okhttp()) {
                        e0.getConnection$okhttp().noCoalescedConnections$okhttp();
                        return d00.request();
                    }
                    return null;
                }
                case 503: {
                    D0 d02 = d00.priorResponse();
                    if(d02 != null && d02.code() == 503) {
                        return null;
                    }
                    return m.c(d00, 0x7FFFFFFF) == 0 ? d00.request() : null;
                }
                default: {
                    goto label_37;
                }
            }
        }
        if(t00.followRedirects()) {
            String s1 = D0.header$default(d00, "Location", null, 2, null);
            if(s1 != null) {
                d0 d03 = d00.request().url().resolve(s1);
                if(d03 != null && (A.areEqual(d03.scheme(), d00.request().url().scheme()) || t00.followSslRedirects())) {
                    v0 v00 = d00.request().newBuilder();
                    if(h.permitsRequestBody(s)) {
                        int v1 = d00.code();
                        h h0 = h.INSTANCE;
                        if(h0.redirectsWithBody(s) || (v1 == 307 || v1 == 308)) {
                            z = true;
                        }
                        if(!h0.redirectsToGet(s) || (v1 == 307 || v1 == 308)) {
                            if(z) {
                                w00 = d00.request().body();
                            }
                            v00.method(s, ((B0)w00));
                        }
                        else {
                            v00.method("GET", null);
                        }
                        if(!z) {
                            v00.removeHeader("Transfer-Encoding");
                            v00.removeHeader("Content-Length");
                            v00.removeHeader("Content-Type");
                        }
                    }
                    if(!c.canReuseConnectionFor(d00.request().url(), d03)) {
                        v00.removeHeader("Authorization");
                    }
                    return v00.url(d03).build();
                }
            }
        }
        return null;
    }

    public final boolean b(IOException iOException0, j j0, w0 w00, boolean z) {
        if(!this.a.retryOnConnectionFailure()) {
            return false;
        }
        if(z) {
            boolean z1 = w00.body() == null;
            if(iOException0 instanceof FileNotFoundException) {
                return false;
            }
        }
        if(!(iOException0 instanceof ProtocolException)) {
            if(iOException0 instanceof InterruptedIOException) {
                return !(iOException0 instanceof SocketTimeoutException) || z ? false : j0.retryAfterFailure();
            }
            return (!(iOException0 instanceof SSLHandshakeException) || !(iOException0.getCause() instanceof CertificateException)) && !(iOException0 instanceof SSLPeerUnverifiedException) ? j0.retryAfterFailure() : false;
        }
        return false;
    }

    public static int c(D0 d00, int v) {
        String s = D0.header$default(d00, "Retry-After", null, 2, null);
        if(s == null) {
            return v;
        }
        if(new Regex("\\d+").matches(s)) {
            Integer integer0 = Integer.valueOf(s);
            A.checkNotNullExpressionValue(integer0, "valueOf(header)");
            return integer0.intValue();
        }
        return 0x7FFFFFFF;
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        w0 w01;
        D0 d01;
        A.checkNotNullParameter(e00, "chain");
        i i0 = (i)e00;
        w0 w00 = i0.getRequest$okhttp();
        j j0 = i0.getCall$okhttp();
        List list0 = kotlin.collections.h0.emptyList();
        int v = 0;
        D0 d00 = null;
    alab1:
        while(true) {
            boolean z = true;
            while(true) {
                j0.enterNetworkInterceptorExchange(w00, z);
                if(j0.isCanceled()) {
                    throw new IOException("Canceled");
                }
                try {
                    try {
                        d01 = i0.proceed(w00);
                        goto label_24;
                    }
                    catch(RouteException routeException0) {
                        if(!this.b(routeException0.getLastConnectException(), j0, w00, false)) {
                            throw c.withSuppressed(routeException0.getFirstConnectException(), list0);
                        }
                        list0 = s0.plus(list0, routeException0.getFirstConnectException());
                    }
                    catch(IOException iOException0) {
                        if(!this.b(iOException0, j0, w00, !(iOException0 instanceof ConnectionShutdownException))) {
                            throw c.withSuppressed(iOException0, list0);
                        }
                        list0 = s0.plus(list0, iOException0);
                    }
                }
                catch(Throwable throwable0) {
                    break alab1;
                }
                j0.exitNetworkInterceptorExchange$okhttp(true);
                z = false;
                continue;
            label_24:
                if(d00 != null) {
                    try {
                        d01 = d01.newBuilder().priorResponse(d00.newBuilder().body(null).build()).build();
                    label_26:
                        d00 = d01;
                        e e0 = j0.getInterceptorScopedExchange$okhttp();
                        w01 = this.a(d00, e0);
                        if(w01 == null) {
                            if(e0 != null && e0.isDuplex$okhttp()) {
                                j0.timeoutEarlyExit();
                            }
                            goto label_32;
                        }
                        goto label_34;
                    }
                    catch(Throwable throwable0) {
                        break alab1;
                    }
                }
                goto label_26;
            label_32:
                j0.exitNetworkInterceptorExchange$okhttp(false);
                return d00;
                try {
                label_34:
                    boolean z1 = w01.body() == null;
                    H0 h00 = d00.body();
                    if(h00 != null) {
                        c.closeQuietly(h00);
                    }
                }
                catch(Throwable throwable0) {
                    break alab1;
                }
                ++v;
                if(v <= 20) {
                    j0.exitNetworkInterceptorExchange$okhttp(true);
                    w00 = w01;
                    break;
                }
                try {
                    throw new ProtocolException("Too many follow-up requests: " + v);
                }
                catch(Throwable throwable0) {
                }
                break alab1;
            }
        }
        j0.exitNetworkInterceptorExchange$okhttp(true);
        throw throwable0;
    }
}

