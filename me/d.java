package me;

import B.e;
import ce.g;
import ce.i;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.collections.T0;
import kotlin.collections.n0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.L;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import okhttp3.B0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.Z;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.internal.connection.n;
import okhttp3.j0;
import okhttp3.logging.HttpLoggingInterceptor.Level;
import okhttp3.w0;
import okio.B;
import okio.l;

public final class d implements h0 {
    public final c a;
    public volatile Set b;
    public volatile HttpLoggingInterceptor.Level c;

    @f
    public final HttpLoggingInterceptor.Level -deprecated_level() {
        return this.c;
    }

    public d() {
        this(null, 1, null);
    }

    public d(c c0) {
        A.checkNotNullParameter(c0, "logger");
        super();
        this.a = c0;
        this.b = T0.emptySet();
        this.c = HttpLoggingInterceptor.Level.NONE;
    }

    public d(c c0, int v, s s0) {
        if((v & 1) != 0) {
            c0 = c.DEFAULT;
        }
        this(c0);
    }

    public final void a(Z z0, int v) {
        String s = this.b.contains(z0.name(v)) ? "██" : z0.value(v);
        this.a.log(z0.name(v) + ": " + s);
    }

    public final HttpLoggingInterceptor.Level getLevel() {
        return this.c;
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        Charset charset1;
        String s4;
        long v7;
        D0 d00;
        Charset charset0;
        String s1;
        int v1;
        A.checkNotNullParameter(e00, "chain");
        HttpLoggingInterceptor.Level httpLoggingInterceptor$Level0 = this.c;
        w0 w00 = ((i)e00).request();
        if(httpLoggingInterceptor$Level0 == HttpLoggingInterceptor.Level.NONE) {
            return ((i)e00).proceed(w00);
        }
        boolean z = httpLoggingInterceptor$Level0 == HttpLoggingInterceptor.Level.BODY;
        int v = z || httpLoggingInterceptor$Level0 == HttpLoggingInterceptor.Level.HEADERS ? 1 : 0;
        B0 b00 = w00.body();
        okhttp3.A a0 = ((i)e00).connection();
        String s = "--> " + w00.method() + ' ' + w00.url() + (a0 == null ? "" : " " + ((n)a0).protocol());
        if(v == 0 && b00 != null) {
            StringBuilder stringBuilder0 = e.x(s, " (");
            stringBuilder0.append(b00.contentLength());
            stringBuilder0.append("-byte body)");
            s = stringBuilder0.toString();
        }
        this.a.log(s);
        if(v == 0) {
            v1 = 0;
            s1 = "";
        }
        else {
            Z z1 = w00.headers();
            if(b00 == null) {
                v1 = v;
                s1 = "";
            }
            else {
                v1 = v;
                j0 j00 = b00.contentType();
                if(j00 != null && z1.get("Content-Type") == null) {
                    this.a.log("Content-Type: " + j00);
                }
                if(b00.contentLength() == -1L || z1.get("Content-Length") != null) {
                    s1 = "";
                }
                else {
                    s1 = "";
                    this.a.log("Content-Length: " + b00.contentLength());
                }
            }
            int v2 = z1.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                this.a(z1, v3);
            }
            if(z && b00 != null) {
                String s2 = w00.headers().get("Content-Encoding");
                if(s2 == null || N.equals(s2, "identity", true) || N.equals(s2, "gzip", true)) {
                    l l0 = new l();
                    b00.writeTo(l0);
                    j0 j01 = b00.contentType();
                    if(j01 == null) {
                        charset0 = StandardCharsets.UTF_8;
                        A.checkNotNullExpressionValue(charset0, "UTF_8");
                    }
                    else {
                        charset0 = j01.charset(StandardCharsets.UTF_8);
                        if(charset0 == null) {
                            charset0 = StandardCharsets.UTF_8;
                            A.checkNotNullExpressionValue(charset0, "UTF_8");
                        }
                    }
                    this.a.log("");
                    if(me.e.isProbablyUtf8(l0)) {
                        String s3 = l0.readString(charset0);
                        this.a.log(s3);
                        this.a.log("--> END " + w00.method() + " (" + b00.contentLength() + "-byte body)");
                    }
                    else {
                        this.a.log("--> END " + w00.method() + " (binary " + b00.contentLength() + "-byte body omitted)");
                    }
                }
                else {
                    this.a.log("--> END " + w00.method() + " (encoded body omitted)");
                }
            }
            else {
                this.a.log("--> END " + w00.method());
            }
        }
        long v4 = System.nanoTime();
        i i0 = (i)e00;
        try {
            d00 = i0.proceed(w00);
        }
        catch(Exception exception0) {
            this.a.log("<-- HTTP FAILED: " + exception0);
            throw exception0;
        }
        long v5 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - v4);
        H0 h00 = d00.body();
        A.checkNotNull(h00);
        long v6 = h00.contentLength();
        if(v6 == -1L) {
            v7 = -1L;
            s4 = "unknown-length";
        }
        else {
            v7 = v6;
            s4 = v6 + "-byte";
        }
        c c0 = this.a;
        StringBuilder stringBuilder1 = new StringBuilder("<-- ");
        stringBuilder1.append(d00.code());
        if(d00.message().length() != 0) {
            s1 = " " + d00.message();
        }
        stringBuilder1.append(s1);
        stringBuilder1.append(' ');
        stringBuilder1.append(d00.request().url());
        stringBuilder1.append(" (");
        stringBuilder1.append(v5);
        stringBuilder1.append("ms");
        stringBuilder1.append((v1 == 0 ? ", " + s4 + " body" : ""));
        stringBuilder1.append(')');
        c0.log(stringBuilder1.toString());
        if(v1 != 0) {
            Z z2 = d00.headers();
            int v8 = z2.size();
            for(int v9 = 0; v9 < v8; ++v9) {
                this.a(z2, v9);
            }
            if(z && g.promisesBody(d00)) {
                String s5 = d00.headers().get("Content-Encoding");
                if(s5 != null && !N.equals(s5, "identity", true) && !N.equals(s5, "gzip", true)) {
                    this.a.log("<-- END HTTP (encoded body omitted)");
                    return d00;
                }
                okio.n n0 = h00.source();
                n0.request(0x7FFFFFFFFFFFFFFFL);
                l l1 = n0.getBuffer();
                Long long0 = null;
                if(N.equals("gzip", z2.get("Content-Encoding"), true)) {
                    Long long1 = l1.size();
                    B b0 = new B(l1.clone());
                    try {
                        l1 = new l();
                        l1.writeAll(b0);
                    }
                    catch(Throwable throwable0) {
                        kotlin.io.c.closeFinally(b0, throwable0);
                        throw throwable0;
                    }
                    kotlin.io.c.closeFinally(b0, null);
                    long0 = long1;
                }
                j0 j02 = h00.contentType();
                if(j02 == null) {
                    charset1 = StandardCharsets.UTF_8;
                    A.checkNotNullExpressionValue(charset1, "UTF_8");
                }
                else {
                    charset1 = j02.charset(StandardCharsets.UTF_8);
                    if(charset1 == null) {
                        charset1 = StandardCharsets.UTF_8;
                        A.checkNotNullExpressionValue(charset1, "UTF_8");
                    }
                }
                if(!me.e.isProbablyUtf8(l1)) {
                    this.a.log("");
                    this.a.log("<-- END HTTP (binary " + l1.size() + "-byte body omitted)");
                    return d00;
                }
                if(v7 != 0L) {
                    this.a.log("");
                    String s6 = l1.clone().readString(charset1);
                    this.a.log(s6);
                }
                if(long0 != null) {
                    this.a.log("<-- END HTTP (" + l1.size() + "-byte, " + long0 + "-gzipped-byte body)");
                    return d00;
                }
                this.a.log("<-- END HTTP (" + l1.size() + "-byte body)");
                return d00;
            }
            this.a.log("<-- END HTTP");
        }
        return d00;
    }

    public final void level(HttpLoggingInterceptor.Level httpLoggingInterceptor$Level0) {
        A.checkNotNullParameter(httpLoggingInterceptor$Level0, "<set-?>");
        this.c = httpLoggingInterceptor$Level0;
    }

    public final void redactHeader(String s) {
        A.checkNotNullParameter(s, "name");
        TreeSet treeSet0 = new TreeSet(N.getCASE_INSENSITIVE_ORDER(L.INSTANCE));
        n0.addAll(treeSet0, this.b);
        treeSet0.add(s);
        this.b = treeSet0;
    }

    public final d setLevel(HttpLoggingInterceptor.Level httpLoggingInterceptor$Level0) {
        A.checkNotNullParameter(httpLoggingInterceptor$Level0, "level");
        this.c = httpLoggingInterceptor$Level0;
        return this;
    }
}

