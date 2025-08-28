package com.google.common.util.concurrent;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

public abstract class v extends M0 implements Runnable {
    public l1 i;
    public Object j;
    public static final int k;

    public v(l1 l10, Object object0) {
        super();
        this.i = (l1)j0.checkNotNull(l10);
        this.j = j0.checkNotNull(object0);
    }

    @Override  // com.google.common.util.concurrent.r
    public final void b() {
        this.j(this.i);
        this.i = null;
        this.j = null;
    }

    @Override  // com.google.common.util.concurrent.r
    public final String k() {
        String s2;
        l1 l10 = this.i;
        Object object0 = this.j;
        String s = super.k();
        if(l10 == null) {
            s2 = "";
        }
        else {
            String s1 = String.valueOf(l10);
            s2 = a.i(s1.length() + 16, "inputFuture=[", s1, "], ");
        }
        if(object0 != null) {
            String s3 = String.valueOf(object0);
            return a.n(s2, s3.length() + a.d(11, s2), "function=[", s3, "]");
        }
        if(s != null) {
            String s4 = String.valueOf(s2);
            return s.length() == 0 ? new String(s4) : s4 + s;
        }
        return null;
    }

    public abstract Object n(Object arg1, Object arg2);

    public abstract void o(Object arg1);

    @Override
    public final void run() {
        Object object2;
        Object object1;
        l1 l10 = this.i;
        Object object0 = this.j;
        if((this.isCancelled() | l10 == null | (object0 == null ? 1 : 0)) != 0) {
            return;
        }
        this.i = null;
        if(l10.isCancelled()) {
            this.setFuture(l10);
            return;
        }
        try {
            object1 = b1.getDone(l10);
        }
        catch(CancellationException unused_ex) {
            this.cancel(false);
            return;
        }
        catch(ExecutionException executionException0) {
            this.setException(executionException0.getCause());
            return;
        }
        catch(RuntimeException runtimeException0) {
            this.setException(runtimeException0);
            return;
        }
        catch(Error error0) {
            this.setException(error0);
            return;
        }
        try {
            object2 = this.n(object0, object1);
        }
        catch(Throwable throwable0) {
            try {
                this.setException(throwable0);
                this.j = null;
                return;
            }
            catch(Throwable throwable1) {
                this.j = null;
                throw throwable1;
            }
        }
        this.j = null;
        this.o(object2);
    }
}

