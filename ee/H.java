package ee;

import Zd.c;
import be.k;
import java.net.Socket;
import kotlin.jvm.internal.A;
import okio.N;
import okio.m;
import okio.n;

public final class h {
    public boolean a;
    public final k b;
    public l c;
    public String connectionName;
    public S d;
    public int e;
    public m sink;
    public Socket socket;
    public n source;

    public h(boolean z, k k0) {
        A.checkNotNullParameter(k0, "taskRunner");
        super();
        this.a = z;
        this.b = k0;
        this.c = l.REFUSE_INCOMING_STREAMS;
        this.d = S.CANCEL;
    }

    public final z build() {
        return new z(this);
    }

    public final boolean getClient$okhttp() {
        return this.a;
    }

    public final String getConnectionName$okhttp() {
        String s = this.connectionName;
        if(s != null) {
            return s;
        }
        A.throwUninitializedPropertyAccessException("connectionName");
        return null;
    }

    public final l getListener$okhttp() {
        return this.c;
    }

    public final int getPingIntervalMillis$okhttp() {
        return this.e;
    }

    public final S getPushObserver$okhttp() {
        return this.d;
    }

    public final m getSink$okhttp() {
        m m0 = this.sink;
        if(m0 != null) {
            return m0;
        }
        A.throwUninitializedPropertyAccessException("sink");
        return null;
    }

    public final Socket getSocket$okhttp() {
        Socket socket0 = this.socket;
        if(socket0 != null) {
            return socket0;
        }
        A.throwUninitializedPropertyAccessException("socket");
        return null;
    }

    public final n getSource$okhttp() {
        n n0 = this.source;
        if(n0 != null) {
            return n0;
        }
        A.throwUninitializedPropertyAccessException("source");
        return null;
    }

    public final k getTaskRunner$okhttp() {
        return this.b;
    }

    public final h listener(l l0) {
        A.checkNotNullParameter(l0, "listener");
        this.c = l0;
        return this;
    }

    public final h pingIntervalMillis(int v) {
        this.e = v;
        return this;
    }

    public final h pushObserver(S s0) {
        A.checkNotNullParameter(s0, "pushObserver");
        this.d = s0;
        return this;
    }

    public final void setClient$okhttp(boolean z) {
        this.a = z;
    }

    public final void setConnectionName$okhttp(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.connectionName = s;
    }

    public final void setListener$okhttp(l l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.c = l0;
    }

    public final void setPingIntervalMillis$okhttp(int v) {
        this.e = v;
    }

    public final void setPushObserver$okhttp(S s0) {
        A.checkNotNullParameter(s0, "<set-?>");
        this.d = s0;
    }

    public final void setSink$okhttp(m m0) {
        A.checkNotNullParameter(m0, "<set-?>");
        this.sink = m0;
    }

    public final void setSocket$okhttp(Socket socket0) {
        A.checkNotNullParameter(socket0, "<set-?>");
        this.socket = socket0;
    }

    public final void setSource$okhttp(n n0) {
        A.checkNotNullParameter(n0, "<set-?>");
        this.source = n0;
    }

    public final h socket(Socket socket0) {
        A.checkNotNullParameter(socket0, "socket");
        return h.socket$default(this, socket0, null, null, null, 14, null);
    }

    public final h socket(Socket socket0, String s) {
        A.checkNotNullParameter(socket0, "socket");
        A.checkNotNullParameter(s, "peerName");
        return h.socket$default(this, socket0, s, null, null, 12, null);
    }

    public final h socket(Socket socket0, String s, n n0) {
        A.checkNotNullParameter(socket0, "socket");
        A.checkNotNullParameter(s, "peerName");
        A.checkNotNullParameter(n0, "source");
        return h.socket$default(this, socket0, s, n0, null, 8, null);
    }

    public final h socket(Socket socket0, String s, n n0, m m0) {
        A.checkNotNullParameter(socket0, "socket");
        A.checkNotNullParameter(s, "peerName");
        A.checkNotNullParameter(n0, "source");
        A.checkNotNullParameter(m0, "sink");
        this.setSocket$okhttp(socket0);
        this.setConnectionName$okhttp((this.a ? c.okHttpName + ' ' + s : "MockWebServer " + s));
        this.setSource$okhttp(n0);
        this.setSink$okhttp(m0);
        return this;
    }

    public static h socket$default(h h0, Socket socket0, String s, n n0, m m0, int v, Object object0) {
        if((v & 2) != 0) {
            s = c.peerName(socket0);
        }
        if((v & 4) != 0) {
            n0 = N.buffer(N.source(socket0));
        }
        if((v & 8) != 0) {
            m0 = N.buffer(N.sink(socket0));
        }
        return h0.socket(socket0, s, n0, m0);
    }
}

