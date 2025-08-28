package okhttp3.internal.connection;

import B.e;
import Zd.c;
import androidx.compose.animation.j0;
import be.f;
import be.k;
import ge.s;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import okhttp3.a;

public final class q {
    public static final o Companion;
    public final int a;
    public final long b;
    public final f c;
    public final p d;
    public final ConcurrentLinkedQueue e;

    static {
        q.Companion = new o(null);
    }

    public q(k k0, int v, long v1, TimeUnit timeUnit0) {
        A.checkNotNullParameter(k0, "taskRunner");
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        super();
        this.a = v;
        this.b = timeUnit0.toNanos(v1);
        this.c = k0.newQueue();
        this.d = new p(this, j0.r(new StringBuilder(), c.okHttpName, " ConnectionPool"));
        this.e = new ConcurrentLinkedQueue();
        if(v1 <= 0L) {
            throw new IllegalArgumentException(e.m(v1, "keepAliveDuration <= 0: ").toString());
        }
    }

    public final int a(n n0, long v) {
        if(c.assertionsEnabled && !Thread.holdsLock(n0)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + n0);
        }
        List list0 = n0.getCalls();
        int v1 = 0;
        while(v1 < list0.size()) {
            Reference reference0 = (Reference)list0.get(v1);
            if(reference0.get() == null) {
                A.checkNotNull(reference0, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                s.Companion.get().logCloseableLeak("A connection to " + n0.route().address().url() + " was leaked. Did you forget to close a response body?", ((h)reference0).getCallStackTrace());
                list0.remove(v1);
                n0.setNoNewExchanges(true);
                if(list0.isEmpty()) {
                    n0.setIdleAtNs$okhttp(v - this.b);
                    return 0;
                }
                if(false) {
                    break;
                }
            }
            else {
                ++v1;
            }
        }
        return list0.size();
    }

    public final boolean callAcquirePooledConnection(a a0, j j0, List list0, boolean z) {
        A.checkNotNullParameter(a0, "address");
        A.checkNotNullParameter(j0, "call");
        for(Object object0: this.e) {
            n n0 = (n)object0;
            A.checkNotNullExpressionValue(n0, "connection");
            __monitor_enter(n0);
            try {
                if((!z || n0.isMultiplexed$okhttp()) && n0.isEligible$okhttp(a0, list0)) {
                    j0.acquireConnectionNoEvents(n0);
                    goto label_14;
                }
                goto label_16;
            }
            catch(Throwable throwable0) {
            }
            __monitor_exit(n0);
            throw throwable0;
        label_14:
            __monitor_exit(n0);
            return true;
        label_16:
            __monitor_exit(n0);
        }
        return false;
    }

    public final long cleanup(long v) {
        long v4;
        int v1 = 0;
        long v2 = 0x8000000000000000L;
        Object object0 = null;
        int v3 = 0;
        for(Object object1: this.e) {
            n n0 = (n)object1;
            A.checkNotNullExpressionValue(n0, "connection");
            __monitor_enter(n0);
            try {
                if(this.a(n0, v) > 0) {
                    ++v3;
                }
                else {
                    ++v1;
                    v4 = v - n0.getIdleAtNs$okhttp();
                    goto label_19;
                }
                goto label_22;
            }
            catch(Throwable throwable0) {
                __monitor_exit(n0);
                throw throwable0;
            }
        label_19:
            if(v4 > v2) {
                object0 = n0;
                v2 = v4;
            }
        label_22:
            __monitor_exit(n0);
        }
        long v5 = this.b;
        if(v2 < v5 && v1 <= this.a) {
            if(v1 > 0) {
                return v5 - v2;
            }
            return v3 <= 0 ? -1L : v5;
        }
        A.checkNotNull(object0);
        __monitor_enter(object0);
        try {
            if(((n)object0).getCalls().isEmpty()) {
                if(((n)object0).getIdleAtNs$okhttp() + v2 == v) {
                    ((n)object0).setNoNewExchanges(true);
                    this.e.remove(object0);
                    goto label_39;
                }
                goto label_44;
            }
            goto label_46;
        }
        catch(Throwable throwable1) {
            __monitor_exit(object0);
            throw throwable1;
        }
    label_39:
        __monitor_exit(object0);
        c.closeQuietly(((n)object0).socket());
        if(this.e.isEmpty()) {
            this.c.cancelAll();
        }
        return 0L;
    label_44:
        __monitor_exit(object0);
        return 0L;
    label_46:
        __monitor_exit(object0);
        return 0L;
    }

    public final boolean connectionBecameIdle(n n0) {
        A.checkNotNullParameter(n0, "connection");
        if(c.assertionsEnabled && !Thread.holdsLock(n0)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + n0);
        }
        if(!n0.getNoNewExchanges() && this.a != 0) {
            f.schedule$default(this.c, this.d, 0L, 2, null);
            return false;
        }
        n0.setNoNewExchanges(true);
        this.e.remove(n0);
        if(this.e.isEmpty()) {
            this.c.cancelAll();
        }
        return true;
    }

    public final int connectionCount() {
        return this.e.size();
    }

    public final void evictAll() {
        Socket socket0;
        Iterator iterator0 = this.e.iterator();
        A.checkNotNullExpressionValue(iterator0, "connections.iterator()");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            n n0 = (n)object0;
            A.checkNotNullExpressionValue(n0, "connection");
            __monitor_enter(n0);
            try {
                if(n0.getCalls().isEmpty()) {
                    iterator0.remove();
                    n0.setNoNewExchanges(true);
                    socket0 = n0.socket();
                }
                else {
                    socket0 = null;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(n0);
                throw throwable0;
            }
            __monitor_exit(n0);
            if(socket0 != null) {
                c.closeQuietly(socket0);
            }
        }
        if(this.e.isEmpty()) {
            this.c.cancelAll();
        }
    }

    public final int idleConnectionCount() {
        ConcurrentLinkedQueue concurrentLinkedQueue0 = this.e;
        int v = 0;
        if(concurrentLinkedQueue0 == null || !concurrentLinkedQueue0.isEmpty()) {
            for(Object object0: concurrentLinkedQueue0) {
                n n0 = (n)object0;
                A.checkNotNullExpressionValue(n0, "it");
                __monitor_enter(n0);
                try {
                    boolean z = n0.getCalls().isEmpty();
                }
                catch(Throwable throwable0) {
                    __monitor_exit(n0);
                    throw throwable0;
                }
                __monitor_exit(n0);
                if(z) {
                    ++v;
                    if(v < 0) {
                        h0.throwCountOverflow();
                    }
                }
            }
        }
        return v;
    }

    public final void put(n n0) {
        A.checkNotNullParameter(n0, "connection");
        if(c.assertionsEnabled && !Thread.holdsLock(n0)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + n0);
        }
        this.e.add(n0);
        f.schedule$default(this.c, this.d, 0L, 2, null);
    }
}

