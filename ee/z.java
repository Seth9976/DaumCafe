package ee;

import Zd.c;
import androidx.compose.animation.j0;
import be.d;
import be.f;
import be.k;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.IntRef;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okio.n;

public final class z implements Closeable {
    public final Socket A;
    public static final int AWAIT_PING = 3;
    public final M B;
    public final q C;
    public static final i Companion = null;
    public final LinkedHashSet D;
    public static final int DEGRADED_PING = 2;
    public static final int DEGRADED_PONG_TIMEOUT_NS = 1000000000;
    public static final U E = null;
    public static final int INTERVAL_PING = 1;
    public static final int OKHTTP_CLIENT_WINDOW_SIZE = 0x1000000;
    public final boolean b;
    public final l c;
    public final LinkedHashMap d;
    public final String e;
    public int f;
    public int g;
    public boolean h;
    public final k i;
    public final f j;
    public final f k;
    public final f l;
    public final S m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public final U u;
    public U v;
    public long w;
    public long x;
    public long y;
    public long z;

    static {
        z.Companion = new i(null);
        U u0 = new U();
        u0.set(7, 0xFFFF);
        u0.set(5, 0x4000);
        z.E = u0;
    }

    public z(h h0) {
        A.checkNotNullParameter(h0, "builder");
        super();
        boolean z = h0.getClient$okhttp();
        this.b = z;
        this.c = h0.getListener$okhttp();
        this.d = new LinkedHashMap();
        String s = h0.getConnectionName$okhttp();
        this.e = s;
        this.g = h0.getClient$okhttp() ? 3 : 2;
        k k0 = h0.getTaskRunner$okhttp();
        this.i = k0;
        f f0 = k0.newQueue();
        this.j = f0;
        this.k = k0.newQueue();
        this.l = k0.newQueue();
        this.m = h0.getPushObserver$okhttp();
        U u0 = new U();
        if(h0.getClient$okhttp()) {
            u0.set(7, 0x1000000);
        }
        this.u = u0;
        this.v = z.E;
        this.z = (long)z.E.getInitialWindowSize();
        this.A = h0.getSocket$okhttp();
        this.B = new M(h0.getSink$okhttp(), z);
        this.C = new q(this, new F(h0.getSource$okhttp(), z));
        this.D = new LinkedHashSet();
        if(h0.getPingIntervalMillis$okhttp() != 0) {
            long v = TimeUnit.MILLISECONDS.toNanos(((long)h0.getPingIntervalMillis$okhttp()));
            f0.schedule(new w(s + " ping", this, v), v);
        }
    }

    public final K a(int v, List list0, boolean z) {
        K k0;
        int v1;
        M m0 = this.B;
        __monitor_enter(m0);
        try {
            __monitor_enter(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(m0);
            throw throwable0;
        }
        try {
            if(this.g > 0x3FFFFFFF) {
                this.shutdown(ErrorCode.REFUSED_STREAM);
            }
            if(this.h) {
                throw new ConnectionShutdownException();
            }
            v1 = this.g;
            this.g = v1 + 2;
            k0 = new K(v1, this, !z, false, null);
            boolean z1 = !z || this.y >= this.z || k0.getWriteBytesTotal() >= k0.getWriteBytesMaximum();
            if(k0.isOpen()) {
                this.d.put(v1, k0);
            }
            goto label_17;
        }
        catch(Throwable throwable1) {
        }
        try {
            __monitor_exit(this);
            throw throwable1;
        label_17:
            __monitor_exit(this);
            if(v == 0) {
                this.B.headers(!z, v1, list0);
            }
            else {
                if(this.b) {
                    throw new IllegalArgumentException("client streams shouldn\'t have associated stream IDs");
                }
                this.B.pushPromise(v, v1, list0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(m0);
            throw throwable0;
        }
        __monitor_exit(m0);
        if(z1) {
            this.B.flush();
        }
        return k0;
    }

    public static final void access$failConnection(z z0, IOException iOException0) {
        z0.getClass();
        z0.close$okhttp(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR, iOException0);
    }

    public static final long access$getAwaitPongsReceived$p(z z0) {
        return z0.s;
    }

    public static final Set access$getCurrentPushRequests$p(z z0) {
        return z0.D;
    }

    public static final U access$getDEFAULT_SETTINGS$cp() {
        return z.E;
    }

    public static final long access$getDegradedPongsReceived$p(z z0) {
        return z0.q;
    }

    public static final long access$getIntervalPingsSent$p(z z0) {
        return z0.n;
    }

    public static final long access$getIntervalPongsReceived$p(z z0) {
        return z0.o;
    }

    public static final S access$getPushObserver$p(z z0) {
        return z0.m;
    }

    public static final f access$getSettingsListenerQueue$p(z z0) {
        return z0.l;
    }

    public static final k access$getTaskRunner$p(z z0) {
        return z0.i;
    }

    public static final f access$getWriterQueue$p(z z0) {
        return z0.j;
    }

    public static final boolean access$isShutdown$p(z z0) {
        return z0.h;
    }

    public static final void access$setAwaitPongsReceived$p(z z0, long v) {
        z0.s = v;
    }

    public static final void access$setDegradedPongsReceived$p(z z0, long v) {
        z0.q = v;
    }

    public static final void access$setIntervalPingsSent$p(z z0, long v) {
        z0.n = v;
    }

    public static final void access$setIntervalPongsReceived$p(z z0, long v) {
        z0.o = v;
    }

    public static final void access$setShutdown$p(z z0, boolean z1) {
        z0.h = z1;
    }

    public static final void access$setWriteBytesMaximum$p(z z0, long v) {
        z0.z = v;
    }

    public final void awaitPong() {
        __monitor_enter(this);
        while(this.s < this.r) {
            try {
                A.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                this.wait();
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        __monitor_exit(this);
    }

    @Override
    public void close() {
        this.close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void close$okhttp(ErrorCode errorCode0, ErrorCode errorCode1, IOException iOException0) {
        Object[] arr_object;
        A.checkNotNullParameter(errorCode0, "connectionCode");
        A.checkNotNullParameter(errorCode1, "streamCode");
        if(c.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            this.shutdown(errorCode0);
        }
        catch(IOException unused_ex) {
        }
        __monitor_enter(this);
        try {
            if(this.d.isEmpty()) {
                arr_object = null;
            }
            else {
                arr_object = this.d.values().toArray(new K[0]);
                this.d.clear();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(((K[])arr_object) != null) {
            for(int v = 0; v < ((K[])arr_object).length; ++v) {
                K k0 = ((K[])arr_object)[v];
                try {
                    k0.close(errorCode1, iOException0);
                }
                catch(IOException unused_ex) {
                }
            }
        }
        try {
            this.B.close();
        }
        catch(IOException unused_ex) {
        }
        try {
            this.A.close();
        }
        catch(IOException unused_ex) {
        }
        this.j.shutdown();
        this.k.shutdown();
        this.l.shutdown();
    }

    public final void flush() {
        this.B.flush();
    }

    public final boolean getClient$okhttp() {
        return this.b;
    }

    public final String getConnectionName$okhttp() {
        return this.e;
    }

    public final int getLastGoodStreamId$okhttp() {
        return this.f;
    }

    public final l getListener$okhttp() {
        return this.c;
    }

    public final int getNextStreamId$okhttp() {
        return this.g;
    }

    public final U getOkHttpSettings() {
        return this.u;
    }

    public final U getPeerSettings() {
        return this.v;
    }

    public final long getReadBytesAcknowledged() {
        return this.x;
    }

    public final long getReadBytesTotal() {
        return this.w;
    }

    public final q getReaderRunnable() {
        return this.C;
    }

    public final Socket getSocket$okhttp() {
        return this.A;
    }

    public final K getStream(int v) {
        K k0;
        __monitor_enter(this);
        try {
            k0 = (K)this.d.get(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return k0;
    }

    public final Map getStreams$okhttp() {
        return this.d;
    }

    public final long getWriteBytesMaximum() {
        return this.z;
    }

    public final long getWriteBytesTotal() {
        return this.y;
    }

    public final M getWriter() {
        return this.B;
    }

    public final boolean isHealthy(long v) {
        __monitor_enter(this);
        if(this.h) {
            __monitor_exit(this);
            return false;
        }
        if(this.q < this.p && v >= this.t) {
            __monitor_exit(this);
            return false;
        }
        __monitor_exit(this);
        return true;
    }

    public final K newStream(List list0, boolean z) {
        A.checkNotNullParameter(list0, "requestHeaders");
        return this.a(0, list0, z);
    }

    public final int openStreamCount() {
        int v;
        __monitor_enter(this);
        try {
            v = this.d.size();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return v;
    }

    public final void pushDataLater$okhttp(int v, n n0, int v1, boolean z) {
        A.checkNotNullParameter(n0, "source");
        okio.l l0 = new okio.l();
        n0.require(((long)v1));
        n0.read(l0, ((long)v1));
        r r0 = new r(this.e + '[' + v + "] onData", true, this, v, l0, v1, z);
        this.k.schedule(r0, 0L);
    }

    public final void pushHeadersLater$okhttp(int v, List list0, boolean z) {
        A.checkNotNullParameter(list0, "requestHeaders");
        s s0 = new s(this.e + '[' + v + "] onHeaders", true, this, v, list0, z);
        this.k.schedule(s0, 0L);
    }

    public final void pushRequestLater$okhttp(int v, List list0) {
        A.checkNotNullParameter(list0, "requestHeaders");
        __monitor_enter(this);
        try {
            if(this.D.contains(v)) {
                this.writeSynResetLater$okhttp(v, ErrorCode.PROTOCOL_ERROR);
                goto label_4;
            }
            goto label_6;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_4:
        __monitor_exit(this);
        return;
        try {
        label_6:
            this.D.add(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        t t0 = new t(this.e + '[' + v + "] onRequest", true, this, v, list0);
        this.k.schedule(t0, 0L);
    }

    public final void pushResetLater$okhttp(int v, ErrorCode errorCode0) {
        A.checkNotNullParameter(errorCode0, "errorCode");
        u u0 = new u(this.e + '[' + v + "] onReset", true, this, v, errorCode0);
        this.k.schedule(u0, 0L);
    }

    public final K pushStream(int v, List list0, boolean z) {
        A.checkNotNullParameter(list0, "requestHeaders");
        if(this.b) {
            throw new IllegalStateException("Client cannot push requests.");
        }
        return this.a(v, list0, z);
    }

    public final boolean pushedStream$okhttp(int v) {
        return v != 0 && (v & 1) == 0;
    }

    public final K removeStream$okhttp(int v) {
        K k0;
        __monitor_enter(this);
        try {
            k0 = (K)this.d.remove(v);
            A.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            this.notifyAll();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return k0;
    }

    public final void sendDegradedPingLater$okhttp() {
        __monitor_enter(this);
        long v = this.p;
        if(this.q < v) {
            __monitor_exit(this);
            return;
        }
        this.p = v + 1L;
        this.t = System.nanoTime() + 1000000000L;
        __monitor_exit(this);
        v v1 = new v(j0.r(new StringBuilder(), this.e, " ping"), true, this);
        this.j.schedule(v1, 0L);
    }

    public final void setLastGoodStreamId$okhttp(int v) {
        this.f = v;
    }

    public final void setNextStreamId$okhttp(int v) {
        this.g = v;
    }

    public final void setPeerSettings(U u0) {
        A.checkNotNullParameter(u0, "<set-?>");
        this.v = u0;
    }

    public final void setSettings(U u0) {
        A.checkNotNullParameter(u0, "settings");
        M m0 = this.B;
        __monitor_enter(m0);
        try {
            __monitor_enter(this);
            try {
                if(this.h) {
                    throw new ConnectionShutdownException();
                }
                this.u.merge(u0);
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
            __monitor_exit(this);
            this.B.settings(u0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(m0);
            throw throwable0;
        }
        __monitor_exit(m0);
    }

    public final void shutdown(ErrorCode errorCode0) {
        Ref.IntRef ref$IntRef0;
        A.checkNotNullParameter(errorCode0, "statusCode");
        M m0 = this.B;
        __monitor_enter(m0);
        try {
            ref$IntRef0 = new Ref.IntRef();
            __monitor_enter(this);
            if(this.h) {
                __monitor_exit(this);
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(m0);
            throw throwable0;
        }
    label_7:
        __monitor_exit(m0);
        return;
        try {
        label_9:
            this.h = true;
            ref$IntRef0.element = this.f;
            __monitor_exit(this);
            this.B.goAway(this.f, errorCode0, c.EMPTY_BYTE_ARRAY);
        }
        catch(Throwable throwable0) {
            __monitor_exit(m0);
            throw throwable0;
        }
        __monitor_exit(m0);
    }

    public final void start() {
        z.start$default(this, false, null, 3, null);
    }

    public final void start(boolean z) {
        z.start$default(this, z, null, 2, null);
    }

    public final void start(boolean z, k k0) {
        A.checkNotNullParameter(k0, "taskRunner");
        if(z) {
            M m0 = this.B;
            m0.connectionPreface();
            m0.settings(this.u);
            int v = this.u.getInitialWindowSize();
            if(v != 0xFFFF) {
                m0.windowUpdate(0, ((long)(v - 0xFFFF)));
            }
        }
        k0.newQueue().schedule(new d(this.e, true, this.C), 0L);
    }

    public static void start$default(z z0, boolean z1, k k0, int v, Object object0) {
        if((v & 1) != 0) {
            z1 = true;
        }
        if((v & 2) != 0) {
            k0 = k.INSTANCE;
        }
        z0.start(z1, k0);
    }

    public final void updateConnectionFlowControl$okhttp(long v) {
        __monitor_enter(this);
        try {
            long v1 = this.w + v;
            this.w = v1;
            long v2 = v1 - this.x;
            if(v2 >= ((long)(this.u.getInitialWindowSize() / 2))) {
                this.writeWindowUpdateLater$okhttp(0, v2);
                this.x += v2;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void writeData(int v, boolean z, okio.l l0, long v1) {
        int v4;
        long v3;
        long v2;
        if(Long.compare(v1, 0L) == 0) {
            this.B.data(z, v, l0, 0);
            return;
        }
        while(v1 > 0L) {
            __monitor_enter(this);
            try {
                try {
                    while(true) {
                        v2 = this.y;
                        v3 = this.z;
                        if(v2 < v3) {
                            break;
                        }
                        if(!this.d.containsKey(v)) {
                            throw new IOException("stream closed");
                        }
                        A.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                        this.wait();
                    }
                }
                catch(InterruptedException unused_ex) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
                v4 = Math.min(((int)Math.min(v1, v3 - v2)), this.B.maxDataLength());
                this.y += (long)v4;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
            v1 -= (long)v4;
            this.B.data(z && v1 == 0L, v, l0, v4);
        }
    }

    public final void writeHeaders$okhttp(int v, boolean z, List list0) {
        A.checkNotNullParameter(list0, "alternating");
        this.B.headers(z, v, list0);
    }

    public final void writePing() {
        __monitor_enter(this);
        ++this.r;
        __monitor_exit(this);
        this.writePing(false, 3, 0x4F4B6F6B);
    }

    public final void writePing(boolean z, int v, int v1) {
        try {
            this.B.ping(z, v, v1);
        }
        catch(IOException iOException0) {
            this.close$okhttp(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR, iOException0);
        }
    }

    public final void writePingAndAwaitPong() {
        this.writePing();
        this.awaitPong();
    }

    public final void writeSynReset$okhttp(int v, ErrorCode errorCode0) {
        A.checkNotNullParameter(errorCode0, "statusCode");
        this.B.rstStream(v, errorCode0);
    }

    public final void writeSynResetLater$okhttp(int v, ErrorCode errorCode0) {
        A.checkNotNullParameter(errorCode0, "errorCode");
        x x0 = new x(this.e + '[' + v + "] writeSynReset", true, this, v, errorCode0);
        this.j.schedule(x0, 0L);
    }

    public final void writeWindowUpdateLater$okhttp(int v, long v1) {
        y y0 = new y(this.e + '[' + v + "] windowUpdate", true, this, v, v1);
        this.j.schedule(y0, 0L);
    }
}

