package coil.network;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import okhttp3.D0;
import okhttp3.X;
import okhttp3.Z;
import okhttp3.w0;

public final class a {
    public a(s s0) {
        super();
    }

    // 去混淆评级： 中等(80)
    public static boolean a(String s) {
        return !N.equals("Connection", s, true) && !N.equals("Keep-Alive", s, true) && !N.equals("Proxy-Authenticate", s, true) && !N.equals("Proxy-Authorization", s, true) && !N.equals("TE", s, true) && !N.equals("Trailers", s, true) && !N.equals("Transfer-Encoding", s, true) && !N.equals("Upgrade", s, true);
    }

    public final Z combineHeaders(Z z0, Z z1) {
        X x0 = new X();
        int v = z0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            String s = z0.name(v2);
            String s1 = z0.value(v2);
            if((!N.equals("Warning", s, true) || !N.startsWith$default(s1, "1", false, 2, null)) && (N.equals("Content-Length", s, true) || N.equals("Content-Encoding", s, true) || N.equals("Content-Type", s, true) || !a.a(s) || z1.get(s) == null)) {
                x0.addUnsafeNonAscii(s, s1);
            }
        }
        int v3 = z1.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            String s2 = z1.name(v1);
            if(!N.equals("Content-Length", s2, true) && !N.equals("Content-Encoding", s2, true) && !N.equals("Content-Type", s2, true) && a.a(s2)) {
                x0.addUnsafeNonAscii(s2, z1.value(v1));
            }
        }
        return x0.build();
    }

    // 去混淆评级： 低(30)
    public final boolean isCacheable(w0 w00, CacheResponse cacheResponse0) {
        return !w00.cacheControl().noStore() && !cacheResponse0.getCacheControl().noStore() && !A.areEqual(cacheResponse0.getResponseHeaders().get("Vary"), "*");
    }

    // 去混淆评级： 低(30)
    public final boolean isCacheable(w0 w00, D0 d00) {
        return !w00.cacheControl().noStore() && !d00.cacheControl().noStore() && !A.areEqual(d00.headers().get("Vary"), "*");
    }
}

