package le;

import Zd.c;
import be.f;
import be.k;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okhttp3.D0;
import okhttp3.L0;
import okhttp3.M0;
import okhttp3.Protocol;
import okhttp3.T;
import okhttp3.internal.connection.j;
import okhttp3.t0;
import okhttp3.w0;
import okio.ByteString;
import okio.o;

public final class l implements p, L0 {
    public static final e Companion = null;
    public static final long DEFAULT_MINIMUM_DEFLATE_SIZE = 0x400L;
    public final w0 a;
    public final M0 b;
    public final Random c;
    public final long d;
    public n e;
    public final long f;
    public final String g;
    public j h;
    public h i;
    public q j;
    public r k;
    public final f l;
    public String m;
    public g n;
    public final ArrayDeque o;
    public final ArrayDeque p;
    public long q;
    public boolean r;
    public int s;
    public String t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public boolean y;
    public static final List z;

    static {
        l.Companion = new e(null);
        l.z = f0.listOf(Protocol.HTTP_1_1);
    }

    public l(k k0, w0 w00, M0 m00, Random random0, long v, n n0, long v1) {
        A.checkNotNullParameter(k0, "taskRunner");
        A.checkNotNullParameter(w00, "originalRequest");
        A.checkNotNullParameter(m00, "listener");
        A.checkNotNullParameter(random0, "random");
        super();
        this.a = w00;
        this.b = m00;
        this.c = random0;
        this.d = v;
        this.e = n0;
        this.f = v1;
        this.l = k0.newQueue();
        this.o = new ArrayDeque();
        this.p = new ArrayDeque();
        this.s = -1;
        if(!A.areEqual("GET", w00.method())) {
            throw new IllegalArgumentException(("Request must be GET: " + w00.method()).toString());
        }
        byte[] arr_b = new byte[16];
        random0.nextBytes(arr_b);
        this.g = o.of$default(ByteString.Companion, arr_b, 0, 0, 3, null).base64();
    }

    public final void a() {
        if(c.assertionsEnabled && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        h h0 = this.i;
        if(h0 != null) {
            f.schedule$default(this.l, h0, 0L, 2, null);
        }
    }

    public static final ArrayDeque access$getMessageAndCloseQueue$p(l l0) {
        return l0.p;
    }

    public static final String access$getName$p(l l0) {
        return l0.m;
    }

    public static final boolean access$isValid(l l0, n n0) {
        l0.getClass();
        return !n0.unknownValues && n0.clientMaxWindowBits == null && (n0.serverMaxWindowBits == null || new Z7.q(8, 15).contains(((int)n0.serverMaxWindowBits)));
    }

    public static final void access$setExtensions$p(l l0, n n0) {
        l0.e = n0;
    }

    public final void awaitTermination(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        this.l.idleLatch().await(v, timeUnit0);
    }

    public final boolean b(int v, ByteString byteString0) {
        __monitor_enter(this);
        try {
            if(!this.u && !this.r) {
                if(this.q + ((long)byteString0.size()) > 0x1000000L) {
                    this.close(1001, null);
                    goto label_4;
                }
                goto label_6;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_4:
        __monitor_exit(this);
        return false;
        try {
        label_6:
            this.q += (long)byteString0.size();
            le.f f0 = new le.f(v, byteString0);
            this.p.add(f0);
            this.a();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return true;
    label_16:
        __monitor_exit(this);
        return false;
    }

    @Override  // okhttp3.L0
    public void cancel() {
        j j0 = this.h;
        A.checkNotNull(j0);
        j0.cancel();
    }

    public final void checkUpgradeSuccess$okhttp(D0 d00, okhttp3.internal.connection.e e0) {
        A.checkNotNullParameter(d00, "response");
        if(d00.code() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was \'" + d00.code() + ' ' + d00.message() + '\'');
        }
        String s = D0.header$default(d00, "Connection", null, 2, null);
        if(!N.equals("Upgrade", s, true)) {
            throw new ProtocolException("Expected \'Connection\' header value \'Upgrade\' but was \'" + s + '\'');
        }
        String s1 = D0.header$default(d00, "Upgrade", null, 2, null);
        if(!N.equals("websocket", s1, true)) {
            throw new ProtocolException("Expected \'Upgrade\' header value \'websocket\' but was \'" + s1 + '\'');
        }
        String s2 = D0.header$default(d00, "Sec-WebSocket-Accept", null, 2, null);
        String s3 = ByteString.Companion.encodeUtf8(this.g + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
        if(!A.areEqual(s3, s2)) {
            throw new ProtocolException("Expected \'Sec-WebSocket-Accept\' header value \'" + s3 + "\' but was \'" + s2 + '\'');
        }
        if(e0 == null) {
            throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
        }
    }

    @Override  // okhttp3.L0
    public boolean close(int v, String s) {
        return this.close(v, s, 60000L);
    }

    public final boolean close(int v, String s, long v1) {
        ByteString byteString0;
        __monitor_enter(this);
        try {
            le.o.INSTANCE.validateCloseCode(v);
            if(s == null) {
                byteString0 = null;
            }
            else {
                byteString0 = ByteString.Companion.encodeUtf8(s);
                if(((long)byteString0.size()) > 0x7BL) {
                    throw new IllegalArgumentException(("reason.size() > 123: " + s).toString());
                }
            }
            if(!this.u && !this.r) {
                this.r = true;
                d d0 = new d(v, byteString0, v1);
                this.p.add(d0);
                this.a();
                goto label_16;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_16:
        __monitor_exit(this);
        return true;
    label_18:
        __monitor_exit(this);
        return false;
    }

    public final void connect(t0 t00) {
        A.checkNotNullParameter(t00, "client");
        w0 w00 = this.a;
        if(w00.header("Sec-WebSocket-Extensions") != null) {
            this.failWebSocket(new ProtocolException("Request header not permitted: \'Sec-WebSocket-Extensions\'"), null);
            return;
        }
        t0 t01 = t00.newBuilder().eventListener(T.NONE).protocols(l.z).build();
        w0 w01 = w00.newBuilder().header("Upgrade", "websocket").header("Connection", "Upgrade").header("Sec-WebSocket-Key", this.g).header("Sec-WebSocket-Version", "13").header("Sec-WebSocket-Extensions", "permessage-deflate").build();
        j j0 = new j(t01, w01, true);
        this.h = j0;
        A.checkNotNull(j0);
        j0.enqueue(new i(this, w01));
    }

    public final void failWebSocket(Exception exception0, D0 d00) {
        r r0;
        q q0;
        g g0;
        A.checkNotNullParameter(exception0, "e");
        __monitor_enter(this);
        try {
            if(!this.u) {
                this.u = true;
                g0 = this.n;
                this.n = null;
                q0 = this.j;
                this.j = null;
                r0 = this.k;
                this.k = null;
                this.l.shutdown();
                goto label_15;
            }
            goto label_33;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_15:
        __monitor_exit(this);
        try {
            this.b.onFailure(this, exception0, d00);
        }
        catch(Throwable throwable1) {
            if(g0 != null) {
                c.closeQuietly(g0);
            }
            if(q0 != null) {
                c.closeQuietly(q0);
            }
            if(r0 != null) {
                c.closeQuietly(r0);
            }
            throw throwable1;
        }
        if(g0 != null) {
            c.closeQuietly(g0);
        }
        if(q0 != null) {
            c.closeQuietly(q0);
        }
        if(r0 != null) {
            c.closeQuietly(r0);
        }
        return;
    label_33:
        __monitor_exit(this);
    }

    public final M0 getListener$okhttp() {
        return this.b;
    }

    public final void initReaderAndWriter(String s, g g0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(g0, "streams");
        n n0 = this.e;
        A.checkNotNull(n0);
        __monitor_enter(this);
        try {
            this.m = s;
            this.n = g0;
            boolean z = n0.noContextTakeover(g0.getClient());
            this.k = new r(g0.getClient(), g0.getSink(), this.c, n0.perMessageDeflate, z, this.f);
            this.i = new h(this);
            long v = this.d;
            if(v != 0L) {
                long v1 = TimeUnit.MILLISECONDS.toNanos(v);
                le.j j0 = new le.j(s + " ping", this, v1);
                this.l.schedule(j0, v1);
            }
            if(!this.p.isEmpty()) {
                this.a();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        boolean z1 = n0.noContextTakeover(!g0.getClient());
        this.j = new q(g0.getClient(), g0.getSource(), this, n0.perMessageDeflate, z1);
    }

    public final void loopReader() {
        while(this.s == -1) {
            q q0 = this.j;
            A.checkNotNull(q0);
            q0.processNextFrame();
        }
    }

    @Override  // le.p
    public void onReadClose(int v, String s) {
        r r0;
        q q0;
        g g0;
        A.checkNotNullParameter(s, "reason");
        if(v == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        __monitor_enter(this);
        try {
            if(this.s != -1) {
                throw new IllegalStateException("already closed");
            }
            this.s = v;
            this.t = s;
            g0 = null;
            if(!this.r || !this.p.isEmpty()) {
                q0 = null;
                r0 = null;
            }
            else {
                g g1 = this.n;
                this.n = null;
                q0 = this.j;
                this.j = null;
                r0 = this.k;
                this.k = null;
                this.l.shutdown();
                g0 = g1;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        try {
            this.b.onClosing(this, v, s);
            if(g0 != null) {
                this.b.onClosed(this, v, s);
            }
        }
        catch(Throwable throwable1) {
            if(g0 != null) {
                c.closeQuietly(g0);
            }
            if(q0 != null) {
                c.closeQuietly(q0);
            }
            if(r0 != null) {
                c.closeQuietly(r0);
            }
            throw throwable1;
        }
        if(g0 != null) {
            c.closeQuietly(g0);
        }
        if(q0 != null) {
            c.closeQuietly(q0);
        }
        if(r0 != null) {
            c.closeQuietly(r0);
        }
    }

    @Override  // le.p
    public void onReadMessage(String s) {
        A.checkNotNullParameter(s, "text");
        this.b.onMessage(this, s);
    }

    @Override  // le.p
    public void onReadMessage(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "bytes");
        this.b.onMessage(this, byteString0);
    }

    @Override  // le.p
    public void onReadPing(ByteString byteString0) {
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(byteString0, "payload");
            if(!this.u && (!this.r || !this.p.isEmpty())) {
                this.o.add(byteString0);
                this.a();
                ++this.w;
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return;
    label_12:
        __monitor_exit(this);
    }

    @Override  // le.p
    public void onReadPong(ByteString byteString0) {
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(byteString0, "payload");
            ++this.x;
            this.y = false;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final boolean pong(ByteString byteString0) {
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(byteString0, "payload");
            if(!this.u && (!this.r || !this.p.isEmpty())) {
                this.o.add(byteString0);
                this.a();
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        return true;
    label_11:
        __monitor_exit(this);
        return false;
    }

    public final boolean processNextFrame() {
        try {
            q q0 = this.j;
            A.checkNotNull(q0);
            q0.processNextFrame();
            if(this.s == -1) {
                return true;
            }
        }
        catch(Exception exception0) {
            this.failWebSocket(exception0, null);
        }
        return false;
    }

    @Override  // okhttp3.L0
    public long queueSize() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.q;
    }

    public final int receivedPingCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.w;
    }

    public final int receivedPongCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.x;
    }

    @Override  // okhttp3.L0
    public w0 request() {
        return this.a;
    }

    @Override  // okhttp3.L0
    public boolean send(String s) {
        A.checkNotNullParameter(s, "text");
        return this.b(1, ByteString.Companion.encodeUtf8(s));
    }

    @Override  // okhttp3.L0
    public boolean send(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "bytes");
        return this.b(2, byteString0);
    }

    public final int sentPingCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.v;
    }

    public final void tearDown() {
        this.l.shutdown();
        this.l.idleLatch().await(10L, TimeUnit.SECONDS);
    }

    public final boolean writeOneFrame$okhttp() {
        le.f f0;
        r r1;
        q q0;
        g g0;
        String s;
        int v;
        Object object2;
        Object object1;
        Object object0;
        r r0;
        __monitor_enter(this);
        try {
            if(!this.u) {
                r0 = this.k;
                object0 = this.o.poll();
                object1 = null;
                if(object0 == null) {
                    object2 = this.p.poll();
                    if(object2 instanceof d) {
                        v = this.s;
                        s = this.t;
                        if(v == -1) {
                            long v1 = ((d)object2).getCancelAfterCloseMillis();
                            long v2 = TimeUnit.MILLISECONDS.toNanos(v1);
                            le.k k0 = new le.k(this.m + " cancel", true, this);
                            this.l.schedule(k0, v2);
                            g0 = null;
                            q0 = null;
                            r1 = null;
                        }
                        else {
                            g0 = this.n;
                            this.n = null;
                            q0 = this.j;
                            this.j = null;
                            r1 = this.k;
                            this.k = null;
                            this.l.shutdown();
                        }
                    }
                    else {
                        goto label_27;
                    }
                    object1 = object2;
                }
                else {
                    goto label_37;
                }
                goto label_46;
            }
            goto label_86;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_27:
        if(object2 == null) {
            __monitor_exit(this);
            return false;
        }
        s = null;
        q0 = null;
        r1 = null;
        v = -1;
        g0 = null;
        try {
            object1 = object2;
            goto label_46;
        label_37:
            s = null;
            q0 = null;
            r1 = null;
            v = -1;
            g0 = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_46:
        __monitor_exit(this);
        try {
            if(object0 != null) {
                goto label_68;
            }
            else if(!(object1 instanceof le.f)) {
                if(!(object1 instanceof d)) {
                    throw new AssertionError();
                }
                A.checkNotNull(r0);
                r0.writeClose(((d)object1).getCode(), ((d)object1).getReason());
                if(g0 != null) {
                    A.checkNotNull(s);
                    this.b.onClosed(this, v, s);
                }
            }
            else {
                f0 = (le.f)object1;
                A.checkNotNull(r0);
                r0.writeMessageFrame(f0.getFormatOpcode(), f0.getData());
                __monitor_enter(this);
                this.q -= (long)f0.getData().size();
                goto label_66;
            }
            goto label_79;
        }
        catch(Throwable throwable1) {
            goto label_72;
        }
        try {
            this.q -= (long)f0.getData().size();
            goto label_66;
        }
        catch(Throwable throwable2) {
            try {
                __monitor_exit(this);
                throw throwable2;
            label_66:
                __monitor_exit(this);
                goto label_79;
            label_68:
                A.checkNotNull(r0);
                r0.writePong(((ByteString)object0));
                goto label_79;
            label_72:
                if(g0 != null) {
                    goto label_73;
                }
                goto label_74;
            }
            catch(Throwable throwable1) {
                goto label_72;
            }
        }
    label_73:
        c.closeQuietly(g0);
    label_74:
        if(q0 != null) {
            c.closeQuietly(q0);
        }
        if(r1 != null) {
            c.closeQuietly(r1);
        }
        throw throwable1;
    label_79:
        if(g0 != null) {
            c.closeQuietly(g0);
        }
        if(q0 != null) {
            c.closeQuietly(q0);
        }
        if(r1 != null) {
            c.closeQuietly(r1);
        }
        return true;
    label_86:
        __monitor_exit(this);
        return false;
    }

    public final void writePingFrame$okhttp() {
        __monitor_enter(this);
        if(this.u) {
            __monitor_exit(this);
            return;
        }
        r r0 = this.k;
        if(r0 == null) {
            __monitor_exit(this);
            return;
        }
        int v = this.y ? this.v : -1;
        ++this.v;
        this.y = true;
        __monitor_exit(this);
        if(v != -1) {
            StringBuilder stringBuilder0 = new StringBuilder("sent ping but didn\'t receive pong within ");
            stringBuilder0.append(this.d);
            stringBuilder0.append("ms (after ");
            this.failWebSocket(new SocketTimeoutException(B.e.l(v - 1, " successful ping/pongs)", stringBuilder0)), null);
            return;
        }
        try {
            r0.writePing(ByteString.EMPTY);
        }
        catch(IOException iOException0) {
            this.failWebSocket(iOException0, null);
        }
    }
}

