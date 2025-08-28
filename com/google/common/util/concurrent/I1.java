package com.google.common.util.concurrent;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class i1 implements l1 {
    public final Object b;
    public static final i1 c;
    public static final Logger d;

    static {
        i1.c = new i1(null);
        i1.d = Logger.getLogger(i1.class.getName());
    }

    public i1(Object object0) {
        super();
        this.b = object0;
    }

    @Override  // com.google.common.util.concurrent.l1
    public void addListener(Runnable runnable0, Executor executor0) {
        j0.checkNotNull(runnable0, "Runnable was null.");
        j0.checkNotNull(executor0, "Executor was null.");
        try {
            executor0.execute(runnable0);
        }
        catch(RuntimeException runtimeException0) {
            String s = String.valueOf(runnable0);
            String s1 = String.valueOf(executor0);
            i1.d.log(Level.SEVERE, a.n("RuntimeException while executing runnable ", s1.length() + (s.length() + 57), s, " with executor ", s1), runtimeException0);
        }
    }

    @Override
    public boolean cancel(boolean z) {
        return false;
    }

    @Override
    public Object get() {
        return this.b;
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) {
        j0.checkNotNull(timeUnit0);
        return this.get();
    }

    @Override
    public boolean isCancelled() {
        return false;
    }

    @Override
    public boolean isDone() {
        return true;
    }

    @Override
    public String toString() {
        String s = super.toString();
        String s1 = String.valueOf(this.b);
        return a.n(s, s1.length() + a.d(27, s), "[status=SUCCESS, result=[", s1, "]]");
    }
}

