package okhttp3;

import Zd.c;
import java.io.IOException;
import java.util.Collection;
import java.util.Set;
import java.util.TreeSet;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.L;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;
import okio.ByteString;
import okio.n;

public final class g {
    public g(s s0) {
        super();
    }

    public static Set a(Z z0) {
        int v = z0.size();
        Set set0 = null;
        for(int v1 = 0; v1 < v; ++v1) {
            if(N.equals("Vary", z0.name(v1), true)) {
                String s = z0.value(v1);
                if(set0 == null) {
                    set0 = new TreeSet(N.getCASE_INSENSITIVE_ORDER(L.INSTANCE));
                }
                for(Object object0: T.split$default(s, new char[]{','}, false, 0, 6, null)) {
                    set0.add(T.trim(((String)object0)).toString());
                }
            }
        }
        return set0 == null ? T0.emptySet() : set0;
    }

    public final boolean hasVaryAll(D0 d00) {
        A.checkNotNullParameter(d00, "<this>");
        return g.a(d00.headers()).contains("*");
    }

    public final String key(d0 d00) {
        A.checkNotNullParameter(d00, "url");
        return ByteString.Companion.encodeUtf8(d00.toString()).md5().hex();
    }

    public final int readInt$okhttp(n n0) {
        A.checkNotNullParameter(n0, "source");
        try {
            long v = n0.readDecimalLong();
            String s = n0.readUtf8LineStrict();
            if(v < 0L || v > 0x7FFFFFFFL || s.length() > 0) {
                throw new IOException("expected an int but was \"" + v + s + '\"');
            }
            return (int)v;
        }
        catch(NumberFormatException numberFormatException0) {
        }
        throw new IOException(numberFormatException0.getMessage());
    }

    public final Z varyHeaders(D0 d00) {
        A.checkNotNullParameter(d00, "<this>");
        D0 d01 = d00.networkResponse();
        A.checkNotNull(d01);
        Z z0 = d01.request().headers();
        Set set0 = g.a(d00.headers());
        if(set0.isEmpty()) {
            return c.EMPTY_HEADERS;
        }
        X x0 = new X();
        int v = z0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            String s = z0.name(v1);
            if(set0.contains(s)) {
                x0.add(s, z0.value(v1));
            }
        }
        return x0.build();
    }

    public final boolean varyMatches(D0 d00, Z z0, w0 w00) {
        A.checkNotNullParameter(d00, "cachedResponse");
        A.checkNotNullParameter(z0, "cachedRequest");
        A.checkNotNullParameter(w00, "newRequest");
        Iterable iterable0 = g.a(d00.headers());
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(!A.areEqual(z0.values(((String)object0)), w00.headers(((String)object0)))) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }
}

