package com.google.common.util.concurrent;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public class t1 extends s {
    public final ExecutorService b;

    public t1(ExecutorService executorService0) {
        super();
        this.b = (ExecutorService)j0.checkNotNull(executorService0);
    }

    @Override
    public final boolean awaitTermination(long v, TimeUnit timeUnit0) {
        return this.b.awaitTermination(v, timeUnit0);
    }

    @Override
    public final void execute(Runnable runnable0) {
        this.b.execute(runnable0);
    }

    @Override
    public final boolean isShutdown() {
        return this.b.isShutdown();
    }

    @Override
    public final boolean isTerminated() {
        return this.b.isTerminated();
    }

    @Override
    public final void shutdown() {
        this.b.shutdown();
    }

    @Override
    public final List shutdownNow() {
        return this.b.shutdownNow();
    }

    @Override
    public final String toString() {
        String s = super.toString();
        String s1 = String.valueOf(this.b);
        return a.n(s, s1.length() + a.d(2, s), "[", s1, "]");
    }
}

