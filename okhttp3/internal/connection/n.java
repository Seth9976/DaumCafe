package okhttp3.internal.connection;

import Zd.c;
import ce.i;
import de.j;
import ee.B;
import ee.K;
import ee.U;
import ee.h;
import ee.l;
import ee.z;
import ge.s;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy.Type;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import ke.f;
import kotlin.text.G;
import le.g;
import okhttp3.A;
import okhttp3.C0;
import okhttp3.CertificatePinner;
import okhttp3.D0;
import okhttp3.E;
import okhttp3.Handshake;
import okhttp3.I0;
import okhttp3.Protocol;
import okhttp3.T;
import okhttp3.a;
import okhttp3.d0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.r;
import okhttp3.t0;
import okhttp3.v0;
import okhttp3.w0;
import okio.N;
import okio.j0;
import okio.m;

public final class n extends l implements A {
    public static final k Companion = null;
    public static final long IDLE_CONNECTION_HEALTHY_NS = 10000000000L;
    public final q a;
    public final I0 b;
    public Socket c;
    public Socket d;
    public Handshake e;
    public Protocol f;
    public z g;
    public okio.n h;
    public m i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    static {
        n.Companion = new k(null);
    }

    public n(q q0, I0 i00) {
        kotlin.jvm.internal.A.checkNotNullParameter(q0, "connectionPool");
        kotlin.jvm.internal.A.checkNotNullParameter(i00, "route");
        super();
        this.a = q0;
        this.b = i00;
        this.o = 1;
        this.p = new ArrayList();
        this.q = 0x7FFFFFFFFFFFFFFFL;
    }

    public final void a(int v, int v1, r r0, T t0) {
        Socket socket0;
        I0 i00 = this.b;
        Proxy proxy0 = i00.proxy();
        a a0 = i00.address();
        Proxy.Type proxy$Type0 = proxy0.type();
        int v2 = proxy$Type0 == null ? -1 : okhttp3.internal.connection.l.$EnumSwitchMapping$0[proxy$Type0.ordinal()];
        if(v2 == 1 || v2 == 2) {
            socket0 = a0.socketFactory().createSocket();
            kotlin.jvm.internal.A.checkNotNull(socket0);
        }
        else {
            socket0 = new Socket(proxy0);
        }
        this.c = socket0;
        t0.connectStart(r0, i00.socketAddress(), proxy0);
        socket0.setSoTimeout(v1);
        try {
            s.Companion.get().connectSocket(socket0, i00.socketAddress(), v);
        }
        catch(ConnectException connectException0) {
            ConnectException connectException1 = new ConnectException("Failed to connect to " + i00.socketAddress());
            connectException1.initCause(connectException0);
            throw connectException1;
        }
        try {
            this.h = N.buffer(N.source(socket0));
            this.i = N.buffer(N.sink(socket0));
        }
        catch(NullPointerException nullPointerException0) {
            if(kotlin.jvm.internal.A.areEqual(nullPointerException0.getMessage(), "throw with null exception")) {
                throw new IOException(nullPointerException0);
            }
        }
    }

    public static final Handshake access$getHandshake$p(n n0) {
        return n0.e;
    }

    public static final void access$setSocket$p(n n0, Socket socket0) {
        n0.d = socket0;
    }

    public final void b(int v, int v1, int v2, r r0, T t0) {
        w0 w02;
        v0 v00 = new v0();
        I0 i00 = this.b;
        w0 w00 = v00.url(i00.address().url()).method("CONNECT", null).header("Host", c.toHostHeader(i00.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header("User-Agent", "okhttp/4.12.0").build();
        w0 w01 = i00.address().proxyAuthenticator().authenticate(i00, new C0().request(w00).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(c.EMPTY_RESPONSE).sentRequestAtMillis(-1L).receivedResponseAtMillis(-1L).header("Proxy-Authenticate", "OkHttp-Preemptive").build());
        if(w01 != null) {
            w00 = w01;
        }
        d0 d00 = w00.url();
        int v3 = 0;
        while(v3 < 21) {
            this.a(v, v1, r0, t0);
            String s = "CONNECT " + c.toHostHeader(d00, true) + " HTTP/1.1";
        alab1:
            while(true) {
                okio.n n0 = this.h;
                kotlin.jvm.internal.A.checkNotNull(n0);
                m m0 = this.i;
                kotlin.jvm.internal.A.checkNotNull(m0);
                j j0 = new j(null, this, n0, m0);
                j0 j00 = n0.timeout();
                TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
                j00.timeout(((long)v1), timeUnit0);
                m0.timeout().timeout(((long)v2), timeUnit0);
                j0.writeRequest(w00.headers(), s);
                j0.finishRequest();
                C0 c00 = j0.readResponseHeaders(false);
                kotlin.jvm.internal.A.checkNotNull(c00);
                D0 d01 = c00.request(w00).build();
                j0.skipConnectBody(d01);
                switch(d01.code()) {
                    case 200: {
                        if(!n0.getBuffer().exhausted() || !m0.getBuffer().exhausted()) {
                            throw new IOException("TLS tunnel buffered too many bytes!");
                        }
                        w00 = null;
                        goto label_38;
                    }
                    case 407: {
                        w02 = i00.address().proxyAuthenticator().authenticate(i00, d01);
                        if(w02 == null) {
                            throw new IOException("Failed to authenticate with proxy");
                        }
                        if(!kotlin.text.N.equals("close", D0.header$default(d01, "Connection", null, 2, null), true)) {
                            break;
                        }
                        break alab1;
                    }
                    default: {
                        throw new IOException("Unexpected response code for CONNECT: " + d01.code());
                    }
                }
                w00 = w02;
            }
            w00 = w02;
        label_38:
            if(w00 == null) {
                break;
            }
            Socket socket0 = this.c;
            if(socket0 != null) {
                c.closeQuietly(socket0);
            }
            this.c = null;
            this.i = null;
            this.h = null;
            t0.connectEnd(r0, i00.socketAddress(), i00.proxy(), null);
            ++v3;
        }
    }

    public final void c(b b0, int v, r r0, T t0) {
        SSLSocket sSLSocket1;
        I0 i00 = this.b;
        if(i00.address().sslSocketFactory() == null) {
            Protocol protocol0 = Protocol.H2_PRIOR_KNOWLEDGE;
            if(i00.address().protocols().contains(protocol0)) {
                this.d = this.c;
                this.f = protocol0;
                this.d(v);
                return;
            }
            this.d = this.c;
            this.f = Protocol.HTTP_1_1;
            return;
        }
        t0.secureConnectStart(r0);
        a a0 = i00.address();
        SSLSocketFactory sSLSocketFactory0 = a0.sslSocketFactory();
        SSLSocket sSLSocket0 = null;
        try {
            kotlin.jvm.internal.A.checkNotNull(sSLSocketFactory0);
            Socket socket0 = sSLSocketFactory0.createSocket(this.c, a0.url().host(), a0.url().port(), true);
            kotlin.jvm.internal.A.checkNotNull(socket0, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            sSLSocket1 = (SSLSocket)socket0;
        }
        catch(Throwable throwable0) {
            goto label_51;
        }
        try {
            E e0 = b0.configureSecureSocket(sSLSocket1);
            if(e0.supportsTlsExtensions()) {
                s.Companion.get().configureTlsExtensions(sSLSocket1, a0.url().host(), a0.protocols());
            }
            sSLSocket1.startHandshake();
            SSLSession sSLSession0 = sSLSocket1.getSession();
            kotlin.jvm.internal.A.checkNotNullExpressionValue(sSLSession0, "sslSocketSession");
            Handshake handshake0 = Handshake.Companion.get(sSLSession0);
            HostnameVerifier hostnameVerifier0 = a0.hostnameVerifier();
            kotlin.jvm.internal.A.checkNotNull(hostnameVerifier0);
            if(!hostnameVerifier0.verify(a0.url().host(), sSLSession0)) {
                List list0 = handshake0.peerCertificates();
                if(list0.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + a0.url().host() + " not verified (no certificates)");
                }
                Object object0 = list0.get(0);
                kotlin.jvm.internal.A.checkNotNull(object0, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                throw new SSLPeerUnverifiedException(G.trimMargin$default(("\n              |Hostname " + a0.url().host() + " not verified:\n              |    certificate: " + CertificatePinner.Companion.pin(((X509Certificate)object0)) + "\n              |    DN: " + ((X509Certificate)object0).getSubjectDN().getName() + "\n              |    subjectAltNames: " + f.INSTANCE.allSubjectAltNames(((X509Certificate)object0)) + "\n              "), null, 1, null));
            }
            CertificatePinner certificatePinner0 = a0.certificatePinner();
            kotlin.jvm.internal.A.checkNotNull(certificatePinner0);
            this.e = new Handshake(handshake0.tlsVersion(), handshake0.cipherSuite(), handshake0.localCertificates(), new RealConnection.connectTls.1(certificatePinner0, handshake0, a0));
            certificatePinner0.check$okhttp(a0.url().host(), new RealConnection.connectTls.2(this));
            if(e0.supportsTlsExtensions()) {
                sSLSocket0 = s.Companion.get().getSelectedProtocol(sSLSocket1);
            }
            this.d = sSLSocket1;
            this.h = N.buffer(N.source(sSLSocket1));
            this.i = N.buffer(N.sink(sSLSocket1));
            this.f = sSLSocket0 == null ? Protocol.HTTP_1_1 : Protocol.Companion.get(((String)sSLSocket0));
            goto label_56;
        }
        catch(Throwable throwable0) {
            sSLSocket0 = sSLSocket1;
        }
    label_51:
        if(sSLSocket0 != null) {
            s.Companion.get().afterHandshake(sSLSocket0);
        }
        if(sSLSocket0 != null) {
            c.closeQuietly(sSLSocket0);
        }
        throw throwable0;
    label_56:
        s.Companion.get().afterHandshake(sSLSocket1);
        t0.secureConnectEnd(r0, this.e);
        if(this.f == Protocol.HTTP_2) {
            this.d(v);
        }
    }

    public final void cancel() {
        Socket socket0 = this.c;
        if(socket0 != null) {
            c.closeQuietly(socket0);
        }
    }

    public final void connect(int v, int v1, int v2, int v3, boolean z, r r0, T t0) {
        kotlin.jvm.internal.A.checkNotNullParameter(r0, "call");
        kotlin.jvm.internal.A.checkNotNullParameter(t0, "eventListener");
        if(this.f != null) {
            throw new IllegalStateException("already connected");
        }
        I0 i00 = this.b;
        List list0 = i00.address().connectionSpecs();
        b b0 = new b(list0);
        if(i00.address().sslSocketFactory() == null) {
            if(!list0.contains(E.CLEARTEXT)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String s = i00.address().url().host();
            if(!s.Companion.get().isCleartextTrafficPermitted(s)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + s + " not permitted by network security policy"));
            }
        }
        else if(i00.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException0 = null;
        while(true) {
            try {
                if(i00.requiresTunnel()) {
                    this.b(v, v1, v2, r0, t0);
                    if(this.c != null) {
                        this.c(b0, v3, r0, t0);
                        t0.connectEnd(r0, i00.socketAddress(), i00.proxy(), this.f);
                        break;
                    }
                    break;
                }
                else {
                    this.a(v, v1, r0, t0);
                }
                this.c(b0, v3, r0, t0);
                t0.connectEnd(r0, i00.socketAddress(), i00.proxy(), this.f);
                break;
            }
            catch(IOException iOException0) {
                Socket socket0 = this.d;
                if(socket0 != null) {
                    c.closeQuietly(socket0);
                }
                Socket socket1 = this.c;
                if(socket1 != null) {
                    c.closeQuietly(socket1);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                t0.connectFailed(r0, i00.socketAddress(), i00.proxy(), null, iOException0);
                if(routeException0 == null) {
                    routeException0 = new RouteException(iOException0);
                }
                else {
                    routeException0.addConnectException(iOException0);
                }
                if(!z || !b0.connectionFailed(iOException0)) {
                    throw routeException0;
                }
            }
        }
        if(i00.requiresTunnel() && this.c == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.q = System.nanoTime();
    }

    public final void connectFailed$okhttp(t0 t00, I0 i00, IOException iOException0) {
        kotlin.jvm.internal.A.checkNotNullParameter(t00, "client");
        kotlin.jvm.internal.A.checkNotNullParameter(i00, "failedRoute");
        kotlin.jvm.internal.A.checkNotNullParameter(iOException0, "failure");
        if(i00.proxy().type() != Proxy.Type.DIRECT) {
            a a0 = i00.address();
            a0.proxySelector().connectFailed(a0.url().uri(), i00.proxy().address(), iOException0);
        }
        t00.getRouteDatabase().failed(i00);
    }

    public final void d(int v) {
        Socket socket0 = this.d;
        kotlin.jvm.internal.A.checkNotNull(socket0);
        okio.n n0 = this.h;
        kotlin.jvm.internal.A.checkNotNull(n0);
        m m0 = this.i;
        kotlin.jvm.internal.A.checkNotNull(m0);
        socket0.setSoTimeout(0);
        z z0 = new h(true, be.k.INSTANCE).socket(socket0, this.b.address().url().host(), n0, m0).listener(this).pingIntervalMillis(v).build();
        this.g = z0;
        this.o = z.Companion.getDEFAULT_SETTINGS().getMaxConcurrentStreams();
        z.start$default(z0, false, null, 3, null);
    }

    public final List getCalls() {
        return this.p;
    }

    public final q getConnectionPool() {
        return this.a;
    }

    public final long getIdleAtNs$okhttp() {
        return this.q;
    }

    public final boolean getNoNewExchanges() {
        return this.j;
    }

    public final int getRouteFailureCount$okhttp() {
        return this.l;
    }

    @Override  // okhttp3.A
    public Handshake handshake() {
        return this.e;
    }

    public final void incrementSuccessCount$okhttp() {
        __monitor_enter(this);
        ++this.m;
        __monitor_exit(this);
    }

    public final boolean isEligible$okhttp(a a0, List list0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "address");
        if(c.assertionsEnabled && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if(this.p.size() < this.o && !this.j) {
            I0 i00 = this.b;
            if(!i00.address().equalsNonHost$okhttp(a0)) {
                return false;
            }
            if(kotlin.jvm.internal.A.areEqual(a0.url().host(), this.route().address().url().host())) {
                return true;
            }
            if(this.g == null) {
                return false;
            }
            if(list0 != null && (!(list0 instanceof Collection) || !list0.isEmpty())) {
                for(Object object0: list0) {
                    Proxy.Type proxy$Type0 = ((I0)object0).proxy().type();
                    Proxy.Type proxy$Type1 = Proxy.Type.DIRECT;
                    if(proxy$Type0 == proxy$Type1 && i00.proxy().type() == proxy$Type1 && kotlin.jvm.internal.A.areEqual(i00.socketAddress(), ((I0)object0).socketAddress())) {
                        f f0 = f.INSTANCE;
                        if(a0.hostnameVerifier() != f0) {
                            return false;
                        }
                        d0 d00 = a0.url();
                        if(c.assertionsEnabled && !Thread.holdsLock(this)) {
                            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
                        }
                        d0 d01 = i00.address().url();
                        if(d00.port() != d01.port()) {
                            break;
                        }
                        if(!kotlin.jvm.internal.A.areEqual(d00.host(), d01.host())) {
                            if(this.k) {
                                break;
                            }
                            Handshake handshake0 = this.e;
                            if(handshake0 == null) {
                                break;
                            }
                            kotlin.jvm.internal.A.checkNotNull(handshake0);
                            List list1 = handshake0.peerCertificates();
                            if(list1.isEmpty()) {
                                break;
                            }
                            Object object1 = list1.get(0);
                            kotlin.jvm.internal.A.checkNotNull(object1, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                            if(f0.verify(d00.host(), ((X509Certificate)object1))) {
                                goto label_36;
                            }
                            break;
                        }
                        try {
                        label_36:
                            CertificatePinner certificatePinner0 = a0.certificatePinner();
                            kotlin.jvm.internal.A.checkNotNull(certificatePinner0);
                            Handshake handshake1 = this.handshake();
                            kotlin.jvm.internal.A.checkNotNull(handshake1);
                            certificatePinner0.check(a0.url().host(), handshake1.peerCertificates());
                            return true;
                        label_42:
                            if(false) {
                                break;
                            }
                            continue;
                        }
                        catch(SSLPeerUnverifiedException unused_ex) {
                            break;
                        }
                    }
                    goto label_42;
                }
            }
        }
        return false;
    }

    public final boolean isHealthy(boolean z) {
        if(c.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long v = System.nanoTime();
        Socket socket0 = this.c;
        kotlin.jvm.internal.A.checkNotNull(socket0);
        Socket socket1 = this.d;
        kotlin.jvm.internal.A.checkNotNull(socket1);
        okio.n n0 = this.h;
        kotlin.jvm.internal.A.checkNotNull(n0);
        if(!socket0.isClosed() && !socket1.isClosed() && !socket1.isInputShutdown() && !socket1.isOutputShutdown()) {
            z z1 = this.g;
            if(z1 != null) {
                return z1.isHealthy(v);
            }
            return v - this.q < 10000000000L || !z ? true : c.isHealthy(socket1, n0);
        }
        return false;
    }

    public final boolean isMultiplexed$okhttp() {
        return this.g != null;
    }

    public final ce.f newCodec$okhttp(t0 t00, i i0) {
        kotlin.jvm.internal.A.checkNotNullParameter(t00, "client");
        kotlin.jvm.internal.A.checkNotNullParameter(i0, "chain");
        Socket socket0 = this.d;
        kotlin.jvm.internal.A.checkNotNull(socket0);
        okio.n n0 = this.h;
        kotlin.jvm.internal.A.checkNotNull(n0);
        m m0 = this.i;
        kotlin.jvm.internal.A.checkNotNull(m0);
        z z0 = this.g;
        if(z0 != null) {
            return new B(t00, this, i0, z0);
        }
        socket0.setSoTimeout(i0.readTimeoutMillis());
        j0 j00 = n0.timeout();
        TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
        j00.timeout(((long)i0.getReadTimeoutMillis$okhttp()), timeUnit0);
        m0.timeout().timeout(((long)i0.getWriteTimeoutMillis$okhttp()), timeUnit0);
        return new j(t00, this, n0, m0);
    }

    public final g newWebSocketStreams$okhttp(e e0) {
        kotlin.jvm.internal.A.checkNotNullParameter(e0, "exchange");
        Socket socket0 = this.d;
        kotlin.jvm.internal.A.checkNotNull(socket0);
        okio.n n0 = this.h;
        kotlin.jvm.internal.A.checkNotNull(n0);
        m m0 = this.i;
        kotlin.jvm.internal.A.checkNotNull(m0);
        socket0.setSoTimeout(0);
        this.noNewExchanges$okhttp();
        return new okhttp3.internal.connection.m(n0, m0, e0);
    }

    public final void noCoalescedConnections$okhttp() {
        __monitor_enter(this);
        this.k = true;
        __monitor_exit(this);
    }

    public final void noNewExchanges$okhttp() {
        __monitor_enter(this);
        this.j = true;
        __monitor_exit(this);
    }

    @Override  // ee.l
    public void onSettings(z z0, U u0) {
        __monitor_enter(this);
        try {
            kotlin.jvm.internal.A.checkNotNullParameter(z0, "connection");
            kotlin.jvm.internal.A.checkNotNullParameter(u0, "settings");
            this.o = u0.getMaxConcurrentStreams();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // ee.l
    public void onStream(K k0) {
        kotlin.jvm.internal.A.checkNotNullParameter(k0, "stream");
        k0.close(ErrorCode.REFUSED_STREAM, null);
    }

    @Override  // okhttp3.A
    public Protocol protocol() {
        Protocol protocol0 = this.f;
        kotlin.jvm.internal.A.checkNotNull(protocol0);
        return protocol0;
    }

    @Override  // okhttp3.A
    public I0 route() {
        return this.b;
    }

    public final void setIdleAtNs$okhttp(long v) {
        this.q = v;
    }

    public final void setNoNewExchanges(boolean z) {
        this.j = z;
    }

    public final void setRouteFailureCount$okhttp(int v) {
        this.l = v;
    }

    @Override  // okhttp3.A
    public Socket socket() {
        Socket socket0 = this.d;
        kotlin.jvm.internal.A.checkNotNull(socket0);
        return socket0;
    }

    @Override
    public String toString() {
        okhttp3.z z0;
        StringBuilder stringBuilder0 = new StringBuilder("Connection{");
        stringBuilder0.append(this.b.address().url().host());
        stringBuilder0.append(':');
        stringBuilder0.append(this.b.address().url().port());
        stringBuilder0.append(", proxy=");
        stringBuilder0.append(this.b.proxy());
        stringBuilder0.append(" hostAddress=");
        stringBuilder0.append(this.b.socketAddress());
        stringBuilder0.append(" cipherSuite=");
        Handshake handshake0 = this.e;
        if(handshake0 == null) {
            z0 = "none";
        }
        else {
            z0 = handshake0.cipherSuite();
            if(z0 == null) {
                z0 = "none";
            }
        }
        stringBuilder0.append(z0);
        stringBuilder0.append(" protocol=");
        stringBuilder0.append(this.f);
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }

    public final void trackFailure$okhttp(okhttp3.internal.connection.j j0, IOException iOException0) {
        __monitor_enter(this);
        try {
            kotlin.jvm.internal.A.checkNotNullParameter(j0, "call");
            if(!(iOException0 instanceof StreamResetException)) {
                if(!this.isMultiplexed$okhttp() || iOException0 instanceof ConnectionShutdownException) {
                    this.j = true;
                    if(this.m == 0) {
                        if(iOException0 != null) {
                            this.connectFailed$okhttp(j0.getClient(), this.b, iOException0);
                        }
                        ++this.l;
                    }
                }
            }
            else if(((StreamResetException)iOException0).errorCode == ErrorCode.REFUSED_STREAM) {
                int v = this.n + 1;
                this.n = v;
                if(v > 1) {
                    this.j = true;
                    ++this.l;
                }
            }
            else if(((StreamResetException)iOException0).errorCode != ErrorCode.CANCEL || !j0.isCanceled()) {
                this.j = true;
                ++this.l;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

