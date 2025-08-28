package net.daum.android.cafe.extension;

import U7.p;
import Wc.q;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.J;
import androidx.lifecycle.F;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.y;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

public abstract class FlowKt {
    public static final void collectAsEventWithLifecycle(h h0, F f0, Lifecycle.State lifecycle$State0, p p0, o o0, int v, int v1) {
        Lifecycle.State lifecycle$State1;
        F f2;
        int v4;
        Lifecycle.State lifecycle$State2;
        int v3;
        F f1;
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(p0, "collector");
        o o1 = ((s)o0).startRestartGroup(0x40C054DC);
        int v2 = (v & 6) == 0 ? (((s)o1).changedInstance(h0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            if((v1 & 1) == 0) {
                f1 = f0;
                v3 = ((s)o1).changedInstance(f1) ? 0x20 : 16;
            }
            else {
                f1 = f0;
                v3 = 16;
            }
            v2 |= v3;
        }
        else {
            f1 = f0;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed((lifecycle$State0 == null ? -1 : lifecycle$State0.ordinal())) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 1) != 0) {
                    f1 = (F)((s)o1).consume(androidx.lifecycle.compose.p.getLocalLifecycleOwner());
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 2) == 0) {
                    lifecycle$State2 = lifecycle$State0;
                    v4 = v2;
                }
                else {
                    v4 = v2;
                    lifecycle$State2 = Lifecycle.State.STARTED;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 1) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                lifecycle$State2 = lifecycle$State0;
                v4 = v2;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changedInstance(f1);
            boolean z1 = ((s)o1).changedInstance(h0);
            boolean z2 = ((s)o1).changedInstance(p0);
            Object object0 = ((s)o1).rememberedValue();
            if((z | (v4 & 0x380) == 0x100 | z1 | z2) != 0 || object0 == o.Companion.getEmpty()) {
                net.daum.android.cafe.extension.FlowKt.collectAsEventWithLifecycle.1.1 flowKt$collectAsEventWithLifecycle$1$10 = new p(f1, lifecycle$State2, h0, p0, null) {
                    final p $collector;
                    final h $flow;
                    final F $lifecycleOwner;
                    final Lifecycle.State $minActiveState;
                    int label;

                    {
                        this.$lifecycleOwner = f0;
                        this.$minActiveState = lifecycle$State0;
                        this.$flow = h0;
                        this.$collector = p0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.extension.FlowKt.collectAsEventWithLifecycle.1.1(this.$lifecycleOwner, this.$minActiveState, this.$flow, this.$collector, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.extension.FlowKt.collectAsEventWithLifecycle.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                net.daum.android.cafe.extension.FlowKt.collectAsEventWithLifecycle.1.1.1 flowKt$collectAsEventWithLifecycle$1$1$10 = new p(this.$collector, null) {
                                    final p $collector;
                                    final h $flow;
                                    int label;

                                    {
                                        this.$flow = h0;
                                        this.$collector = p0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new net.daum.android.cafe.extension.FlowKt.collectAsEventWithLifecycle.1.1.1(this.$flow, this.$collector, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((net.daum.android.cafe.extension.FlowKt.collectAsEventWithLifecycle.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                net.daum.android.cafe.extension.FlowKt.collectAsEventWithLifecycle.1.1.1.1 flowKt$collectAsEventWithLifecycle$1$1$1$10 = new p(null) {
                                                    final p $collector;
                                                    Object L$0;
                                                    int label;

                                                    {
                                                        this.$collector = p0;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        d d1 = new net.daum.android.cafe.extension.FlowKt.collectAsEventWithLifecycle.1.1.1.1(this.$collector, d0);
                                                        d1.L$0 = object0;
                                                        return d1;
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(object0, ((d)object1));
                                                    }

                                                    public final Object invoke(Object object0, d d0) {
                                                        return ((net.daum.android.cafe.extension.FlowKt.collectAsEventWithLifecycle.1.1.1.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        Object object1 = this.L$0;
                                                        Object object2 = a.getCOROUTINE_SUSPENDED();
                                                        switch(this.label) {
                                                            case 0: {
                                                                r.throwOnFailure(object0);
                                                                this.L$0 = null;
                                                                this.label = 1;
                                                                return this.$collector.invoke(object1, this) == object2 ? object2 : L.INSTANCE;
                                                            }
                                                            case 1: {
                                                                r.throwOnFailure(object0);
                                                                return L.INSTANCE;
                                                            }
                                                            default: {
                                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                            }
                                                        }
                                                    }
                                                };
                                                this.label = 1;
                                                return j.collectLatest(this.$flow, flowKt$collectAsEventWithLifecycle$1$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                return L.INSTANCE;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                    }
                                };
                                this.label = 1;
                                return RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycleOwner, this.$minActiveState, flowKt$collectAsEventWithLifecycle$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                ((s)o1).updateRememberedValue(flowKt$collectAsEventWithLifecycle$1$10);
                object0 = flowKt$collectAsEventWithLifecycle$1$10;
            }
            EffectsKt.LaunchedEffect(f1, h0, ((p)object0), ((s)o1), v4 >> 3 & 14 | v4 << 3 & 0x70);
            f2 = f1;
            lifecycle$State1 = lifecycle$State2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            f2 = f1;
            lifecycle$State1 = lifecycle$State0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new q(h0, f2, lifecycle$State1, p0, v, v1, 4));
        }
    }

    public static final a2 collectAsStateWithLifecycle(e0 e00, y y0, Lifecycle.State lifecycle$State0, o o0, int v, int v1) {
        A.checkNotNullParameter(e00, "<this>");
        if((v1 & 1) != 0) {
            y0 = ((F)((s)o0).consume(androidx.lifecycle.compose.p.getLocalLifecycleOwner())).getLifecycle();
        }
        if((v1 & 2) != 0) {
            lifecycle$State0 = Lifecycle.State.STARTED;
        }
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = e00.getValue();
            ((s)o0).updateRememberedValue(object0);
        }
        return FlowKt.collectAsStateWithLifecycle(e00, object0, y0, lifecycle$State0, ((s)o0), v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00, 0);
    }

    public static final a2 collectAsStateWithLifecycle(h h0, Object object0, y y0, Lifecycle.State lifecycle$State0, o o0, int v, int v1) {
        Object object2;
        A.checkNotNullParameter(h0, "<this>");
        if((v1 & 2) != 0) {
            y0 = ((F)((s)o0).consume(androidx.lifecycle.compose.p.getLocalLifecycleOwner())).getLifecycle();
        }
        if((v1 & 4) != 0) {
            lifecycle$State0 = Lifecycle.State.STARTED;
        }
        boolean z = ((s)o0).changed(h0);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == o.Companion.getEmpty()) {
            ((s)o0).updateRememberedValue(object0);
            object2 = object0;
        }
        else {
            object2 = object1;
        }
        boolean z1 = ((s)o0).changedInstance(y0);
        boolean z2 = (v & 0x1C00 ^ 0xC00) > 0x800 && ((s)o0).changed(lifecycle$State0.ordinal()) || (v & 0xC00) == 0x800;
        boolean z3 = ((s)o0).changedInstance(h0);
        Object object3 = ((s)o0).rememberedValue();
        if((z1 | z2 | z3) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new p(y0, lifecycle$State0, h0, null) {
                final y $lifecycle;
                final Lifecycle.State $minActiveState;
                final h $this_collectAsStateWithLifecycle;
                private Object L$0;
                int label;

                {
                    this.$lifecycle = y0;
                    this.$minActiveState = lifecycle$State0;
                    this.$this_collectAsStateWithLifecycle = h0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new net.daum.android.cafe.extension.FlowKt.collectAsStateWithLifecycle.2.1(this.$lifecycle, this.$minActiveState, this.$this_collectAsStateWithLifecycle, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                public final Object invoke(Y0 y00, d d0) {
                    return ((net.daum.android.cafe.extension.FlowKt.collectAsStateWithLifecycle.2.1)this.create(y00, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((Y0)object0), ((d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Y0 y00 = (Y0)this.L$0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            net.daum.android.cafe.extension.FlowKt.collectAsStateWithLifecycle.2.1.1 flowKt$collectAsStateWithLifecycle$2$1$10 = new p(y00, null) {
                                final Y0 $$this$produceState;
                                final h $this_collectAsStateWithLifecycle;
                                int label;

                                {
                                    this.$this_collectAsStateWithLifecycle = h0;
                                    this.$$this$produceState = y00;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new net.daum.android.cafe.extension.FlowKt.collectAsStateWithLifecycle.2.1.1(this.$this_collectAsStateWithLifecycle, this.$$this$produceState, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((net.daum.android.cafe.extension.FlowKt.collectAsStateWithLifecycle.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            u u0 = new u(this.$$this$produceState);
                                            this.label = 1;
                                            return this.$this_collectAsStateWithLifecycle.collect(u0, this) == object1 ? object1 : L.INSTANCE;
                                        }
                                        case 1: {
                                            r.throwOnFailure(object0);
                                            return L.INSTANCE;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                }
                            };
                            this.L$0 = null;
                            this.label = 1;
                            return RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycle, this.$minActiveState, flowKt$collectAsStateWithLifecycle$2$1$10, this) == object1 ? object1 : L.INSTANCE;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            };
            ((s)o0).updateRememberedValue(object3);
        }
        return N1.produceState(object2, h0, y0, lifecycle$State0, ((p)object3), ((s)o0), v >> 3 & 8 | v << 3 & 0x70 | v & 0x380 | v & 0x1C00);
    }

    public static final h flowZip(h h0, h h1, U7.q q0) {
        A.checkNotNullParameter(h0, "firstFlow");
        A.checkNotNullParameter(h1, "secondFlow");
        A.checkNotNullParameter(q0, "transform");
        return j.zip(h0, h1, q0);
    }

    public static final N0 launchWithLifecycle(h h0, ComponentActivity componentActivity0, Lifecycle.State lifecycle$State0, p p0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(componentActivity0, "activity");
        A.checkNotNullParameter(lifecycle$State0, "minActiveState");
        A.checkNotNullParameter(p0, "action");
        return FlowKt.launchWithLifecycle(h0, componentActivity0.getLifecycle(), lifecycle$State0, p0);
    }

    public static final N0 launchWithLifecycle(h h0, J j0, Lifecycle.State lifecycle$State0, p p0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(lifecycle$State0, "minActiveState");
        A.checkNotNullParameter(p0, "action");
        return FlowKt.launchWithLifecycle(h0, j0.getViewLifecycleOwner().getLifecycle(), lifecycle$State0, p0);
    }

    public static final N0 launchWithLifecycle(h h0, y y0, Lifecycle.State lifecycle$State0, p p0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(lifecycle$State0, "minActiveState");
        A.checkNotNullParameter(p0, "action");
        return j.launchIn(j.onEach(FlowExtKt.flowWithLifecycle(h0, y0, lifecycle$State0), p0), LifecycleKt.getCoroutineScope(y0));
    }

    public static N0 launchWithLifecycle$default(h h0, ComponentActivity componentActivity0, Lifecycle.State lifecycle$State0, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            lifecycle$State0 = Lifecycle.State.CREATED;
        }
        return FlowKt.launchWithLifecycle(h0, componentActivity0, lifecycle$State0, p0);
    }

    public static N0 launchWithLifecycle$default(h h0, J j0, Lifecycle.State lifecycle$State0, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            lifecycle$State0 = Lifecycle.State.CREATED;
        }
        return FlowKt.launchWithLifecycle(h0, j0, lifecycle$State0, p0);
    }

    public static N0 launchWithLifecycle$default(h h0, y y0, Lifecycle.State lifecycle$State0, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            lifecycle$State0 = Lifecycle.State.CREATED;
        }
        return FlowKt.launchWithLifecycle(h0, y0, lifecycle$State0, p0);
    }

    public static final h throttleFirst(h h0, long v) {
        A.checkNotNullParameter(h0, "<this>");
        return j.flow(new p(h0, v, null) {
            final h $this_throttleFirst;
            final long $windowDuration;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$this_throttleFirst = h0;
                this.$windowDuration = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.extension.FlowKt.throttleFirst.1(this.$this_throttleFirst, this.$windowDuration, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.extension.FlowKt.throttleFirst.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0 = (i)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v v0 = new v(new Ref.LongRef(), this.$windowDuration, i0);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return this.$this_throttleFirst.collect(v0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        Ref.LongRef ref$LongRef0 = (Ref.LongRef)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }
}

