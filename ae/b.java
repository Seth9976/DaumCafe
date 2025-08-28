package ae;

import java.net.Authenticator.RequestorType;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy.Type;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import okhttp3.D0;
import okhttp3.I0;
import okhttp3.K;
import okhttp3.M;
import okhttp3.O;
import okhttp3.d0;
import okhttp3.d;
import okhttp3.w0;
import okhttp3.w;

public final class b implements d {
    public final O a;

    public b() {
        this(null, 1, null);
    }

    public b(O o0) {
        A.checkNotNullParameter(o0, "defaultDns");
        super();
        this.a = o0;
    }

    public b(O o0, int v, s s0) {
        if((v & 1) != 0) {
            o0 = O.SYSTEM;
        }
        this(o0);
    }

    public static InetAddress a(Proxy proxy0, d0 d00, O o0) {
        Proxy.Type proxy$Type0 = proxy0.type();
        if((proxy$Type0 == null ? -1 : a.$EnumSwitchMapping$0[proxy$Type0.ordinal()]) == 1) {
            return (InetAddress)s0.first(((M)o0).lookup(d00.host()));
        }
        SocketAddress socketAddress0 = proxy0.address();
        A.checkNotNull(socketAddress0, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress inetAddress0 = ((InetSocketAddress)socketAddress0).getAddress();
        A.checkNotNullExpressionValue(inetAddress0, "address() as InetSocketAddress).address");
        return inetAddress0;
    }

    @Override  // okhttp3.d
    public w0 authenticate(I0 i00, D0 d00) {
        PasswordAuthentication passwordAuthentication0;
        O o1;
        Proxy proxy0;
        A.checkNotNullParameter(d00, "response");
        List list0 = d00.challenges();
        w0 w00 = d00.request();
        d0 d01 = w00.url();
        boolean z = d00.code() == 407;
        if(i00 == null) {
            proxy0 = Proxy.NO_PROXY;
        }
        else {
            proxy0 = i00.proxy();
            if(proxy0 == null) {
                proxy0 = Proxy.NO_PROXY;
            }
        }
        for(Object object0: list0) {
            w w0 = (w)object0;
            if(N.equals("Basic", w0.scheme(), true)) {
                if(i00 == null) {
                    o1 = this.a;
                }
                else {
                    okhttp3.a a0 = i00.address();
                    if(a0 != null) {
                        O o0 = a0.dns();
                        if(o0 != null) {
                            o1 = o0;
                        }
                    }
                }
                if(z) {
                    SocketAddress socketAddress0 = proxy0.address();
                    A.checkNotNull(socketAddress0, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    String s = ((InetSocketAddress)socketAddress0).getHostName();
                    A.checkNotNullExpressionValue(proxy0, "proxy");
                    passwordAuthentication0 = Authenticator.requestPasswordAuthentication(s, b.a(proxy0, d01, o1), ((InetSocketAddress)socketAddress0).getPort(), d01.scheme(), w0.realm(), w0.scheme(), d01.url(), Authenticator.RequestorType.PROXY);
                }
                else {
                    A.checkNotNullExpressionValue(proxy0, "proxy");
                    passwordAuthentication0 = Authenticator.requestPasswordAuthentication(d01.host(), b.a(proxy0, d01, o1), d01.port(), d01.scheme(), w0.realm(), w0.scheme(), d01.url(), Authenticator.RequestorType.SERVER);
                }
                if(passwordAuthentication0 != null) {
                    String s1 = passwordAuthentication0.getUserName();
                    A.checkNotNullExpressionValue(s1, "auth.userName");
                    char[] arr_c = passwordAuthentication0.getPassword();
                    A.checkNotNullExpressionValue(arr_c, "auth.password");
                    String s2 = K.basic(s1, new String(arr_c), w0.charset());
                    return w00.newBuilder().header((z ? "Proxy-Authorization" : "Authorization"), s2).build();
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }
}

