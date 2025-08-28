package okhttp3.internal.connection;

import Zd.c;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;
import okhttp3.D0;
import okhttp3.L;
import okhttp3.s;
import okhttp3.w0;

public final class g implements Runnable {
    public final s b;
    public volatile AtomicInteger c;
    public final j d;

    public g(j j0, s s0) {
        A.checkNotNullParameter(s0, "responseCallback");
        this.d = j0;
        super();
        this.b = s0;
        this.c = new AtomicInteger(0);
    }

    public final void executeOn(ExecutorService executorService0) {
        A.checkNotNullParameter(executorService0, "executorService");
        j j0 = this.d;
        L l0 = j0.getClient().dispatcher();
        if(c.assertionsEnabled && Thread.holdsLock(l0)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + l0);
        }
        try {
            try {
                executorService0.execute(this);
                return;
            }
            catch(RejectedExecutionException rejectedExecutionException0) {
            }
            InterruptedIOException interruptedIOException0 = new InterruptedIOException("executor rejected");
            interruptedIOException0.initCause(rejectedExecutionException0);
            j0.noMoreExchanges$okhttp(interruptedIOException0);
            this.b.onFailure(j0, interruptedIOException0);
        }
        catch(Throwable throwable0) {
            j0.getClient().dispatcher().finished$okhttp(this);
            throw throwable0;
        }
        j0.getClient().dispatcher().finished$okhttp(this);
    }

    public final j getCall() {
        return this.d;
    }

    public final AtomicInteger getCallsPerHost() {
        return this.c;
    }

    public final String getHost() {
        return this.d.getOriginalRequest().url().host();
    }

    public final w0 getRequest() {
        return this.d.getOriginalRequest();
    }

    public final void reuseCallsPerHostFrom(g g0) {
        A.checkNotNullParameter(g0, "other");
        this.c = g0.c;
    }

    @Override
    public void run() {
        D0 d00;
        boolean z;
        s s0 = this.b;
        j j0 = this.d;
        Thread thread0 = Thread.currentThread();
        String s1 = thread0.getName();
        thread0.setName("OkHttp " + j0.redactedUrl$okhttp());
        try {
            j.access$getTimeout$p(j0).enter();
            z = false;
        }
        catch(Throwable throwable0) {
            thread0.setName(s1);
            throw throwable0;
        }
        try {
            d00 = j0.getResponseWithInterceptorChain$okhttp();
        }
        catch(IOException iOException0) {
            try {
                goto label_17;
            }
            catch(Throwable throwable2) {
                goto label_31;
            }
        }
        catch(Throwable throwable1) {
            goto label_24;
        }
        try {
            s0.onResponse(j0, d00);
            goto label_33;
        }
        catch(IOException iOException0) {
            z = true;
            try {
            label_17:
                if(z) {
                    ge.s.Companion.get().log("Callback failure for " + j.access$toLoggableString(j0), 4, iOException0);
                }
                else {
                    s0.onFailure(j0, iOException0);
                }
            }
            catch(Throwable throwable2) {
                goto label_31;
            }
            try {
                goto label_33;
            }
            catch(Throwable throwable0) {
                thread0.setName(s1);
                throw throwable0;
            }
        }
        catch(Throwable throwable1) {
            z = true;
        }
        try {
        label_24:
            j0.cancel();
            if(!z) {
                IOException iOException1 = new IOException("canceled due to " + throwable1);
                kotlin.g.addSuppressed(iOException1, throwable1);
                s0.onFailure(j0, iOException1);
            }
            throw throwable1;
        }
        catch(Throwable throwable2) {
        }
        try {
        label_31:
            j0.getClient().dispatcher().finished$okhttp(this);
            throw throwable2;
        label_33:
            j0.getClient().dispatcher().finished$okhttp(this);
        }
        catch(Throwable throwable0) {
            thread0.setName(s1);
            throw throwable0;
        }
        thread0.setName(s1);
    }
}

