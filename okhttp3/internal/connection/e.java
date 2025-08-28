package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.jvm.internal.A;
import le.g;
import okhttp3.B0;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.T;
import okhttp3.Z;
import okhttp3.w0;
import okio.N;
import okio.e0;

public final class e {
    public final j a;
    public final T b;
    public final f c;
    public final ce.f d;
    public boolean e;
    public boolean f;
    public final n g;

    public e(j j0, T t0, f f0, ce.f f1) {
        A.checkNotNullParameter(j0, "call");
        A.checkNotNullParameter(t0, "eventListener");
        A.checkNotNullParameter(f0, "finder");
        A.checkNotNullParameter(f1, "codec");
        super();
        this.a = j0;
        this.b = t0;
        this.c = f0;
        this.d = f1;
        this.g = f1.getConnection();
    }

    public final void a(IOException iOException0) {
        this.f = true;
        this.c.trackFailure(iOException0);
        this.d.getConnection().trackFailure$okhttp(this.a, iOException0);
    }

    public final IOException bodyComplete(long v, boolean z, boolean z1, IOException iOException0) {
        if(iOException0 != null) {
            this.a(iOException0);
        }
        T t0 = this.b;
        j j0 = this.a;
        if(z1) {
            if(iOException0 == null) {
                t0.requestBodyEnd(j0, v);
            }
            else {
                t0.requestFailed(j0, iOException0);
            }
        }
        if(z) {
            if(iOException0 != null) {
                t0.responseFailed(j0, iOException0);
                return j0.messageDone$okhttp(this, z1, true, iOException0);
            }
            t0.responseBodyEnd(j0, v);
        }
        return j0.messageDone$okhttp(this, z1, z, iOException0);
    }

    public final void cancel() {
        this.d.cancel();
    }

    public final e0 createRequestBody(w0 w00, boolean z) {
        A.checkNotNullParameter(w00, "request");
        this.e = z;
        B0 b00 = w00.body();
        A.checkNotNull(b00);
        long v = b00.contentLength();
        this.b.requestBodyStart(this.a);
        return new c(this, this.d.createRequestBody(w00, v), v);
    }

    public final void detachWithViolence() {
        this.d.cancel();
        this.a.messageDone$okhttp(this, true, true, null);
    }

    public final void finishRequest() {
        try {
            this.d.finishRequest();
        }
        catch(IOException iOException0) {
            this.b.requestFailed(this.a, iOException0);
            this.a(iOException0);
            throw iOException0;
        }
    }

    public final void flushRequest() {
        try {
            this.d.flushRequest();
        }
        catch(IOException iOException0) {
            this.b.requestFailed(this.a, iOException0);
            this.a(iOException0);
            throw iOException0;
        }
    }

    public final j getCall$okhttp() {
        return this.a;
    }

    public final n getConnection$okhttp() {
        return this.g;
    }

    public final T getEventListener$okhttp() {
        return this.b;
    }

    public final f getFinder$okhttp() {
        return this.c;
    }

    public final boolean getHasFailure$okhttp() {
        return this.f;
    }

    public final boolean isCoalescedConnection$okhttp() {
        return !A.areEqual(this.c.getAddress$okhttp().url().host(), this.g.route().address().url().host());
    }

    public final boolean isDuplex$okhttp() {
        return this.e;
    }

    public final g newWebSocketStreams() {
        this.a.timeoutEarlyExit();
        return this.d.getConnection().newWebSocketStreams$okhttp(this);
    }

    public final void noNewExchangesOnConnection() {
        this.d.getConnection().noNewExchanges$okhttp();
    }

    public final void noRequestBody() {
        this.a.messageDone$okhttp(this, true, false, null);
    }

    public final H0 openResponseBody(D0 d00) {
        A.checkNotNullParameter(d00, "response");
        try {
            String s = D0.header$default(d00, "Content-Type", null, 2, null);
            long v = this.d.reportedContentLength(d00);
            return new ce.j(s, v, N.buffer(new d(this, this.d.openResponseBodySource(d00), v)));
        }
        catch(IOException iOException0) {
            this.b.responseFailed(this.a, iOException0);
            this.a(iOException0);
            throw iOException0;
        }
    }

    public final C0 readResponseHeaders(boolean z) {
        try {
            C0 c00 = this.d.readResponseHeaders(z);
            if(c00 != null) {
                c00.initExchange$okhttp(this);
                return c00;
            }
            return null;
        }
        catch(IOException iOException0) {
            this.b.responseFailed(this.a, iOException0);
            this.a(iOException0);
            throw iOException0;
        }
    }

    public final void responseHeadersEnd(D0 d00) {
        A.checkNotNullParameter(d00, "response");
        this.b.responseHeadersEnd(this.a, d00);
    }

    public final void responseHeadersStart() {
        this.b.responseHeadersStart(this.a);
    }

    public final Z trailers() {
        return this.d.trailers();
    }

    public final void webSocketUpgradeFailed() {
        this.bodyComplete(-1L, true, true, null);
    }

    public final void writeRequestHeaders(w0 w00) {
        j j0 = this.a;
        T t0 = this.b;
        A.checkNotNullParameter(w00, "request");
        try {
            t0.requestHeadersStart(j0);
            this.d.writeRequestHeaders(w00);
            t0.requestHeadersEnd(j0, w00);
        }
        catch(IOException iOException0) {
            t0.requestFailed(j0, iOException0);
            this.a(iOException0);
            throw iOException0;
        }
    }
}

