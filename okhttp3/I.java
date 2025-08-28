package okhttp3;

import ce.o;
import ge.s;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import okhttp3.internal.cache.DiskLruCache.Editor;
import okhttp3.internal.cache.k;
import okio.ByteString;
import okio.N;
import okio.g0;
import okio.l;
import okio.n;

public final class i {
    public static final h Companion;
    public final d0 a;
    public final Z b;
    public final String c;
    public final Protocol d;
    public final int e;
    public final String f;
    public final Z g;
    public final Handshake h;
    public final long i;
    public final long j;
    public static final String k;
    public static final String l;

    static {
        i.Companion = new h(null);
        i.k = s.Companion.get().getPrefix() + "-Sent-Millis";
        i.l = s.Companion.get().getPrefix() + "-Received-Millis";
    }

    public i(D0 d00) {
        A.checkNotNullParameter(d00, "response");
        super();
        this.a = d00.request().url();
        this.b = m.Companion.varyHeaders(d00);
        this.c = d00.request().method();
        this.d = d00.protocol();
        this.e = d00.code();
        this.f = d00.message();
        this.g = d00.headers();
        this.h = d00.handshake();
        this.i = d00.sentRequestAtMillis();
        this.j = d00.receivedResponseAtMillis();
    }

    public i(g0 g00) {
        A.checkNotNullParameter(g00, "rawSource");
        TlsVersion tlsVersion0;
        super();
        try {
            n n0 = N.buffer(g00);
            String s = n0.readUtf8LineStrict();
            d0 d00 = d0.Companion.parse(s);
            if(d00 == null) {
                IOException iOException0 = new IOException("Cache corruption for " + s);
                s.Companion.get().log("cache corruption", 5, iOException0);
                throw iOException0;
            }
            this.a = d00;
            this.c = n0.readUtf8LineStrict();
            X x0 = new X();
            int v = m.Companion.readInt$okhttp(n0);
            for(int v2 = 0; v2 < v; ++v2) {
                x0.addLenient$okhttp(n0.readUtf8LineStrict());
            }
            this.b = x0.build();
            String s1 = n0.readUtf8LineStrict();
            o o0 = o.Companion.parse(s1);
            this.d = o0.protocol;
            this.e = o0.code;
            this.f = o0.message;
            X x1 = new X();
            int v3 = m.Companion.readInt$okhttp(n0);
            for(int v1 = 0; v1 < v3; ++v1) {
                x1.addLenient$okhttp(n0.readUtf8LineStrict());
            }
            String s2 = x1.get(i.k);
            String s3 = x1.get(i.l);
            x1.removeAll(i.k);
            x1.removeAll(i.l);
            long v4 = 0L;
            this.i = s2 == null ? 0L : Long.parseLong(s2);
            if(s3 != null) {
                v4 = Long.parseLong(s3);
            }
            this.j = v4;
            this.g = x1.build();
            if(A.areEqual(this.a.scheme(), "https")) {
                String s4 = n0.readUtf8LineStrict();
                if(s4.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + s4 + '\"');
                }
                String s5 = n0.readUtf8LineStrict();
                z z0 = z.Companion.forJavaName(s5);
                List list0 = i.a(n0);
                List list1 = i.a(n0);
                if(n0.exhausted()) {
                    tlsVersion0 = TlsVersion.SSL_3_0;
                }
                else {
                    String s6 = n0.readUtf8LineStrict();
                    tlsVersion0 = TlsVersion.Companion.forJavaName(s6);
                }
                this.h = Handshake.Companion.get(tlsVersion0, z0, list0, list1);
            }
            else {
                this.h = null;
            }
            goto label_63;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            c.closeFinally(g00, throwable0);
            throw throwable1;
        }
    label_63:
        c.closeFinally(g00, null);
    }

    public static List a(n n0) {
        int v = m.Companion.readInt$okhttp(n0);
        if(v == -1) {
            return h0.emptyList();
        }
        try {
            CertificateFactory certificateFactory0 = CertificateFactory.getInstance("X.509");
            List list0 = new ArrayList(v);
            for(int v1 = 0; v1 < v; ++v1) {
                String s = n0.readUtf8LineStrict();
                l l0 = new l();
                ByteString byteString0 = ByteString.Companion.decodeBase64(s);
                if(byteString0 == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                l0.write(byteString0);
                ((ArrayList)list0).add(certificateFactory0.generateCertificate(l0.inputStream()));
            }
            return list0;
        }
        catch(CertificateException certificateException0) {
        }
        throw new IOException(certificateException0.getMessage());
    }

    public static void b(okio.m m0, List list0) {
        try {
            m0.writeDecimalLong(((long)list0.size())).writeByte(10);
            for(Object object0: list0) {
                byte[] arr_b = ((Certificate)object0).getEncoded();
                A.checkNotNullExpressionValue(arr_b, "bytes");
                m0.writeUtf8(okio.o.of$default(ByteString.Companion, arr_b, 0, 0, 3, null).base64()).writeByte(10);
            }
        }
        catch(CertificateEncodingException certificateEncodingException0) {
            throw new IOException(certificateEncodingException0.getMessage());
        }
    }

    public final boolean matches(w0 w00, D0 d00) {
        A.checkNotNullParameter(w00, "request");
        A.checkNotNullParameter(d00, "response");
        return A.areEqual(this.a, w00.url()) && A.areEqual(this.c, w00.method()) && m.Companion.varyMatches(d00, this.b, w00);
    }

    public final D0 response(k k0) {
        A.checkNotNullParameter(k0, "snapshot");
        String s = this.g.get("Content-Type");
        String s1 = this.g.get("Content-Length");
        w0 w00 = new v0().url(this.a).method(this.c, null).headers(this.b).build();
        return new C0().request(w00).protocol(this.d).code(this.e).message(this.f).headers(this.g).body(new f(k0, s, s1)).handshake(this.h).sentRequestAtMillis(this.i).receivedResponseAtMillis(this.j).build();
    }

    public final void writeTo(DiskLruCache.Editor diskLruCache$Editor0) {
        d0 d00 = this.a;
        Handshake handshake0 = this.h;
        Z z0 = this.g;
        Z z1 = this.b;
        A.checkNotNullParameter(diskLruCache$Editor0, "editor");
        okio.m m0 = N.buffer(diskLruCache$Editor0.newSink(0));
        try {
            m0.writeUtf8(d00.toString()).writeByte(10);
            m0.writeUtf8(this.c).writeByte(10);
            m0.writeDecimalLong(((long)z1.size())).writeByte(10);
            int v1 = z1.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                m0.writeUtf8(z1.name(v2)).writeUtf8(": ").writeUtf8(z1.value(v2)).writeByte(10);
            }
            m0.writeUtf8(new o(this.d, this.e, this.f).toString()).writeByte(10);
            m0.writeDecimalLong(((long)(z0.size() + 2))).writeByte(10);
            int v3 = z0.size();
            for(int v = 0; v < v3; ++v) {
                m0.writeUtf8(z0.name(v)).writeUtf8(": ").writeUtf8(z0.value(v)).writeByte(10);
            }
            m0.writeUtf8(i.k).writeUtf8(": ").writeDecimalLong(this.i).writeByte(10);
            m0.writeUtf8(i.l).writeUtf8(": ").writeDecimalLong(this.j).writeByte(10);
            if(A.areEqual(d00.scheme(), "https")) {
                m0.writeByte(10);
                A.checkNotNull(handshake0);
                m0.writeUtf8(handshake0.cipherSuite().javaName()).writeByte(10);
                i.b(m0, handshake0.peerCertificates());
                i.b(m0, handshake0.localCertificates());
                m0.writeUtf8(handshake0.tlsVersion().javaName()).writeByte(10);
            }
            goto label_38;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            c.closeFinally(m0, throwable0);
            throw throwable1;
        }
    label_38:
        c.closeFinally(m0, null);
    }
}

