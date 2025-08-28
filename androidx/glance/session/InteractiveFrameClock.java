package androidx.glance.session;

import O7.f;
import U7.a;
import U7.p;
import androidx.compose.runtime.BroadcastFrameClock;
import androidx.compose.runtime.s0;
import androidx.compose.runtime.u0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.k;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;

public final class InteractiveFrameClock implements u0 {
    public static final int $stable;
    public static final e Companion;
    public final V b;
    public final int c;
    public final int d;
    public final long e;
    public final a f;
    public final BroadcastFrameClock g;
    public final Object h;
    public int i;
    public long j;
    public r k;

    static {
        InteractiveFrameClock.Companion = new e(null);
        InteractiveFrameClock.$stable = 8;
    }

    public InteractiveFrameClock(V v0, int v1, int v2, long v3, a a0) {
        super();
        this.b = v0;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = a0;
        this.g = new BroadcastFrameClock(new a() {
            {
                InteractiveFrameClock.this = interactiveFrameClock0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                InteractiveFrameClock.access$onNewAwaiters(InteractiveFrameClock.this);
            }
        });
        this.h = new Object();
        this.i = v1;
    }

    public InteractiveFrameClock(V v0, int v1, int v2, long v3, a a0, int v4, s s0) {
        if((v4 & 2) != 0) {
            v1 = 5;
        }
        if((v4 & 4) != 0) {
            v2 = 20;
        }
        if((v4 & 8) != 0) {
            v3 = 5000L;
        }
        if((v4 & 16) != 0) {
            a0 = androidx.glance.session.InteractiveFrameClock.1.INSTANCE;
        }
        this(v0, v1, v2, v3, a0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.session.InteractiveFrameClock.1 extends Lambda implements a {
            public static final androidx.glance.session.InteractiveFrameClock.1 INSTANCE;

            static {
                androidx.glance.session.InteractiveFrameClock.1.INSTANCE = new androidx.glance.session.InteractiveFrameClock.1();
            }

            public androidx.glance.session.InteractiveFrameClock.1() {
                super(0);
            }

            public final Long invoke() {
                return System.nanoTime();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final a access$getNanoTime$p(InteractiveFrameClock interactiveFrameClock0) {
        return interactiveFrameClock0.f;
    }

    public static final void access$onNewAwaiters(InteractiveFrameClock interactiveFrameClock0) {
        long v = ((Number)interactiveFrameClock0.f.invoke()).longValue();
        Ref.LongRef ref$LongRef0 = new Ref.LongRef();
        Ref.LongRef ref$LongRef1 = new Ref.LongRef();
        Object object0 = interactiveFrameClock0.h;
        __monitor_enter(object0);
        try {
            ref$LongRef0.element = v - interactiveFrameClock0.j;
            ref$LongRef1.element = 1000000000L / ((long)interactiveFrameClock0.i);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        InteractiveFrameClock.onNewAwaiters.2 interactiveFrameClock$onNewAwaiters$20 = new InteractiveFrameClock.onNewAwaiters.2(ref$LongRef0, ref$LongRef1, interactiveFrameClock0, v, null);
        l.launch$default(interactiveFrameClock0.b, null, null, interactiveFrameClock$onNewAwaiters$20, 3, null);
    }

    public static final void access$sendFrame(InteractiveFrameClock interactiveFrameClock0, long v) {
        interactiveFrameClock0.g.sendFrame(v);
        __monitor_enter(interactiveFrameClock0.h);
        interactiveFrameClock0.j = v;
        __monitor_exit(interactiveFrameClock0.h);
    }

    public final int currentHz$glance_release() {
        __monitor_enter(this.h);
        __monitor_exit(this.h);
        return this.i;
    }

    @Override  // androidx.compose.runtime.u0
    public Object fold(Object object0, p p0) {
        return s0.fold(this, object0, p0);
    }

    @Override  // androidx.compose.runtime.u0
    public k get(kotlin.coroutines.l l0) {
        return s0.get(this, l0);
    }

    @Override  // androidx.compose.runtime.u0
    public kotlin.coroutines.l getKey() {
        return u0.super.getKey();
    }

    @Override  // androidx.compose.runtime.u0
    public m minusKey(kotlin.coroutines.l l0) {
        return s0.minusKey(this, l0);
    }

    @Override  // androidx.compose.runtime.u0
    public m plus(m m0) {
        return s0.plus(this, m0);
    }

    public final Object startInteractive(d d0) {
        androidx.glance.session.InteractiveFrameClock.startInteractive.2 interactiveFrameClock$startInteractive$20 = new p(null) {
            Object L$0;
            int label;

            {
                InteractiveFrameClock.this = interactiveFrameClock0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.glance.session.InteractiveFrameClock.startInteractive.2(InteractiveFrameClock.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.session.InteractiveFrameClock.startInteractive.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        InteractiveFrameClock.this.stopInteractive();
                        InteractiveFrameClock interactiveFrameClock0 = InteractiveFrameClock.this;
                        this.L$0 = interactiveFrameClock0;
                        this.label = 1;
                        kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                        s0.initCancellability();
                        Object object2 = interactiveFrameClock0.h;
                        __monitor_enter(object2);
                        try {
                            interactiveFrameClock0.i = interactiveFrameClock0.d;
                            interactiveFrameClock0.k = s0;
                        }
                        catch(Throwable throwable0) {
                            __monitor_exit(object2);
                            throw throwable0;
                        }
                        __monitor_exit(object2);
                        s0.invokeOnCancellation(new U7.l() {
                            {
                                InteractiveFrameClock.this = interactiveFrameClock0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Throwable)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(Throwable throwable0) {
                                Object object0 = InteractiveFrameClock.this.h;
                                __monitor_enter(object0);
                                try {
                                    InteractiveFrameClock.this.i = InteractiveFrameClock.this.c;
                                    InteractiveFrameClock.this.k = null;
                                }
                                catch(Throwable throwable1) {
                                    __monitor_exit(object0);
                                    throw throwable1;
                                }
                                __monitor_exit(object0);
                            }
                        });
                        Object object3 = s0.getResult();
                        if(object3 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                            f.probeCoroutineSuspended(this);
                        }
                        return object3 == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        InteractiveFrameClock interactiveFrameClock1 = (InteractiveFrameClock)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        return TimeoutKt.withTimeoutOrNull(this.e, interactiveFrameClock$startInteractive$20, d0);
    }

    public final void stopInteractive() {
        Object object0 = this.h;
        __monitor_enter(object0);
        try {
            r r0 = this.k;
            if(r0 != null) {
                q.cancel$default(r0, null, 1, null);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // androidx.compose.runtime.u0
    public Object withFrameNanos(U7.l l0, d d0) {
        return this.g.withFrameNanos(l0, d0);
    }
}

