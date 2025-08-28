package androidx.room.support;

import C1.d;
import C1.k;
import U7.p;
import android.os.SystemClock;
import androidx.glance.session.m;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class AutoCloser {
    public static final String BUG_LINK = "https://issuetracker.google.com/issues/new?component=413107&template=1096568";
    public static final a Companion;
    public final b a;
    public k b;
    public V c;
    public U7.a d;
    public final Object e;
    public final long f;
    public final AtomicInteger g;
    public final AtomicLong h;
    public d i;
    public boolean j;
    public N0 k;

    static {
        AutoCloser.Companion = new a(null);
    }

    public AutoCloser(long v, TimeUnit timeUnit0, b b0) {
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        A.checkNotNullParameter(b0, "watch");
        super();
        this.a = b0;
        this.e = new Object();
        this.f = timeUnit0.toMillis(v);
        this.g = new AtomicInteger(0);
        ((m)b0).getClass();
        this.h = new AtomicLong(SystemClock.uptimeMillis());
    }

    public AutoCloser(long v, TimeUnit timeUnit0, b b0, int v1, s s0) {
        if((v1 & 4) != 0) {
            b0 = new m(1);
        }
        this(v, timeUnit0, b0);
    }

    public static final void access$autoCloseDatabase(AutoCloser autoCloser0) {
        Object object0 = autoCloser0.e;
        __monitor_enter(object0);
        try {
            ((m)autoCloser0.a).getClass();
            if(SystemClock.uptimeMillis() - autoCloser0.h.get() >= autoCloser0.f) {
                if(autoCloser0.g.get() == 0) {
                    U7.a a0 = autoCloser0.d;
                    if(a0 == null) {
                        throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                    }
                    a0.invoke();
                    d d0 = autoCloser0.i;
                    if(d0 != null && d0.isOpen()) {
                        d0.close();
                    }
                    autoCloser0.i = null;
                    goto label_17;
                }
                goto label_19;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(object0);
        throw throwable0;
    label_17:
        __monitor_exit(object0);
        return;
    label_19:
        __monitor_exit(object0);
        return;
    label_21:
        __monitor_exit(object0);
    }

    public final void closeDatabaseIfOpen() {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            this.j = true;
            N0 n00 = this.k;
            if(n00 != null) {
                L0.cancel$default(n00, null, 1, null);
            }
            this.k = null;
            d d0 = this.i;
            if(d0 != null) {
                d0.close();
            }
            this.i = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void decrementCountAndScheduleClose() {
        V v3;
        int v = this.g.decrementAndGet();
        if(v < 0) {
            throw new IllegalStateException("Unbalanced reference count.");
        }
        ((m)this.a).getClass();
        long v1 = SystemClock.uptimeMillis();
        this.h.set(v1);
        if(v == 0) {
            V v2 = this.c;
            if(v2 == null) {
                A.throwUninitializedPropertyAccessException("coroutineScope");
                v3 = null;
            }
            else {
                v3 = v2;
            }
            this.k = l.launch$default(v3, null, null, new p(null) {
                int label;

                {
                    AutoCloser.this = autoCloser0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    return new androidx.room.support.AutoCloser.decrementCountAndScheduleClose.2(AutoCloser.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke(V v0, kotlin.coroutines.d d0) {
                    return ((androidx.room.support.AutoCloser.decrementCountAndScheduleClose.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            if(DelayKt.delay(AutoCloser.this.f, this) == object1) {
                                return object1;
                            }
                            break;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    AutoCloser.access$autoCloseDatabase(AutoCloser.this);
                    return L.INSTANCE;
                }
            }, 3, null);
        }
    }

    public final Object executeRefCountingFunction(U7.l l0) {
        Object object0;
        A.checkNotNullParameter(l0, "block");
        try {
            object0 = l0.invoke(this.incrementCountAndEnsureDbIsOpen());
        }
        catch(Throwable throwable0) {
            this.decrementCountAndScheduleClose();
            throw throwable0;
        }
        this.decrementCountAndScheduleClose();
        return object0;
    }

    public final U7.a getAutoCloseCallbackForTest$room_runtime_release() {
        return this.d;
    }

    public final d getDelegateDatabase$room_runtime_release() {
        return this.i;
    }

    public final int getRefCountForTest$room_runtime_release() {
        return this.g.get();
    }

    public final d incrementCountAndEnsureDbIsOpen() {
        d d1;
        d d0;
        N0 n00 = this.k;
        k k0 = null;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.k = null;
        this.g.incrementAndGet();
        if(this.j) {
            throw new IllegalStateException("Attempting to open already closed database.");
        }
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            d0 = this.i;
            if(d0 == null || !d0.isOpen()) {
                k k1 = this.b;
                if(k1 == null) {
                    A.throwUninitializedPropertyAccessException("delegateOpenHelper");
                }
                else {
                    k0 = k1;
                }
                d1 = k0.getWritableDatabase();
                this.i = d1;
                goto label_22;
            }
            goto label_24;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_22:
        __monitor_exit(object0);
        return d1;
    label_24:
        __monitor_exit(object0);
        return d0;
    }

    public final void initCoroutineScope(V v0) {
        A.checkNotNullParameter(v0, "coroutineScope");
        this.c = v0;
    }

    public final void initOpenHelper(k k0) {
        A.checkNotNullParameter(k0, "delegateOpenHelper");
        if(k0 instanceof j) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.b = k0;
    }

    public final boolean isActive() {
        return !this.j;
    }

    public final void setAutoCloseCallback(U7.a a0) {
        A.checkNotNullParameter(a0, "onAutoClose");
        this.d = a0;
    }

    public final void setDelegateDatabase$room_runtime_release(d d0) {
        this.i = d0;
    }
}

