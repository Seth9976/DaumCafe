package okhttp3.internal.connection;

import Zd.c;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy.Type;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import okhttp3.I0;
import okhttp3.M;
import okhttp3.T;
import okhttp3.a;
import okhttp3.d0;

public final class u {
    public static final s Companion;
    public final a a;
    public final r b;
    public final okhttp3.r c;
    public final T d;
    public final List e;
    public int f;
    public List g;
    public final ArrayList h;

    static {
        u.Companion = new s(null);
    }

    public u(a a0, r r0, okhttp3.r r1, T t0) {
        A.checkNotNullParameter(a0, "address");
        List list0;
        A.checkNotNullParameter(r0, "routeDatabase");
        A.checkNotNullParameter(r1, "call");
        A.checkNotNullParameter(t0, "eventListener");
        super();
        this.a = a0;
        this.b = r0;
        this.c = r1;
        this.d = t0;
        this.e = h0.emptyList();
        this.g = h0.emptyList();
        this.h = new ArrayList();
        d0 d00 = a0.url();
        Proxy proxy0 = a0.proxy();
        t0.proxySelectStart(r1, d00);
        if(proxy0 == null) {
            URI uRI0 = d00.uri();
            if(uRI0.getHost() == null) {
                list0 = c.immutableListOf(new Proxy[]{Proxy.NO_PROXY});
            }
            else {
                List list1 = a0.proxySelector().select(uRI0);
                if(list1 == null || list1.isEmpty()) {
                    list0 = c.immutableListOf(new Proxy[]{Proxy.NO_PROXY});
                }
                else {
                    A.checkNotNullExpressionValue(list1, "proxiesOrNull");
                    list0 = c.toImmutableList(list1);
                }
            }
        }
        else {
            list0 = f0.listOf(proxy0);
        }
        this.e = list0;
        this.f = 0;
        t0.proxySelectEnd(r1, d00, list0);
    }

    // 去混淆评级： 低(20)
    public final boolean hasNext() {
        return this.f < this.e.size() || !this.h.isEmpty();
    }

    public final t next() {
        List list0;
        int v1;
        String s;
        ArrayList arrayList1;
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList0 = new ArrayList();
        do {
            boolean z = false;
            arrayList1 = this.h;
            if(this.f >= this.e.size()) {
                break;
            }
            if(this.f < this.e.size()) {
                z = true;
            }
            a a0 = this.a;
            if(!z) {
                throw new SocketException("No route to " + a0.url().host() + "; exhausted proxy configurations: " + this.e);
            }
            int v = this.f;
            this.f = v + 1;
            Proxy proxy0 = (Proxy)this.e.get(v);
            ArrayList arrayList2 = new ArrayList();
            this.g = arrayList2;
            if(proxy0.type() == Proxy.Type.DIRECT || proxy0.type() == Proxy.Type.SOCKS) {
                s = a0.url().host();
                v1 = a0.url().port();
            }
            else {
                SocketAddress socketAddress0 = proxy0.address();
                if(!(socketAddress0 instanceof InetSocketAddress)) {
                    throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddress0.getClass()).toString());
                }
                A.checkNotNullExpressionValue(socketAddress0, "proxyAddress");
                s = u.Companion.getSocketHost(((InetSocketAddress)socketAddress0));
                v1 = ((InetSocketAddress)socketAddress0).getPort();
            }
            if(1 > v1 || v1 >= 0x10000) {
                throw new SocketException("No route to " + s + ':' + v1 + "; port is out of range");
            }
            if(proxy0.type() == Proxy.Type.SOCKS) {
                arrayList2.add(InetSocketAddress.createUnresolved(s, v1));
            }
            else {
                if(c.canParseAsIpAddress(s)) {
                    list0 = f0.listOf(InetAddress.getByName(s));
                }
                else {
                    T t0 = this.d;
                    okhttp3.r r0 = this.c;
                    t0.dnsStart(r0, s);
                    List list1 = ((M)a0.dns()).lookup(s);
                    if(list1.isEmpty()) {
                        throw new UnknownHostException(a0.dns() + " returned no addresses for " + s);
                    }
                    t0.dnsEnd(r0, s, list1);
                    list0 = list1;
                }
                for(Object object0: list0) {
                    arrayList2.add(new InetSocketAddress(((InetAddress)object0), v1));
                }
            }
            for(Object object1: this.g) {
                I0 i00 = new I0(a0, proxy0, ((InetSocketAddress)object1));
                if(this.b.shouldPostpone(i00)) {
                    arrayList1.add(i00);
                }
                else {
                    arrayList0.add(i00);
                }
            }
        }
        while(arrayList0.isEmpty());
        if(arrayList0.isEmpty()) {
            n0.addAll(arrayList0, arrayList1);
            arrayList1.clear();
        }
        return new t(arrayList0);
    }
}

