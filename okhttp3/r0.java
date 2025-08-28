package okhttp3;

import U7.l;
import Zd.c;
import ge.s;
import java.net.Proxy;
import java.net.ProxySelector;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import ke.e;
import ke.f;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import okhttp3.internal.connection.r;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

public final class r0 {
    public int A;
    public int B;
    public long C;
    public r D;
    public L a;
    public B b;
    public final ArrayList c;
    public final ArrayList d;
    public S e;
    public boolean f;
    public d g;
    public boolean h;
    public boolean i;
    public J j;
    public m k;
    public O l;
    public Proxy m;
    public ProxySelector n;
    public d o;
    public SocketFactory p;
    public SSLSocketFactory q;
    public X509TrustManager r;
    public List s;
    public List t;
    public HostnameVerifier u;
    public CertificatePinner v;
    public e w;
    public int x;
    public int y;
    public int z;

    public final r0 -addInterceptor(l l0) {
        A.checkNotNullParameter(l0, "block");
        return this.addInterceptor(new p0(l0));
    }

    public final r0 -addNetworkInterceptor(l l0) {
        A.checkNotNullParameter(l0, "block");
        return this.addNetworkInterceptor(new q0(l0));
    }

    public r0() {
        super();
        this.a = new L();
        this.b = new B();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = c.asFactory(T.NONE);
        this.f = true;
        this.g = d.NONE;
        this.h = true;
        this.i = true;
        this.j = J.NO_COOKIES;
        this.l = O.SYSTEM;
        this.o = d.NONE;
        SocketFactory socketFactory0 = SocketFactory.getDefault();
        A.checkNotNullExpressionValue(socketFactory0, "getDefault()");
        this.p = socketFactory0;
        this.s = t0.Companion.getDEFAULT_CONNECTION_SPECS$okhttp();
        this.t = t0.Companion.getDEFAULT_PROTOCOLS$okhttp();
        this.u = f.INSTANCE;
        this.v = CertificatePinner.DEFAULT;
        this.y = 10000;
        this.z = 10000;
        this.A = 10000;
        this.C = 0x400L;
    }

    public r0(t0 t00) {
        A.checkNotNullParameter(t00, "okHttpClient");
        this();
        this.a = t00.dispatcher();
        this.b = t00.connectionPool();
        n0.addAll(this.c, t00.interceptors());
        n0.addAll(this.d, t00.networkInterceptors());
        this.e = t00.eventListenerFactory();
        this.f = t00.retryOnConnectionFailure();
        this.g = t00.authenticator();
        this.h = t00.followRedirects();
        this.i = t00.followSslRedirects();
        this.j = t00.cookieJar();
        this.k = t00.cache();
        this.l = t00.dns();
        this.m = t00.proxy();
        this.n = t00.proxySelector();
        this.o = t00.proxyAuthenticator();
        this.p = t00.socketFactory();
        this.q = t0.access$getSslSocketFactoryOrNull$p(t00);
        this.r = t00.x509TrustManager();
        this.s = t00.connectionSpecs();
        this.t = t00.protocols();
        this.u = t00.hostnameVerifier();
        this.v = t00.certificatePinner();
        this.w = t00.certificateChainCleaner();
        this.x = t00.callTimeoutMillis();
        this.y = t00.connectTimeoutMillis();
        this.z = t00.readTimeoutMillis();
        this.A = t00.writeTimeoutMillis();
        this.B = t00.pingIntervalMillis();
        this.C = t00.minWebSocketMessageToCompress();
        this.D = t00.getRouteDatabase();
    }

    public final r0 addInterceptor(h0 h00) {
        A.checkNotNullParameter(h00, "interceptor");
        this.c.add(h00);
        return this;
    }

    public final r0 addNetworkInterceptor(h0 h00) {
        A.checkNotNullParameter(h00, "interceptor");
        this.d.add(h00);
        return this;
    }

    public final r0 authenticator(d d0) {
        A.checkNotNullParameter(d0, "authenticator");
        this.g = d0;
        return this;
    }

    public final t0 build() {
        return new t0(this);
    }

    public final r0 cache(m m0) {
        this.k = m0;
        return this;
    }

    public final r0 callTimeout(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        this.x = c.checkDuration("timeout", v, timeUnit0);
        return this;
    }

    @IgnoreJRERequirement
    public final r0 callTimeout(Duration duration0) {
        A.checkNotNullParameter(duration0, "duration");
        this.callTimeout(duration0.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }

    public final r0 certificatePinner(CertificatePinner certificatePinner0) {
        A.checkNotNullParameter(certificatePinner0, "certificatePinner");
        if(!A.areEqual(certificatePinner0, this.v)) {
            this.D = null;
        }
        this.v = certificatePinner0;
        return this;
    }

    public final r0 connectTimeout(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        this.y = c.checkDuration("timeout", v, timeUnit0);
        return this;
    }

    @IgnoreJRERequirement
    public final r0 connectTimeout(Duration duration0) {
        A.checkNotNullParameter(duration0, "duration");
        this.connectTimeout(duration0.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }

    public final r0 connectionPool(B b0) {
        A.checkNotNullParameter(b0, "connectionPool");
        this.b = b0;
        return this;
    }

    public final r0 connectionSpecs(List list0) {
        A.checkNotNullParameter(list0, "connectionSpecs");
        if(!A.areEqual(list0, this.s)) {
            this.D = null;
        }
        this.s = c.toImmutableList(list0);
        return this;
    }

    public final r0 cookieJar(J j0) {
        A.checkNotNullParameter(j0, "cookieJar");
        this.j = j0;
        return this;
    }

    public final r0 dispatcher(L l0) {
        A.checkNotNullParameter(l0, "dispatcher");
        this.a = l0;
        return this;
    }

    public final r0 dns(O o0) {
        A.checkNotNullParameter(o0, "dns");
        if(!A.areEqual(o0, this.l)) {
            this.D = null;
        }
        this.l = o0;
        return this;
    }

    public final r0 eventListener(T t0) {
        A.checkNotNullParameter(t0, "eventListener");
        this.e = c.asFactory(t0);
        return this;
    }

    public final r0 eventListenerFactory(S s0) {
        A.checkNotNullParameter(s0, "eventListenerFactory");
        this.e = s0;
        return this;
    }

    public final r0 followRedirects(boolean z) {
        this.h = z;
        return this;
    }

    public final r0 followSslRedirects(boolean z) {
        this.i = z;
        return this;
    }

    public final d getAuthenticator$okhttp() {
        return this.g;
    }

    public final m getCache$okhttp() {
        return this.k;
    }

    public final int getCallTimeout$okhttp() {
        return this.x;
    }

    public final e getCertificateChainCleaner$okhttp() {
        return this.w;
    }

    public final CertificatePinner getCertificatePinner$okhttp() {
        return this.v;
    }

    public final int getConnectTimeout$okhttp() {
        return this.y;
    }

    public final B getConnectionPool$okhttp() {
        return this.b;
    }

    public final List getConnectionSpecs$okhttp() {
        return this.s;
    }

    public final J getCookieJar$okhttp() {
        return this.j;
    }

    public final L getDispatcher$okhttp() {
        return this.a;
    }

    public final O getDns$okhttp() {
        return this.l;
    }

    public final S getEventListenerFactory$okhttp() {
        return this.e;
    }

    public final boolean getFollowRedirects$okhttp() {
        return this.h;
    }

    public final boolean getFollowSslRedirects$okhttp() {
        return this.i;
    }

    public final HostnameVerifier getHostnameVerifier$okhttp() {
        return this.u;
    }

    public final List getInterceptors$okhttp() {
        return this.c;
    }

    public final long getMinWebSocketMessageToCompress$okhttp() {
        return this.C;
    }

    public final List getNetworkInterceptors$okhttp() {
        return this.d;
    }

    public final int getPingInterval$okhttp() {
        return this.B;
    }

    public final List getProtocols$okhttp() {
        return this.t;
    }

    public final Proxy getProxy$okhttp() {
        return this.m;
    }

    public final d getProxyAuthenticator$okhttp() {
        return this.o;
    }

    public final ProxySelector getProxySelector$okhttp() {
        return this.n;
    }

    public final int getReadTimeout$okhttp() {
        return this.z;
    }

    public final boolean getRetryOnConnectionFailure$okhttp() {
        return this.f;
    }

    public final r getRouteDatabase$okhttp() {
        return this.D;
    }

    public final SocketFactory getSocketFactory$okhttp() {
        return this.p;
    }

    public final SSLSocketFactory getSslSocketFactoryOrNull$okhttp() {
        return this.q;
    }

    public final int getWriteTimeout$okhttp() {
        return this.A;
    }

    public final X509TrustManager getX509TrustManagerOrNull$okhttp() {
        return this.r;
    }

    public final r0 hostnameVerifier(HostnameVerifier hostnameVerifier0) {
        A.checkNotNullParameter(hostnameVerifier0, "hostnameVerifier");
        if(!A.areEqual(hostnameVerifier0, this.u)) {
            this.D = null;
        }
        this.u = hostnameVerifier0;
        return this;
    }

    public final List interceptors() {
        return this.c;
    }

    public final r0 minWebSocketMessageToCompress(long v) {
        if(v < 0L) {
            throw new IllegalArgumentException(B.e.m(v, "minWebSocketMessageToCompress must be positive: ").toString());
        }
        this.C = v;
        return this;
    }

    public final List networkInterceptors() {
        return this.d;
    }

    public final r0 pingInterval(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        this.B = c.checkDuration("interval", v, timeUnit0);
        return this;
    }

    @IgnoreJRERequirement
    public final r0 pingInterval(Duration duration0) {
        A.checkNotNullParameter(duration0, "duration");
        this.pingInterval(duration0.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }

    public final r0 protocols(List list0) {
        A.checkNotNullParameter(list0, "protocols");
        List list1 = s0.toMutableList(list0);
        Protocol protocol0 = Protocol.H2_PRIOR_KNOWLEDGE;
        if(!list1.contains(protocol0) && !list1.contains(Protocol.HTTP_1_1)) {
            throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + list1).toString());
        }
        if(list1.contains(protocol0) && list1.size() > 1) {
            throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + list1).toString());
        }
        if(list1.contains(Protocol.HTTP_1_0)) {
            throw new IllegalArgumentException(("protocols must not contain http/1.0: " + list1).toString());
        }
        A.checkNotNull(list1, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
        if(list1.contains(null)) {
            throw new IllegalArgumentException("protocols must not contain null");
        }
        list1.remove(Protocol.SPDY_3);
        if(!A.areEqual(list1, this.t)) {
            this.D = null;
        }
        List list2 = Collections.unmodifiableList(list1);
        A.checkNotNullExpressionValue(list2, "unmodifiableList(protocolsCopy)");
        this.t = list2;
        return this;
    }

    public final r0 proxy(Proxy proxy0) {
        if(!A.areEqual(proxy0, this.m)) {
            this.D = null;
        }
        this.m = proxy0;
        return this;
    }

    public final r0 proxyAuthenticator(d d0) {
        A.checkNotNullParameter(d0, "proxyAuthenticator");
        if(!A.areEqual(d0, this.o)) {
            this.D = null;
        }
        this.o = d0;
        return this;
    }

    public final r0 proxySelector(ProxySelector proxySelector0) {
        A.checkNotNullParameter(proxySelector0, "proxySelector");
        if(!A.areEqual(proxySelector0, this.n)) {
            this.D = null;
        }
        this.n = proxySelector0;
        return this;
    }

    public final r0 readTimeout(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        this.z = c.checkDuration("timeout", v, timeUnit0);
        return this;
    }

    @IgnoreJRERequirement
    public final r0 readTimeout(Duration duration0) {
        A.checkNotNullParameter(duration0, "duration");
        this.readTimeout(duration0.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }

    public final r0 retryOnConnectionFailure(boolean z) {
        this.f = z;
        return this;
    }

    public final void setAuthenticator$okhttp(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.g = d0;
    }

    public final void setCache$okhttp(m m0) {
        this.k = m0;
    }

    public final void setCallTimeout$okhttp(int v) {
        this.x = v;
    }

    public final void setCertificateChainCleaner$okhttp(e e0) {
        this.w = e0;
    }

    public final void setCertificatePinner$okhttp(CertificatePinner certificatePinner0) {
        A.checkNotNullParameter(certificatePinner0, "<set-?>");
        this.v = certificatePinner0;
    }

    public final void setConnectTimeout$okhttp(int v) {
        this.y = v;
    }

    public final void setConnectionPool$okhttp(B b0) {
        A.checkNotNullParameter(b0, "<set-?>");
        this.b = b0;
    }

    public final void setConnectionSpecs$okhttp(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.s = list0;
    }

    public final void setCookieJar$okhttp(J j0) {
        A.checkNotNullParameter(j0, "<set-?>");
        this.j = j0;
    }

    public final void setDispatcher$okhttp(L l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.a = l0;
    }

    public final void setDns$okhttp(O o0) {
        A.checkNotNullParameter(o0, "<set-?>");
        this.l = o0;
    }

    public final void setEventListenerFactory$okhttp(S s0) {
        A.checkNotNullParameter(s0, "<set-?>");
        this.e = s0;
    }

    public final void setFollowRedirects$okhttp(boolean z) {
        this.h = z;
    }

    public final void setFollowSslRedirects$okhttp(boolean z) {
        this.i = z;
    }

    public final void setHostnameVerifier$okhttp(HostnameVerifier hostnameVerifier0) {
        A.checkNotNullParameter(hostnameVerifier0, "<set-?>");
        this.u = hostnameVerifier0;
    }

    public final void setMinWebSocketMessageToCompress$okhttp(long v) {
        this.C = v;
    }

    public final void setPingInterval$okhttp(int v) {
        this.B = v;
    }

    public final void setProtocols$okhttp(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.t = list0;
    }

    public final void setProxy$okhttp(Proxy proxy0) {
        this.m = proxy0;
    }

    public final void setProxyAuthenticator$okhttp(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.o = d0;
    }

    public final void setProxySelector$okhttp(ProxySelector proxySelector0) {
        this.n = proxySelector0;
    }

    public final void setReadTimeout$okhttp(int v) {
        this.z = v;
    }

    public final void setRetryOnConnectionFailure$okhttp(boolean z) {
        this.f = z;
    }

    public final void setRouteDatabase$okhttp(r r0) {
        this.D = r0;
    }

    public final void setSocketFactory$okhttp(SocketFactory socketFactory0) {
        A.checkNotNullParameter(socketFactory0, "<set-?>");
        this.p = socketFactory0;
    }

    public final void setSslSocketFactoryOrNull$okhttp(SSLSocketFactory sSLSocketFactory0) {
        this.q = sSLSocketFactory0;
    }

    public final void setWriteTimeout$okhttp(int v) {
        this.A = v;
    }

    public final void setX509TrustManagerOrNull$okhttp(X509TrustManager x509TrustManager0) {
        this.r = x509TrustManager0;
    }

    public final r0 socketFactory(SocketFactory socketFactory0) {
        A.checkNotNullParameter(socketFactory0, "socketFactory");
        if(socketFactory0 instanceof SSLSocketFactory) {
            throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
        }
        if(!A.areEqual(socketFactory0, this.p)) {
            this.D = null;
        }
        this.p = socketFactory0;
        return this;
    }

    @kotlin.f
    public final r0 sslSocketFactory(SSLSocketFactory sSLSocketFactory0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        if(!A.areEqual(sSLSocketFactory0, this.q)) {
            this.D = null;
        }
        this.q = sSLSocketFactory0;
        ge.r r0 = s.Companion;
        X509TrustManager x509TrustManager0 = r0.get().trustManager(sSLSocketFactory0);
        if(x509TrustManager0 == null) {
            throw new IllegalStateException("Unable to extract the trust manager on " + r0.get() + ", sslSocketFactory is " + sSLSocketFactory0.getClass());
        }
        this.r = x509TrustManager0;
        s s0 = r0.get();
        X509TrustManager x509TrustManager1 = this.r;
        A.checkNotNull(x509TrustManager1);
        this.w = s0.buildCertificateChainCleaner(x509TrustManager1);
        return this;
    }

    public final r0 sslSocketFactory(SSLSocketFactory sSLSocketFactory0, X509TrustManager x509TrustManager0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        if(!A.areEqual(sSLSocketFactory0, this.q) || !A.areEqual(x509TrustManager0, this.r)) {
            this.D = null;
        }
        this.q = sSLSocketFactory0;
        this.w = e.Companion.get(x509TrustManager0);
        this.r = x509TrustManager0;
        return this;
    }

    public final r0 writeTimeout(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        this.A = c.checkDuration("timeout", v, timeUnit0);
        return this;
    }

    @IgnoreJRERequirement
    public final r0 writeTimeout(Duration duration0) {
        A.checkNotNullParameter(duration0, "duration");
        this.writeTimeout(duration0.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }
}

