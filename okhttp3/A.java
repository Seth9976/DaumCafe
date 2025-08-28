package okhttp3;

import Zd.c;
import androidx.compose.animation.j0;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class a {
    public final O a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final CertificatePinner e;
    public final d f;
    public final Proxy g;
    public final ProxySelector h;
    public final d0 i;
    public final List j;
    public final List k;

    @f
    public final CertificatePinner -deprecated_certificatePinner() {
        return this.e;
    }

    @f
    public final List -deprecated_connectionSpecs() {
        return this.k;
    }

    @f
    public final O -deprecated_dns() {
        return this.a;
    }

    @f
    public final HostnameVerifier -deprecated_hostnameVerifier() {
        return this.d;
    }

    @f
    public final List -deprecated_protocols() {
        return this.j;
    }

    @f
    public final Proxy -deprecated_proxy() {
        return this.g;
    }

    @f
    public final d -deprecated_proxyAuthenticator() {
        return this.f;
    }

    @f
    public final ProxySelector -deprecated_proxySelector() {
        return this.h;
    }

    @f
    public final SocketFactory -deprecated_socketFactory() {
        return this.b;
    }

    @f
    public final SSLSocketFactory -deprecated_sslSocketFactory() {
        return this.c;
    }

    @f
    public final d0 -deprecated_url() {
        return this.i;
    }

    public a(String s, int v, O o0, SocketFactory socketFactory0, SSLSocketFactory sSLSocketFactory0, HostnameVerifier hostnameVerifier0, CertificatePinner certificatePinner0, d d0, Proxy proxy0, List list0, List list1, ProxySelector proxySelector0) {
        A.checkNotNullParameter(s, "uriHost");
        A.checkNotNullParameter(o0, "dns");
        A.checkNotNullParameter(socketFactory0, "socketFactory");
        A.checkNotNullParameter(d0, "proxyAuthenticator");
        A.checkNotNullParameter(list0, "protocols");
        A.checkNotNullParameter(list1, "connectionSpecs");
        A.checkNotNullParameter(proxySelector0, "proxySelector");
        super();
        this.a = o0;
        this.b = socketFactory0;
        this.c = sSLSocketFactory0;
        this.d = hostnameVerifier0;
        this.e = certificatePinner0;
        this.f = d0;
        this.g = proxy0;
        this.h = proxySelector0;
        this.i = new b0().scheme((sSLSocketFactory0 == null ? "http" : "https")).host(s).port(v).build();
        this.j = c.toImmutableList(list0);
        this.k = c.toImmutableList(list1);
    }

    public final CertificatePinner certificatePinner() {
        return this.e;
    }

    public final List connectionSpecs() {
        return this.k;
    }

    public final O dns() {
        return this.a;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof a && A.areEqual(this.i, ((a)object0).i) && this.equalsNonHost$okhttp(((a)object0));
    }

    // 去混淆评级： 低(45)
    public final boolean equalsNonHost$okhttp(a a0) {
        A.checkNotNullParameter(a0, "that");
        return A.areEqual(this.a, a0.a) && A.areEqual(this.f, a0.f) && A.areEqual(this.j, a0.j) && A.areEqual(this.k, a0.k) && A.areEqual(this.h, a0.h) && A.areEqual(this.g, a0.g) && A.areEqual(this.c, a0.c) && A.areEqual(this.d, a0.d) && A.areEqual(this.e, a0.e) && this.i.port() == a0.i.port();
    }

    @Override
    public int hashCode() {
        int v = Objects.hashCode(this.g);
        int v1 = Objects.hashCode(this.c);
        int v2 = Objects.hashCode(this.d);
        return Objects.hashCode(this.e) + (v2 + (v1 + (v + (this.h.hashCode() + j0.i(this.k, j0.i(this.j, (this.f.hashCode() + (this.a.hashCode() + (this.i.hashCode() + 0x20F) * 0x1F) * 0x1F) * 0x1F, 0x1F), 0x1F)) * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }

    public final HostnameVerifier hostnameVerifier() {
        return this.d;
    }

    public final List protocols() {
        return this.j;
    }

    public final Proxy proxy() {
        return this.g;
    }

    public final d proxyAuthenticator() {
        return this.f;
    }

    public final ProxySelector proxySelector() {
        return this.h;
    }

    public final SocketFactory socketFactory() {
        return this.b;
    }

    public final SSLSocketFactory sslSocketFactory() {
        return this.c;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Address{");
        stringBuilder0.append(this.i.host());
        stringBuilder0.append(':');
        stringBuilder0.append(this.i.port());
        stringBuilder0.append(", ");
        return this.g == null ? j0.q(stringBuilder0, "proxySelector=" + this.h, '}') : j0.q(stringBuilder0, "proxy=" + this.g, '}');
    }

    public final d0 url() {
        return this.i;
    }
}

