package ce;

import Zd.c;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okhttp3.B0;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.G;
import okhttp3.H0;
import okhttp3.H;
import okhttp3.J;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.j0;
import okhttp3.v0;
import okhttp3.w0;
import okio.B;

public final class a implements h0 {
    public final J a;

    public a(J j0) {
        A.checkNotNullParameter(j0, "cookieJar");
        super();
        this.a = j0;
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        boolean z;
        A.checkNotNullParameter(e00, "chain");
        w0 w00 = ((i)e00).request();
        v0 v00 = w00.newBuilder();
        B0 b00 = w00.body();
        if(b00 != null) {
            j0 j00 = b00.contentType();
            if(j00 != null) {
                v00.header("Content-Type", j00.toString());
            }
            long v = b00.contentLength();
            if(Long.compare(v, -1L) == 0) {
                v00.header("Transfer-Encoding", "chunked");
                v00.removeHeader("Content-Length");
            }
            else {
                v00.header("Content-Length", String.valueOf(v));
                v00.removeHeader("Transfer-Encoding");
            }
        }
        int v1 = 0;
        if(w00.header("Host") == null) {
            v00.header("Host", c.toHostHeader$default(w00.url(), false, 1, null));
        }
        if(w00.header("Connection") == null) {
            v00.header("Connection", "Keep-Alive");
        }
        if(w00.header("Accept-Encoding") != null || w00.header("Range") != null) {
            z = false;
        }
        else {
            v00.header("Accept-Encoding", "gzip");
            z = true;
        }
        J j0 = this.a;
        List list0 = ((H)j0).loadForRequest(w00.url());
        if(!list0.isEmpty()) {
            StringBuilder stringBuilder0 = new StringBuilder();
            for(Object object0: list0) {
                if(v1 < 0) {
                    kotlin.collections.h0.throwIndexOverflow();
                }
                if(v1 > 0) {
                    stringBuilder0.append("; ");
                }
                stringBuilder0.append(((G)object0).name());
                stringBuilder0.append('=');
                stringBuilder0.append(((G)object0).value());
                ++v1;
            }
            String s = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
            v00.header("Cookie", s);
        }
        if(w00.header("User-Agent") == null) {
            v00.header("User-Agent", "okhttp/4.12.0");
        }
        D0 d00 = ((i)e00).proceed(v00.build());
        g.receiveHeaders(j0, w00.url(), d00.headers());
        C0 c00 = d00.newBuilder().request(w00);
        if(z && N.equals("gzip", D0.header$default(d00, "Content-Encoding", null, 2, null), true) && g.promisesBody(d00)) {
            H0 h00 = d00.body();
            if(h00 != null) {
                B b0 = new B(h00.source());
                c00.headers(d00.headers().newBuilder().removeAll("Content-Encoding").removeAll("Content-Length").build());
                c00.body(new j(D0.header$default(d00, "Content-Type", null, 2, null), -1L, okio.N.buffer(b0)));
            }
        }
        return c00.build();
    }
}

