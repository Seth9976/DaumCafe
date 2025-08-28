package com.google.common.util.concurrent;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.util.concurrent.ExecutionException;
import z5.b;

public abstract class c extends M0 implements Runnable {
    public l1 i;
    public Class j;
    public Object k;
    public static final int l;

    public c(l1 l10, Class class0, Object object0) {
        super();
        this.i = (l1)j0.checkNotNull(l10);
        this.j = (Class)j0.checkNotNull(class0);
        this.k = j0.checkNotNull(object0);
    }

    @Override  // com.google.common.util.concurrent.r
    public final void b() {
        this.j(this.i);
        this.i = null;
        this.j = null;
        this.k = null;
    }

    @Override  // com.google.common.util.concurrent.r
    public final String k() {
        String s2;
        l1 l10 = this.i;
        Class class0 = this.j;
        Object object0 = this.k;
        String s = super.k();
        if(l10 == null) {
            s2 = "";
        }
        else {
            String s1 = String.valueOf(l10);
            s2 = a.i(s1.length() + 16, "inputFuture=[", s1, "], ");
        }
        if(class0 != null && object0 != null) {
            String s3 = String.valueOf(class0);
            String s4 = String.valueOf(object0);
            StringBuilder stringBuilder0 = new StringBuilder(s4.length() + (s3.length() + a.d(29, s2)));
            stringBuilder0.append(s2);
            stringBuilder0.append("exceptionType=[");
            stringBuilder0.append(s3);
            stringBuilder0.append("], fallback=[");
            return androidx.compose.animation.j0.r(stringBuilder0, s4, "]");
        }
        if(s != null) {
            String s5 = String.valueOf(s2);
            return s.length() == 0 ? new String(s5) : s5 + s;
        }
        return null;
    }

    public abstract Object n(Object arg1, Throwable arg2);

    public abstract void o(Object arg1);

    @Override
    public final void run() {
        Object object2;
        Throwable throwable1;
        Object object1;
        l1 l10 = this.i;
        Class class0 = this.j;
        Object object0 = this.k;
        if(((object0 == null ? 1 : 0) | ((l10 == null ? 1 : 0) | (class0 == null ? 1 : 0))) == 0 && !this.isCancelled()) {
            try {
                this.i = null;
                throwable0 = l10 instanceof z5.a ? b.tryInternalFastPathGetFailure(((z5.a)l10)) : null;
                if(throwable0 == null) {
                    object1 = b1.getDone(l10);
                    goto label_17;
                label_12:
                    throwable1 = executionException0.getCause();
                    if(throwable1 == null) {
                        goto label_14;
                    }
                    goto label_15;
                }
                else {
                    goto label_16;
                }
                goto label_17;
            }
            catch(ExecutionException executionException0) {
                goto label_12;
            }
            catch(Throwable throwable0) {
                goto label_16;
            }
        label_14:
            throwable1 = new NullPointerException("Future type " + l10.getClass() + " threw " + executionException0.getClass() + " without a cause");
        label_15:
            throwable0 = throwable1;
        label_16:
            object1 = null;
        label_17:
            if(throwable0 == null) {
                this.set(object1);
                return;
            }
            if(!class0.isInstance(throwable0)) {
                this.setFuture(l10);
                return;
            }
            try {
                object2 = this.n(object0, throwable0);
            }
            catch(Throwable throwable2) {
                try {
                    this.setException(throwable2);
                    this.j = null;
                    this.k = null;
                    return;
                }
                catch(Throwable throwable3) {
                    this.j = null;
                    this.k = null;
                    throw throwable3;
                }
            }
            this.j = null;
            this.k = null;
            this.o(object2);
        }
    }
}

