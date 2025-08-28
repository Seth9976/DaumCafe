package le;

import Zd.c;
import java.io.IOException;
import kotlin.jvm.internal.A;
import okhttp3.D0;
import okhttp3.internal.connection.e;
import okhttp3.r;
import okhttp3.s;
import okhttp3.w0;

public final class i implements s {
    public final l b;
    public final w0 c;

    public i(l l0, w0 w00) {
        super();
        this.b = l0;
        this.c = w00;
    }

    @Override  // okhttp3.s
    public void onFailure(r r0, IOException iOException0) {
        A.checkNotNullParameter(r0, "call");
        A.checkNotNullParameter(iOException0, "e");
        this.b.failWebSocket(iOException0, null);
    }

    @Override  // okhttp3.s
    public void onResponse(r r0, D0 d00) {
        g g0;
        A.checkNotNullParameter(r0, "call");
        A.checkNotNullParameter(d00, "response");
        e e0 = d00.exchange();
        try {
            this.b.checkUpgradeSuccess$okhttp(d00, e0);
            A.checkNotNull(e0);
            g0 = e0.newWebSocketStreams();
        }
        catch(IOException iOException0) {
            this.b.failWebSocket(iOException0, d00);
            c.closeQuietly(d00);
            if(e0 != null) {
                e0.webSocketUpgradeFailed();
            }
            return;
        }
        n n0 = n.Companion.parse(d00.headers());
        l.access$setExtensions$p(this.b, n0);
        if(!l.access$isValid(this.b, n0)) {
            l l0 = this.b;
            __monitor_enter(l0);
            try {
                l.access$getMessageAndCloseQueue$p(l0).clear();
                l0.close(1010, "unexpected Sec-WebSocket-Extensions in response header");
            }
            catch(Throwable throwable0) {
                __monitor_exit(l0);
                throw throwable0;
            }
            __monitor_exit(l0);
        }
        try {
            this.b.initReaderAndWriter(c.okHttpName + " WebSocket " + this.c.url().redact(), g0);
            this.b.getListener$okhttp().onOpen(this.b, d00);
            this.b.loopReader();
        }
        catch(Exception exception0) {
            this.b.failWebSocket(exception0, null);
        }
    }
}

