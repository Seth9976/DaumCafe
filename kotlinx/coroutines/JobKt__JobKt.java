package kotlinx.coroutines;

import U7.l;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.sequences.t;

public abstract class JobKt__JobKt {
    public static final D Job(N0 n00) {
        return new P0(n00);
    }

    public static D Job$default(N0 n00, int v, Object object0) {
        if((v & 1) != 0) {
            n00 = null;
        }
        return Q0.Job(n00);
    }

    public static N0 Job$default(N0 n00, int v, Object object0) {
        if((v & 1) != 0) {
            n00 = null;
        }
        return Q0.Job(n00);
    }

    @f
    public static final void cancel(m m0) {
        Q0.cancel(m0, null);
    }

    public static final void cancel(m m0, CancellationException cancellationException0) {
        N0 n00 = (N0)m0.get(N0.Key);
        if(n00 != null) {
            n00.cancel(cancellationException0);
        }
    }

    public static final void cancel(N0 n00, String s, Throwable throwable0) {
        n00.cancel(y0.CancellationException(s, throwable0));
    }

    @f
    public static final boolean cancel(m m0, Throwable throwable0) {
        k k0 = m0.get(N0.Key);
        JobSupport jobSupport0 = k0 instanceof JobSupport ? ((JobSupport)k0) : null;
        if(jobSupport0 == null) {
            return false;
        }
        if(throwable0 == null) {
            throwable0 = new JobCancellationException("Job was cancelled", null, jobSupport0);
        }
        jobSupport0.cancelInternal(throwable0);
        return true;
    }

    public static void cancel$default(m m0, CancellationException cancellationException0, int v, Object object0) {
        if((v & 1) != 0) {
            cancellationException0 = null;
        }
        Q0.cancel(m0, cancellationException0);
    }

    public static void cancel$default(N0 n00, String s, Throwable throwable0, int v, Object object0) {
        if((v & 2) != 0) {
            throwable0 = null;
        }
        Q0.cancel(n00, s, throwable0);
    }

    public static boolean cancel$default(m m0, Throwable throwable0, int v, Object object0) {
        if((v & 1) != 0) {
            throwable0 = null;
        }
        return Q0.cancel(m0, throwable0);
    }

    public static final Object cancelAndJoin(N0 n00, d d0) {
        L0.cancel$default(n00, null, 1, null);
        Object object0 = n00.join(d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @f
    public static final void cancelChildren(m m0) {
        Q0.cancelChildren(m0, null);
    }

    @f
    public static final void cancelChildren(m m0, Throwable throwable0) {
        N0 n00 = (N0)m0.get(N0.Key);
        if(n00 == null) {
            return;
        }
        for(Object object0: n00.getChildren()) {
            N0 n01 = (N0)object0;
            JobSupport jobSupport0 = n01 instanceof JobSupport ? ((JobSupport)n01) : null;
            if(jobSupport0 != null) {
                Throwable throwable1 = throwable0 == null ? new JobCancellationException("Job was cancelled", null, n00) : throwable0;
                jobSupport0.cancelInternal(throwable1);
            }
        }
    }

    public static final void cancelChildren(m m0, CancellationException cancellationException0) {
        N0 n00 = (N0)m0.get(N0.Key);
        if(n00 != null) {
            t t0 = n00.getChildren();
            if(t0 != null) {
                for(Object object0: t0) {
                    ((N0)object0).cancel(cancellationException0);
                }
            }
        }
    }

    @f
    public static final void cancelChildren(N0 n00) {
        Q0.cancelChildren(n00, null);
    }

    @f
    public static final void cancelChildren(N0 n00, Throwable throwable0) {
        for(Object object0: n00.getChildren()) {
            N0 n01 = (N0)object0;
            JobSupport jobSupport0 = n01 instanceof JobSupport ? ((JobSupport)n01) : null;
            if(jobSupport0 != null) {
                Throwable throwable1 = throwable0 == null ? new JobCancellationException("Job was cancelled", null, n00) : throwable0;
                jobSupport0.cancelInternal(throwable1);
            }
        }
    }

    public static final void cancelChildren(N0 n00, CancellationException cancellationException0) {
        for(Object object0: n00.getChildren()) {
            ((N0)object0).cancel(cancellationException0);
        }
    }

    public static void cancelChildren$default(m m0, Throwable throwable0, int v, Object object0) {
        if((v & 1) != 0) {
            throwable0 = null;
        }
        Q0.cancelChildren(m0, throwable0);
    }

    public static void cancelChildren$default(m m0, CancellationException cancellationException0, int v, Object object0) {
        if((v & 1) != 0) {
            cancellationException0 = null;
        }
        Q0.cancelChildren(m0, cancellationException0);
    }

    public static void cancelChildren$default(N0 n00, Throwable throwable0, int v, Object object0) {
        if((v & 1) != 0) {
            throwable0 = null;
        }
        Q0.cancelChildren(n00, throwable0);
    }

    public static void cancelChildren$default(N0 n00, CancellationException cancellationException0, int v, Object object0) {
        if((v & 1) != 0) {
            cancellationException0 = null;
        }
        Q0.cancelChildren(n00, cancellationException0);
    }

    public static final l0 disposeOnCompletion(N0 n00, l0 l00) {
        return Q0.invokeOnCompletion$default(n00, false, false, new n0(l00), 3, null);
    }

    public static final void ensureActive(m m0) {
        N0 n00 = (N0)m0.get(N0.Key);
        if(n00 != null) {
            Q0.ensureActive(n00);
        }
    }

    public static final void ensureActive(N0 n00) {
        if(!n00.isActive()) {
            throw n00.getCancellationException();
        }
    }

    public static final N0 getJob(m m0) {
        N0 n00 = (N0)m0.get(N0.Key);
        if(n00 == null) {
            throw new IllegalStateException(("Current context doesn\'t contain Job in it: " + m0).toString());
        }
        return n00;
    }

    // 去混淆评级： 低(20)
    public static final l0 invokeOnCompletion(N0 n00, boolean z, boolean z1, I0 i00) {
        return n00 instanceof JobSupport ? ((JobSupport)n00).invokeOnCompletionInternal$kotlinx_coroutines_core(z, z1, i00) : n00.invokeOnCompletion(z, z1, new l(i00) {
            {
                super(1, object0, I0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                ((I0)this.receiver).invoke(throwable0);
            }
        });
    }

    public static l0 invokeOnCompletion$default(N0 n00, boolean z, boolean z1, I0 i00, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        return Q0.invokeOnCompletion(n00, z, z1, i00);
    }

    public static final boolean isActive(m m0) {
        N0 n00 = (N0)m0.get(N0.Key);
        return n00 == null ? true : n00.isActive();
    }
}

