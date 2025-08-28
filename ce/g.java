package ce;

import Zd.c;
import androidx.compose.animation.j0;
import ge.s;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okhttp3.D0;
import okhttp3.G;
import okhttp3.H;
import okhttp3.J;
import okhttp3.Z;
import okhttp3.d0;
import okhttp3.w;
import okio.ByteString;
import okio.l;

public abstract class g {
    public static final ByteString a;
    public static final ByteString b;

    static {
        g.a = ByteString.Companion.encodeUtf8("\"\\");
        g.b = ByteString.Companion.encodeUtf8("\t ,=");
    }

    public static final void a(l l0, ArrayList arrayList0) {
        String s2;
        int v;
        String s1;
        String s;
        while(true) {
            s = null;
        label_1:
            if(s == null) {
                g.c(l0);
                s = g.b(l0);
                if(s == null) {
                    return;
                }
            }
            boolean z = g.c(l0);
            s1 = g.b(l0);
            if(s1 == null) {
                if(!l0.exhausted()) {
                    return;
                }
                arrayList0.add(new w(s, G0.emptyMap()));
                return;
            }
            v = c.skipAll(l0, 61);
            if(z || !g.c(l0) && !l0.exhausted()) {
                break;
            }
            StringBuilder stringBuilder0 = j0.s(s1);
            stringBuilder0.append(N.repeat("=", v));
            Map map0 = Collections.singletonMap(null, stringBuilder0.toString());
            A.checkNotNullExpressionValue(map0, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
            arrayList0.add(new w(s, map0));
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        int v1 = c.skipAll(l0, 61) + v;
        while(true) {
            if(s1 == null) {
                s1 = g.b(l0);
                if(g.c(l0)) {
                    break;
                }
                else {
                    v1 = c.skipAll(l0, 61);
                }
            }
            if(v1 == 0) {
                break;
            }
            if(v1 > 1) {
                return;
            }
            if(g.c(l0)) {
                return;
            }
            if(l0.exhausted() || l0.getByte(0L) != 34) {
                s2 = g.b(l0);
            }
            else {
                if(l0.readByte() == 34) {
                    s2 = null;
                    l l1 = new l();
                    while(true) {
                        long v2 = l0.indexOfElement(g.a);
                        if(v2 == -1L) {
                            goto label_50;
                        }
                        if(l0.getByte(v2) == 34) {
                            l1.write(l0, v2);
                            l0.readByte();
                            s2 = l1.readUtf8();
                            goto label_50;
                        }
                        if(l0.size() == v2 + 1L) {
                            goto label_50;
                        }
                        l1.write(l0, v2);
                        l0.readByte();
                        l1.write(l0, 1L);
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
        label_50:
            if(s2 == null) {
                return;
            }
            if(((String)linkedHashMap0.put(s1, s2)) != null) {
                return;
            }
            if(!g.c(l0) && !l0.exhausted()) {
                return;
            }
            s1 = null;
        }
        arrayList0.add(new w(s, linkedHashMap0));
        s = s1;
        goto label_1;
    }

    public static final String b(l l0) {
        long v = l0.indexOfElement(g.b);
        if(v == -1L) {
            v = l0.size();
        }
        return v == 0L ? null : l0.readUtf8(v);
    }

    public static final boolean c(l l0) {
        boolean z = false;
        while(!l0.exhausted()) {
            int v = l0.getByte(0L);
            if(v == 44) {
                l0.readByte();
                z = true;
            }
            else {
                if(v != 9 && v != 0x20) {
                    break;
                }
                l0.readByte();
            }
        }
        return z;
    }

    @f
    public static final boolean hasBody(D0 d00) {
        A.checkNotNullParameter(d00, "response");
        return g.promisesBody(d00);
    }

    public static final List parseChallenges(Z z0, String s) {
        A.checkNotNullParameter(z0, "<this>");
        A.checkNotNullParameter(s, "headerName");
        List list0 = new ArrayList();
        int v = z0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(N.equals(s, z0.name(v1), true)) {
                l l0 = new l().writeUtf8(z0.value(v1));
                try {
                    g.a(l0, ((ArrayList)list0));
                }
                catch(EOFException eOFException0) {
                    s.Companion.get().log("Unable to parse challenge", 5, eOFException0);
                }
            }
        }
        return list0;
    }

    public static final boolean promisesBody(D0 d00) {
        A.checkNotNullParameter(d00, "<this>");
        if(A.areEqual(d00.request().method(), "HEAD")) {
            return false;
        }
        int v = d00.code();
        return v >= 100 && v < 200 || (v == 204 || v == 304) ? c.headersContentLength(d00) != -1L || N.equals("chunked", D0.header$default(d00, "Transfer-Encoding", null, 2, null), true) : true;
    }

    public static final void receiveHeaders(J j0, d0 d00, Z z0) {
        A.checkNotNullParameter(j0, "<this>");
        A.checkNotNullParameter(d00, "url");
        A.checkNotNullParameter(z0, "headers");
        if(j0 == J.NO_COOKIES) {
            return;
        }
        List list0 = G.Companion.parseAll(d00, z0);
        if(list0.isEmpty()) {
            return;
        }
        ((H)j0).saveFromResponse(d00, list0);
    }
}

