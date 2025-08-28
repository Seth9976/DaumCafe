package androidx.compose.ui.input.pointer;

import O.l;
import O7.f;
import U7.p;
import androidx.compose.ui.platform.F1;
import g0.e;
import g0.o;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;

public final class SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine implements c, e, d {
    public final d b;
    public final SuspendingPointerInputModifierNodeImpl c;
    public r d;
    public PointerEventPass e;
    public final EmptyCoroutineContext f;
    public final SuspendingPointerInputModifierNodeImpl g;

    public SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl0, d d0) {
        this.g = suspendingPointerInputModifierNodeImpl0;
        super();
        this.b = d0;
        this.c = suspendingPointerInputModifierNodeImpl0;
        this.e = PointerEventPass.Main;
        this.f = EmptyCoroutineContext.INSTANCE;
    }

    @Override  // androidx.compose.ui.input.pointer.c
    public Object awaitPointerEvent(PointerEventPass pointerEventPass0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.e = pointerEventPass0;
        this.d = s0;
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public final void cancel(Throwable throwable0) {
        r r0 = this.d;
        if(r0 != null) {
            r0.cancel(throwable0);
        }
        this.d = null;
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        return this.f;
    }

    @Override  // androidx.compose.ui.input.pointer.c
    public androidx.compose.ui.input.pointer.m getCurrentEvent() {
        return SuspendingPointerInputModifierNodeImpl.access$getCurrentEvent$p(this.g);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public float getDensity() {
        return this.c.getDensity();
    }

    @Override  // androidx.compose.ui.input.pointer.c
    public long getExtendedTouchPadding-NH-jbRc() {
        return this.g.getExtendedTouchPadding-NH-jbRc();
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public float getFontScale() {
        return this.c.getFontScale();
    }

    @Override  // androidx.compose.ui.input.pointer.c
    public long getSize-YbymL2g() {
        return SuspendingPointerInputModifierNodeImpl.access$getBoundsSize$p(this.g);
    }

    @Override  // androidx.compose.ui.input.pointer.c
    public F1 getViewConfiguration() {
        return this.g.getViewConfiguration();
    }

    public final void offerPointerEvent(androidx.compose.ui.input.pointer.m m0, PointerEventPass pointerEventPass0) {
        if(pointerEventPass0 == this.e) {
            r r0 = this.d;
            if(r0 != null) {
                this.d = null;
                r0.resumeWith(m0);
            }
        }
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        androidx.compose.runtime.collection.e e0 = SuspendingPointerInputModifierNodeImpl.access$getPointerHandlers$p(this.g);
        __monitor_enter(e0);
        try {
            SuspendingPointerInputModifierNodeImpl.access$getPointerHandlers$p(this.g).remove(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
        this.b.resumeWith(object0);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public int roundToPx--R2X_6o(long v) {
        return this.c.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public int roundToPx-0680j_4(float f) {
        return this.c.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public float toDp-GaN1DYA(long v) {
        return this.c.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public float toDp-u2uoSUM(float f) {
        return this.c.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public float toDp-u2uoSUM(int v) {
        return this.c.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public long toDpSize-k-rfVVM(long v) {
        return this.c.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public float toPx--R2X_6o(long v) {
        return this.c.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public float toPx-0680j_4(float f) {
        return this.c.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public l toRect(o o0) {
        return this.c.toRect(o0);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public long toSize-XkaWNTQ(long v) {
        return this.c.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public long toSp-0xMU5do(float f) {
        return this.c.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public long toSp-kPz2Gy4(float f) {
        return this.c.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.input.pointer.c, g0.e
    public long toSp-kPz2Gy4(int v) {
        return this.c.toSp-kPz2Gy4(v);
    }

    @Override  // androidx.compose.ui.input.pointer.c
    public Object withTimeout(long v, p p0, d d0) {
        N0 n00;
        androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.withTimeout.1 suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10;
        if(d0 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.withTimeout.1) {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.withTimeout.1)d0;
            int v1 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10.label;
            if((v1 & 0x80000000) == 0) {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this.withTimeout(0L, null, this);
                    }
                };
            }
            else {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this.withTimeout(0L, null, this);
                }
            };
        }
        Object object0 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                if(v <= 0L) {
                    r r0 = this.d;
                    if(r0 != null) {
                        r0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(new PointerEventTimeoutCancellationException(v))));
                    }
                }
                n00 = kotlinx.coroutines.l.launch$default(this.g.getCoroutineScope(), null, null, new p(this, null) {
                    final long $timeMillis;
                    int label;

                    {
                        this.$timeMillis = v;
                        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.withTimeout.job.1(this.$timeMillis, SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.withTimeout.job.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                if(DelayKt.delay(this.$timeMillis - 1L, this) == object1) {
                                    return object1;
                                }
                                goto label_8;
                            }
                            case 1: {
                                kotlin.r.throwOnFailure(object0);
                            label_8:
                                this.label = 2;
                                if(DelayKt.delay(1L, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 2: {
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        r r0 = SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this.d;
                        if(r0 != null) {
                            r0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(new PointerEventTimeoutCancellationException(this.$timeMillis))));
                        }
                        return L.INSTANCE;
                    }
                }, 3, null);
                try {
                    suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10.L$0 = n00;
                    suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10.label = 1;
                    object0 = p0.invoke(this, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    break;
                }
                catch(Throwable throwable0) {
                    n00.cancel(CancelTimeoutCancellationException.INSTANCE);
                    throw throwable0;
                }
            }
            case 1: {
                n00 = (N0)suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    n00.cancel(CancelTimeoutCancellationException.INSTANCE);
                    throw throwable0;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        n00.cancel(CancelTimeoutCancellationException.INSTANCE);
        return object0;
    }

    @Override  // androidx.compose.ui.input.pointer.c
    public Object withTimeoutOrNull(long v, p p0, d d0) {
        androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.withTimeoutOrNull.1 suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10;
        if(d0 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.withTimeoutOrNull.1) {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.withTimeoutOrNull.1)d0;
            int v1 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10.label;
            if((v1 & 0x80000000) == 0) {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this.withTimeoutOrNull(0L, null, this);
                    }
                };
            }
            else {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.this.withTimeoutOrNull(0L, null, this);
                }
            };
        }
        Object object0 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                try {
                    suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10.label = 1;
                    object0 = this.withTimeout(v, p0, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$10);
                    return object0 == object1 ? object1 : object0;
                label_19:
                    kotlin.r.throwOnFailure(object0);
                    return object0;
                }
                catch(PointerEventTimeoutCancellationException unused_ex) {
                    return null;
                }
            }
            case 1: {
                goto label_19;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

