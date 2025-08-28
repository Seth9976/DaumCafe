package okhttp3;

import Zd.c;
import be.k;
import ge.s;
import ie.a;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import ke.e;
import kotlin.f;
import kotlin.jvm.internal.A;
import le.l;
import okhttp3.internal.connection.j;
import okhttp3.internal.connection.r;

public final class t0 implements Cloneable, K0, q {
    public final int A;
    public final int B;
    public final int C;
    public static final s0 Companion;
    public final long D;
    public final r E;
    public static final List F;
    public static final List G;
    public final L b;
    public final B c;
    public final List d;
    public final List e;
    public final S f;
    public final boolean g;
    public final d h;
    public final boolean i;
    public final boolean j;
    public final J k;
    public final m l;
    public final O m;
    public final Proxy n;
    public final ProxySelector o;
    public final d p;
    public final SocketFactory q;
    public final SSLSocketFactory r;
    public final X509TrustManager s;
    public final List t;
    public final List u;
    public final HostnameVerifier v;
    public final CertificatePinner w;
    public final e x;
    public final int y;
    public final int z;

    @f
    public final d -deprecated_authenticator() {
        return this.h;
    }

    @f
    public final m -deprecated_cache() {
        return this.l;
    }

    @f
    public final int -deprecated_callTimeoutMillis() {
        return this.y;
    }

    @f
    public final CertificatePinner -deprecated_certificatePinner() {
        return this.w;
    }

    @f
    public final int -deprecated_connectTimeoutMillis() {
        return this.z;
    }

    @f
    public final B -deprecated_connectionPool() {
        return this.c;
    }

    @f
    public final List -deprecated_connectionSpecs() {
        return this.t;
    }

    @f
    public final J -deprecated_cookieJar() {
        return this.k;
    }

    @f
    public final L -deprecated_dispatcher() {
        return this.b;
    }

    @f
    public final O -deprecated_dns() {
        return this.m;
    }

    @f
    public final S -deprecated_eventListenerFactory() {
        return this.f;
    }

    @f
    public final boolean -deprecated_followRedirects() {
        return this.i;
    }

    @f
    public final boolean -deprecated_followSslRedirects() {
        return this.j;
    }

    @f
    public final HostnameVerifier -deprecated_hostnameVerifier() {
        return this.v;
    }

    @f
    public final List -deprecated_interceptors() {
        return this.d;
    }

    @f
    public final List -deprecated_networkInterceptors() {
        return this.e;
    }

    @f
    public final int -deprecated_pingIntervalMillis() {
        return this.C;
    }

    @f
    public final List -deprecated_protocols() {
        return this.u;
    }

    @f
    public final Proxy -deprecated_proxy() {
        return this.n;
    }

    @f
    public final d -deprecated_proxyAuthenticator() {
        return this.p;
    }

    @f
    public final ProxySelector -deprecated_proxySelector() {
        return this.o;
    }

    @f
    public final int -deprecated_readTimeoutMillis() {
        return this.A;
    }

    @f
    public final boolean -deprecated_retryOnConnectionFailure() {
        return this.g;
    }

    @f
    public final SocketFactory -deprecated_socketFactory() {
        return this.q;
    }

    @f
    public final SSLSocketFactory -deprecated_sslSocketFactory() {
        return this.sslSocketFactory();
    }

    @f
    public final int -deprecated_writeTimeoutMillis() {
        return this.B;
    }

    static {
        t0.Companion = new s0(null);
        t0.F = c.immutableListOf(new Protocol[]{Protocol.HTTP_2, Protocol.HTTP_1_1});
        t0.G = c.immutableListOf(new E[]{E.MODERN_TLS, E.CLEARTEXT});
    }

    public t0() {
        this(new r0());
    }

    public t0(r0 r00) {
        A.checkNotNullParameter(r00, "builder");
        ProxySelector proxySelector0;
        super();
        this.b = r00.getDispatcher$okhttp();
        this.c = r00.getConnectionPool$okhttp();
        this.d = c.toImmutableList(r00.getInterceptors$okhttp());
        this.e = c.toImmutableList(r00.getNetworkInterceptors$okhttp());
        this.f = r00.getEventListenerFactory$okhttp();
        this.g = r00.getRetryOnConnectionFailure$okhttp();
        this.h = r00.getAuthenticator$okhttp();
        this.i = r00.getFollowRedirects$okhttp();
        this.j = r00.getFollowSslRedirects$okhttp();
        this.k = r00.getCookieJar$okhttp();
        this.l = r00.getCache$okhttp();
        this.m = r00.getDns$okhttp();
        this.n = r00.getProxy$okhttp();
        if(r00.getProxy$okhttp() == null) {
            proxySelector0 = r00.getProxySelector$okhttp() == null ? ProxySelector.getDefault() : r00.getProxySelector$okhttp();
            if(proxySelector0 == null) {
                proxySelector0 = a.INSTANCE;
            }
        }
        else {
            proxySelector0 = a.INSTANCE;
        }
        this.o = proxySelector0;
        this.p = r00.getProxyAuthenticator$okhttp();
        this.q = r00.getSocketFactory$okhttp();
        List list0 = r00.getConnectionSpecs$okhttp();
        this.t = list0;
        this.u = r00.getProtocols$okhttp();
        this.v = r00.getHostnameVerifier$okhttp();
        this.y = r00.getCallTimeout$okhttp();
        this.z = r00.getConnectTimeout$okhttp();
        this.A = r00.getReadTimeout$okhttp();
        this.B = r00.getWriteTimeout$okhttp();
        this.C = r00.getPingInterval$okhttp();
        this.D = r00.getMinWebSocketMessageToCompress$okhttp();
        this.E = r00.getRouteDatabase$okhttp() == null ? new r() : r00.getRouteDatabase$okhttp();
        if(list0 instanceof Collection && list0.isEmpty()) {
        label_62:
            this.r = null;
            this.x = null;
            this.s = null;
            this.w = CertificatePinner.DEFAULT;
        }
        else {
            Iterator iterator0 = list0.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_62;
                }
                Object object0 = iterator0.next();
                if(((E)object0).isTls()) {
                    if(r00.getSslSocketFactoryOrNull$okhttp() == null) {
                        X509TrustManager x509TrustManager1 = s.Companion.get().platformTrustManager();
                        this.s = x509TrustManager1;
                        s s0 = s.Companion.get();
                        A.checkNotNull(x509TrustManager1);
                        this.r = s0.newSslSocketFactory(x509TrustManager1);
                        A.checkNotNull(x509TrustManager1);
                        e e1 = e.Companion.get(x509TrustManager1);
                        this.x = e1;
                        A.checkNotNull(e1);
                        this.w = r00.getCertificatePinner$okhttp().withCertificateChainCleaner$okhttp(e1);
                    }
                    else {
                        this.r = r00.getSslSocketFactoryOrNull$okhttp();
                        e e0 = r00.getCertificateChainCleaner$okhttp();
                        A.checkNotNull(e0);
                        this.x = e0;
                        X509TrustManager x509TrustManager0 = r00.getX509TrustManagerOrNull$okhttp();
                        A.checkNotNull(x509TrustManager0);
                        this.s = x509TrustManager0;
                        A.checkNotNull(e0);
                        this.w = r00.getCertificatePinner$okhttp().withCertificateChainCleaner$okhttp(e0);
                    }
                    break;
                }
            }
        }
        List list1 = this.d;
        A.checkNotNull(list1, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if(list1.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + list1).toString());
        }
        List list2 = this.e;
        A.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if(list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + list2).toString());
        }
        Iterable iterable0 = this.t;
        X509TrustManager x509TrustManager2 = this.s;
        e e2 = this.x;
        SSLSocketFactory sSLSocketFactory0 = this.r;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object1: iterable0) {
                if(!((E)object1).isTls()) {
                    continue;
                }
                if(sSLSocketFactory0 == null) {
                    throw new IllegalStateException("sslSocketFactory == null");
                }
                if(e2 == null) {
                    throw new IllegalStateException("certificateChainCleaner == null");
                }
                if(x509TrustManager2 == null) {
                    throw new IllegalStateException("x509TrustManager == null");
                }
                return;
            }
        }
        if(sSLSocketFactory0 != null || e2 != null || x509TrustManager2 != null || !A.areEqual(this.w, CertificatePinner.DEFAULT)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public static final List access$getDEFAULT_CONNECTION_SPECS$cp() {
        return t0.G;
    }

    public static final List access$getDEFAULT_PROTOCOLS$cp() {
        return t0.F;
    }

    public static final SSLSocketFactory access$getSslSocketFactoryOrNull$p(t0 t00) {
        return t00.r;
    }

    public final d authenticator() {
        return this.h;
    }

    public final m cache() {
        return this.l;
    }

    public final int callTimeoutMillis() {
        return this.y;
    }

    public final e certificateChainCleaner() {
        return this.x;
    }

    public final CertificatePinner certificatePinner() {
        return this.w;
    }

    @Override
    public Object clone() {
        return super.clone();
    }

    public final int connectTimeoutMillis() {
        return this.z;
    }

    public final B connectionPool() {
        return this.c;
    }

    public final List connectionSpecs() {
        return this.t;
    }

    public final J cookieJar() {
        return this.k;
    }

    public final L dispatcher() {
        return this.b;
    }

    public final O dns() {
        return this.m;
    }

    public final S eventListenerFactory() {
        return this.f;
    }

    public final boolean followRedirects() {
        return this.i;
    }

    public final boolean followSslRedirects() {
        return this.j;
    }

    public final r getRouteDatabase() {
        return this.E;
    }

    public final HostnameVerifier hostnameVerifier() {
        return this.v;
    }

    public final List interceptors() {
        return this.d;
    }

    public final long minWebSocketMessageToCompress() {
        return this.D;
    }

    public final List networkInterceptors() {
        return this.e;
    }

    public r0 newBuilder() {
        return new r0(this);
    }

    @Override  // okhttp3.q
    public okhttp3.r newCall(w0 w00) {
        A.checkNotNullParameter(w00, "request");
        return new j(this, w00, false);
    }

    @Override  // okhttp3.K0
    public L0 newWebSocket(w0 w00, M0 m00) {
        A.checkNotNullParameter(w00, "request");
        A.checkNotNullParameter(m00, "listener");
        Random random0 = new Random();
        L0 l00 = new l(k.INSTANCE, w00, m00, random0, ((long)this.C), null, this.D);
        ((l)l00).connect(this);
        return l00;
    }

    public final int pingIntervalMillis() {
        return this.C;
    }

    public final List protocols() {
        return this.u;
    }

    public final Proxy proxy() {
        return this.n;
    }

    public final d proxyAuthenticator() {
        return this.p;
    }

    public final ProxySelector proxySelector() {
        return this.o;
    }

    public final int readTimeoutMillis() {
        return this.A;
    }

    public final boolean retryOnConnectionFailure() {
        return this.g;
    }

    public final SocketFactory socketFactory() {
        return this.q;
    }

    public final SSLSocketFactory sslSocketFactory() {
        SSLSocketFactory sSLSocketFactory0 = this.r;
        if(sSLSocketFactory0 == null) {
            throw new IllegalStateException("CLEARTEXT-only client");
        }
        return sSLSocketFactory0;
    }

    public final int writeTimeoutMillis() {
        return this.B;
    }

    public final X509TrustManager x509TrustManager() {
        return this.s;
    }
}

