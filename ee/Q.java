package ee;

import U7.a;
import Zd.c;
import java.io.IOException;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
import okio.n;

public final class q implements a, E {
    public final F b;
    public final z c;

    public q(z z0, F f0) {
        A.checkNotNullParameter(f0, "reader");
        this.c = z0;
        super();
        this.b = f0;
    }

    @Override  // ee.E
    public void ackSettings() {
    }

    @Override  // ee.E
    public void alternateService(int v, String s, ByteString byteString0, String s1, int v1, long v2) {
        A.checkNotNullParameter(s, "origin");
        A.checkNotNullParameter(byteString0, "protocol");
        A.checkNotNullParameter(s1, "host");
    }

    public final void applyAndAckSettings(boolean z, U u0) {
        K[] arr_k;
        long v;
        A.checkNotNullParameter(u0, "settings");
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        M m0 = this.c.getWriter();
        z z1 = this.c;
        __monitor_enter(m0);
        try {
            __monitor_enter(z1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(m0);
            throw throwable0;
        }
        try {
            U u1 = z1.getPeerSettings();
            if(!z) {
                U u2 = new U();
                u2.merge(u1);
                u2.merge(u0);
                u0 = u2;
            }
            ref$ObjectRef0.element = u0;
            v = ((long)u0.getInitialWindowSize()) - ((long)u1.getInitialWindowSize());
            arr_k = Long.compare(v, 0L) == 0 || z1.getStreams$okhttp().isEmpty() ? null : ((K[])z1.getStreams$okhttp().values().toArray(new K[0]));
            z1.setPeerSettings(((U)ref$ObjectRef0.element));
            z.access$getSettingsListenerQueue$p(z1).schedule(new m(z1.getConnectionName$okhttp() + " onSettings", true, z1, ref$ObjectRef0), 0L);
            goto label_22;
        }
        catch(Throwable throwable1) {
        }
        try {
            __monitor_exit(z1);
            throw throwable1;
        label_22:
            __monitor_exit(z1);
            try {
                z1.getWriter().applyAndAckSettings(((U)ref$ObjectRef0.element));
            }
            catch(IOException iOException0) {
                z.access$failConnection(z1, iOException0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(m0);
            throw throwable0;
        }
        __monitor_exit(m0);
        if(arr_k != null) {
            for(int v1 = 0; v1 < arr_k.length; ++v1) {
                K k0 = arr_k[v1];
                __monitor_enter(k0);
                try {
                    k0.addBytesToWriteWindow(v);
                }
                catch(Throwable throwable2) {
                    __monitor_exit(k0);
                    throw throwable2;
                }
                __monitor_exit(k0);
            }
        }
    }

    @Override  // ee.E
    public void data(boolean z, int v, n n0, int v1) {
        A.checkNotNullParameter(n0, "source");
        z z1 = this.c;
        if(z1.pushedStream$okhttp(v)) {
            z1.pushDataLater$okhttp(v, n0, v1, z);
            return;
        }
        K k0 = z1.getStream(v);
        if(k0 == null) {
            z1.writeSynResetLater$okhttp(v, ErrorCode.PROTOCOL_ERROR);
            z1.updateConnectionFlowControl$okhttp(((long)v1));
            n0.skip(((long)v1));
            return;
        }
        k0.receiveData(n0, v1);
        if(z) {
            k0.receiveHeaders(c.EMPTY_HEADERS, true);
        }
    }

    public final F getReader$okhttp() {
        return this.b;
    }

    @Override  // ee.E
    public void goAway(int v, ErrorCode errorCode0, ByteString byteString0) {
        Object[] arr_object;
        A.checkNotNullParameter(errorCode0, "errorCode");
        A.checkNotNullParameter(byteString0, "debugData");
        byteString0.size();
        z z0 = this.c;
        __monitor_enter(z0);
        try {
            arr_object = z0.getStreams$okhttp().values().toArray(new K[0]);
            z.access$setShutdown$p(z0, true);
        }
        catch(Throwable throwable0) {
            __monitor_exit(z0);
            throw throwable0;
        }
        __monitor_exit(z0);
        for(int v1 = 0; v1 < ((K[])arr_object).length; ++v1) {
            K k0 = ((K[])arr_object)[v1];
            if(k0.getId() > v && k0.isLocallyInitiated()) {
                k0.receiveRstStream(ErrorCode.REFUSED_STREAM);
                this.c.removeStream$okhttp(k0.getId());
            }
        }
    }

    @Override  // ee.E
    public void headers(boolean z, int v, int v1, List list0) {
        K k0;
        A.checkNotNullParameter(list0, "headerBlock");
        if(this.c.pushedStream$okhttp(v)) {
            this.c.pushHeadersLater$okhttp(v, list0, z);
            return;
        }
        z z1 = this.c;
        __monitor_enter(z1);
        try {
            k0 = z1.getStream(v);
            if(k0 == null) {
                goto label_8;
            }
            goto label_27;
        }
        catch(Throwable throwable0) {
            __monitor_exit(z1);
            throw throwable0;
        }
    label_8:
        if(z.access$isShutdown$p(z1)) {
            __monitor_exit(z1);
            return;
        }
        if(v <= z1.getLastGoodStreamId$okhttp()) {
            __monitor_exit(z1);
            return;
        }
        if(v % 2 == z1.getNextStreamId$okhttp() % 2) {
            __monitor_exit(z1);
            return;
        }
        try {
            K k1 = new K(v, z1, false, z, c.toHeaders(list0));
            z1.setLastGoodStreamId$okhttp(v);
            z1.getStreams$okhttp().put(v, k1);
            z.access$getTaskRunner$p(z1).newQueue().schedule(new ee.n(z1.getConnectionName$okhttp() + '[' + v + "] onStream", true, z1, k1), 0L);
        }
        catch(Throwable throwable0) {
            __monitor_exit(z1);
            throw throwable0;
        }
        __monitor_exit(z1);
        return;
    label_27:
        __monitor_exit(z1);
        k0.receiveHeaders(c.toHeaders(list0), z);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public void invoke() {
        ErrorCode errorCode0;
        F f0;
        z z0;
        try {
            z0 = this.c;
            f0 = this.b;
            errorCode0 = ErrorCode.INTERNAL_ERROR;
            f0.readConnectionPreface(this);
            while(f0.nextFrame(false, this)) {
            }
        }
        catch(IOException iOException0) {
            z0.close$okhttp(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR, iOException0);
            c.closeQuietly(f0);
            return;
        }
        catch(Throwable throwable0) {
            z0.close$okhttp(errorCode0, errorCode0, null);
            c.closeQuietly(f0);
            throw throwable0;
        }
        z0.close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
        c.closeQuietly(f0);
    }

    @Override  // ee.E
    public void ping(boolean z, int v, int v1) {
        if(z) {
            z z1 = this.c;
            __monitor_enter(z1);
            try {
                switch(v) {
                    case 1: {
                        z.access$setIntervalPongsReceived$p(z1, z.access$getIntervalPongsReceived$p(z1) + 1L);
                        goto label_16;
                    }
                    case 2: {
                        z.access$setDegradedPongsReceived$p(z1, z.access$getDegradedPongsReceived$p(z1) + 1L);
                        goto label_16;
                    }
                    case 3: {
                        z.access$setAwaitPongsReceived$p(z1, z.access$getAwaitPongsReceived$p(z1) + 1L);
                        A.checkNotNull(z1, "null cannot be cast to non-null type java.lang.Object");
                        z1.notifyAll();
                        goto label_16;
                    }
                    default: {
                        goto label_16;
                    }
                }
            }
            catch(Throwable throwable0) {
            }
            __monitor_exit(z1);
            throw throwable0;
        label_16:
            __monitor_exit(z1);
            return;
        }
        z.access$getWriterQueue$p(this.c).schedule(new o(this.c.getConnectionName$okhttp() + " ping", true, this.c, v, v1), 0L);
    }

    @Override  // ee.E
    public void priority(int v, int v1, int v2, boolean z) {
    }

    @Override  // ee.E
    public void pushPromise(int v, int v1, List list0) {
        A.checkNotNullParameter(list0, "requestHeaders");
        this.c.pushRequestLater$okhttp(v1, list0);
    }

    @Override  // ee.E
    public void rstStream(int v, ErrorCode errorCode0) {
        A.checkNotNullParameter(errorCode0, "errorCode");
        z z0 = this.c;
        if(z0.pushedStream$okhttp(v)) {
            z0.pushResetLater$okhttp(v, errorCode0);
            return;
        }
        K k0 = z0.removeStream$okhttp(v);
        if(k0 != null) {
            k0.receiveRstStream(errorCode0);
        }
    }

    @Override  // ee.E
    public void settings(boolean z, U u0) {
        A.checkNotNullParameter(u0, "settings");
        p p0 = new p(this.c.getConnectionName$okhttp() + " applyAndAckSettings", true, this, z, u0);
        z.access$getWriterQueue$p(this.c).schedule(p0, 0L);
    }

    @Override  // ee.E
    public void windowUpdate(int v, long v1) {
        if(v == 0) {
            z z0 = this.c;
            __monitor_enter(z0);
            try {
                z.access$setWriteBytesMaximum$p(z0, z0.getWriteBytesMaximum() + v1);
                A.checkNotNull(z0, "null cannot be cast to non-null type java.lang.Object");
                z0.notifyAll();
            }
            catch(Throwable throwable0) {
                __monitor_exit(z0);
                throw throwable0;
            }
            __monitor_exit(z0);
            return;
        }
        K k0 = this.c.getStream(v);
        if(k0 != null) {
            __monitor_enter(k0);
            try {
                k0.addBytesToWriteWindow(v1);
            }
            catch(Throwable throwable1) {
                __monitor_exit(k0);
                throw throwable1;
            }
            __monitor_exit(k0);
        }
    }
}

