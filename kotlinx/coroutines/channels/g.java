package kotlinx.coroutines.channels;

import O7.a;
import O7.f;
import U7.l;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.C1;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.internal.M;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.s;
import kotlinx.coroutines.u;

public final class g implements C1, m {
    public Object b;
    public s c;
    public final BufferedChannel d;

    public g(BufferedChannel bufferedChannel0) {
        this.d = bufferedChannel0;
        super();
        this.b = BufferedChannelKt.n;
    }

    public final Object a(kotlinx.coroutines.channels.s s0, int v, long v1, d d0) {
        Boolean boolean0;
        BufferedChannel bufferedChannel0 = this.d;
        s s1 = u.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0));
        try {
            l l0 = null;
            this.c = s1;
            Object object0 = BufferedChannel.access$updateCellReceive(bufferedChannel0, s0, v, v1, this);
            if(object0 == BufferedChannelKt.k) {
                BufferedChannel.access$prepareReceiverForSuspension(bufferedChannel0, this, s0, v);
            }
            else {
                if(object0 == BufferedChannelKt.m) {
                    if(v1 < bufferedChannel0.getSendersCounter$kotlinx_coroutines_core()) {
                        s0.cleanPrev();
                    }
                    kotlinx.coroutines.channels.s s2 = (kotlinx.coroutines.channels.s)BufferedChannel.i.get(bufferedChannel0);
                    while(!bufferedChannel0.isClosedForReceive()) {
                        long v2 = BufferedChannel.e.getAndIncrement(bufferedChannel0);
                        long v3 = v2 / ((long)BufferedChannelKt.SEGMENT_SIZE);
                        int v4 = (int)(v2 % ((long)BufferedChannelKt.SEGMENT_SIZE));
                        if(s2.id != v3) {
                            kotlinx.coroutines.channels.s s3 = bufferedChannel0.f(v3, s2);
                            if(s3 == null) {
                                continue;
                            }
                            s2 = s3;
                        }
                        Object object1 = BufferedChannel.access$updateCellReceive(bufferedChannel0, s2, v4, v2, this);
                        if(object1 == BufferedChannelKt.k) {
                            BufferedChannel.access$prepareReceiverForSuspension(bufferedChannel0, this, s2, v4);
                            goto label_52;
                        }
                        if(object1 == BufferedChannelKt.m) {
                            if(v2 >= bufferedChannel0.getSendersCounter$kotlinx_coroutines_core()) {
                                continue;
                            }
                            s2.cleanPrev();
                            continue;
                        }
                        if(object1 == BufferedChannelKt.l) {
                            throw new IllegalStateException("unexpected");
                        }
                        s2.cleanPrev();
                        this.b = object1;
                        this.c = null;
                        boolean0 = a.boxBoolean(true);
                        l l1 = bufferedChannel0.onUndeliveredElement;
                        if(l1 != null) {
                            l0 = OnUndeliveredElementKt.bindCancellationFun(l1, object1, s1.getContext());
                        }
                        goto label_45;
                    }
                    g.access$onClosedHasNextNoWaiterSuspend(this);
                    goto label_52;
                }
                else {
                    s0.cleanPrev();
                    this.b = object0;
                    this.c = null;
                    boolean0 = a.boxBoolean(true);
                    l l2 = bufferedChannel0.onUndeliveredElement;
                    if(l2 != null) {
                        l0 = OnUndeliveredElementKt.bindCancellationFun(l2, object0, s1.getContext());
                    }
                }
            label_45:
                s1.resume(boolean0, l0);
            }
        }
        catch(Throwable throwable0) {
            s1.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw throwable0;
        }
    label_52:
        Object object2 = s1.getResult();
        if(object2 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object2;
    }

    public static final Object access$hasNextOnNoWaiterSuspend(g g0, kotlinx.coroutines.channels.s s0, int v, long v1, d d0) {
        return g0.a(s0, v, v1, d0);
    }

    public static final void access$onClosedHasNextNoWaiterSuspend(g g0) {
        s s0 = g0.c;
        A.checkNotNull(s0);
        g0.c = null;
        g0.b = BufferedChannelKt.getCHANNEL_CLOSED();
        Throwable throwable0 = g0.d.g();
        if(throwable0 == null) {
            s0.resumeWith(Boolean.FALSE);
            return;
        }
        s0.resumeWith(Result.constructor-impl(r.createFailure(throwable0)));
    }

    @Override  // kotlinx.coroutines.channels.m
    public Object hasNext(d d0) {
        kotlinx.coroutines.channels.s s2;
        BufferedChannel bufferedChannel0 = this.d;
        kotlinx.coroutines.channels.s s0 = (kotlinx.coroutines.channels.s)BufferedChannel.i.get(bufferedChannel0);
        while(true) {
            if(bufferedChannel0.isClosedForReceive()) {
                this.b = BufferedChannelKt.getCHANNEL_CLOSED();
                Throwable throwable0 = bufferedChannel0.g();
                if(throwable0 != null) {
                    throw throwable0;
                }
                return a.boxBoolean(false);
            }
            long v = BufferedChannel.e.getAndIncrement(bufferedChannel0);
            long v1 = v / ((long)BufferedChannelKt.SEGMENT_SIZE);
            int v2 = (int)(v % ((long)BufferedChannelKt.SEGMENT_SIZE));
            if(s0.id == v1) {
                s2 = s0;
            }
            else {
                kotlinx.coroutines.channels.s s1 = bufferedChannel0.f(v1, s0);
                if(s1 == null) {
                    continue;
                }
                s2 = s1;
            }
            Object object0 = BufferedChannel.access$updateCellReceive(bufferedChannel0, s2, v2, v, null);
            if(object0 == BufferedChannelKt.k) {
                break;
            }
            if(object0 == BufferedChannelKt.m) {
                if(v < bufferedChannel0.getSendersCounter$kotlinx_coroutines_core()) {
                    s2.cleanPrev();
                }
                s0 = s2;
                continue;
            }
            if(object0 == BufferedChannelKt.l) {
                return this.a(s2, v2, v, d0);
            }
            s2.cleanPrev();
            this.b = object0;
            return a.boxBoolean(true);
        }
        throw new IllegalStateException("unreachable");
    }

    @Override  // kotlinx.coroutines.C1
    public void invokeOnCancellation(K k0, int v) {
        s s0 = this.c;
        if(s0 != null) {
            s0.invokeOnCancellation(k0, v);
        }
    }

    @Override  // kotlinx.coroutines.channels.m
    public Object next() {
        Object object0 = this.b;
        if(object0 == BufferedChannelKt.n) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.b = BufferedChannelKt.n;
        if(object0 == BufferedChannelKt.getCHANNEL_CLOSED()) {
            throw M.recoverStackTrace(this.d.h());
        }
        return object0;
    }

    @Override  // kotlinx.coroutines.channels.m
    @kotlin.f
    public Object next(d d0) {
        return ChannelIterator.DefaultImpls.next(this, d0);
    }

    public final boolean tryResumeHasNext(Object object0) {
        s s0 = this.c;
        A.checkNotNull(s0);
        l l0 = null;
        this.c = null;
        this.b = object0;
        l l1 = this.d.onUndeliveredElement;
        if(l1 != null) {
            l0 = OnUndeliveredElementKt.bindCancellationFun(l1, object0, s0.getContext());
        }
        return BufferedChannelKt.access$tryResume0(s0, Boolean.TRUE, l0);
    }

    public final void tryResumeHasNextOnClosedChannel() {
        s s0 = this.c;
        A.checkNotNull(s0);
        this.c = null;
        this.b = BufferedChannelKt.getCHANNEL_CLOSED();
        Throwable throwable0 = this.d.g();
        if(throwable0 == null) {
            s0.resumeWith(Boolean.FALSE);
            return;
        }
        s0.resumeWith(Result.constructor-impl(r.createFailure(throwable0)));
    }
}

