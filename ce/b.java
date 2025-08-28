package ce;

import Zd.c;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okhttp3.B0;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.internal.connection.e;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.w0;
import okio.m;

public final class b implements h0 {
    public final boolean a;

    public b(boolean z) {
        super();
        this.a = z;
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        boolean z1;
        boolean z;
        C0 c00;
        A.checkNotNullParameter(e00, "chain");
        e e0 = ((i)e00).getExchange$okhttp();
        A.checkNotNull(e0);
        w0 w00 = ((i)e00).getRequest$okhttp();
        B0 b00 = w00.body();
        long v = System.currentTimeMillis();
        Long long0 = null;
        try {
            e0.writeRequestHeaders(w00);
            if(!h.permitsRequestBody(w00.method()) || b00 == null) {
                goto label_27;
            }
            else {
                if(N.equals("100-continue", w00.header("Expect"), true)) {
                    e0.flushRequest();
                    c00 = e0.readResponseHeaders(true);
                    goto label_12;
                }
                else {
                    goto label_16;
                }
                goto label_18;
            }
            goto label_35;
        }
        catch(IOException iOException0) {
            z = true;
            c00 = null;
            goto label_39;
        }
        try {
        label_12:
            z = true;
            e0.responseHeadersStart();
            z = false;
            goto label_18;
        }
        catch(IOException iOException0) {
            goto label_39;
        }
        try {
        label_16:
            z = true;
            c00 = null;
        }
        catch(IOException iOException0) {
            z = true;
            c00 = null;
            goto label_39;
        }
        try {
        label_18:
            if(c00 == null) {
                m m0 = okio.N.buffer(e0.createRequestBody(w00, false));
                b00.writeTo(m0);
                m0.close();
            }
            else {
                e0.noRequestBody();
                if(!e0.getConnection$okhttp().isMultiplexed$okhttp()) {
                    e0.noNewExchangesOnConnection();
                }
            }
            goto label_35;
        }
        catch(IOException iOException0) {
            goto label_39;
        }
        try {
        label_27:
            e0.noRequestBody();
            z = true;
            c00 = null;
        }
        catch(IOException iOException0) {
            z = true;
            c00 = null;
            goto label_39;
        }
        try {
        label_35:
            e0.finishRequest();
            iOException0 = null;
            goto label_41;
        }
        catch(IOException iOException0) {
        }
    label_39:
        if(iOException0 instanceof ConnectionShutdownException || !e0.getHasFailure$okhttp()) {
            throw iOException0;
        }
        try {
        label_41:
            if(c00 == null) {
                c00 = e0.readResponseHeaders(false);
                A.checkNotNull(c00);
                if(z) {
                    e0.responseHeadersStart();
                    z = false;
                }
            }
            D0 d00 = c00.request(w00).handshake(e0.getConnection$okhttp().handshake()).sentRequestAtMillis(v).receivedResponseAtMillis(System.currentTimeMillis()).build();
            int v1 = d00.code();
            if(v1 == 100) {
                z1 = true;
            }
            else if(102 > v1 || v1 >= 200) {
                z1 = false;
            }
            else {
                z1 = true;
            }
            if(z1) {
                C0 c01 = e0.readResponseHeaders(false);
                A.checkNotNull(c01);
                if(z) {
                    e0.responseHeadersStart();
                }
                d00 = c01.request(w00).handshake(e0.getConnection$okhttp().handshake()).sentRequestAtMillis(v).receivedResponseAtMillis(System.currentTimeMillis()).build();
                v1 = d00.code();
            }
            e0.responseHeadersEnd(d00);
            D0 d01 = !this.a || v1 != 101 ? d00.newBuilder().body(e0.openResponseBody(d00)).build() : d00.newBuilder().body(c.EMPTY_RESPONSE).build();
            if(N.equals("close", d01.request().header("Connection"), true) || N.equals("close", D0.header$default(d01, "Connection", null, 2, null), true)) {
                e0.noNewExchangesOnConnection();
            }
            if(v1 == 204 || v1 == 205) {
                H0 h00 = d01.body();
                if((h00 == null ? -1L : h00.contentLength()) > 0L) {
                    StringBuilder stringBuilder0 = new StringBuilder("HTTP ");
                    stringBuilder0.append(v1);
                    stringBuilder0.append(" had non-zero Content-Length: ");
                    H0 h01 = d01.body();
                    if(h01 != null) {
                        long0 = h01.contentLength();
                    }
                    stringBuilder0.append(long0);
                    throw new ProtocolException(stringBuilder0.toString());
                }
            }
            return d01;
        label_80:
            if(iOException0 == null) {
                throw iOException1;
            }
        }
        catch(IOException iOException1) {
            goto label_80;
        }
        g.addSuppressed(iOException0, iOException1);
        throw iOException0;
    }
}

