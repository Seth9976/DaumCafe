package androidx.compose.animation.core;

import U7.l;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.collection.e;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public final class InfiniteTransition {
    public static final int $stable = 8;
    public final String a;
    public final e b;
    public final D0 c;
    public long d;
    public final D0 e;

    public InfiniteTransition(String s) {
        super();
        this.a = s;
        this.b = new e(new O[16], 0);
        this.c = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.d = 0x8000000000000000L;
        this.e = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
    }

    public static final void access$onFrame(InfiniteTransition infiniteTransition0, long v) {
        int v2;
        e e0 = infiniteTransition0.b;
        int v1 = e0.getSize();
        if(v1 > 0) {
            Object[] arr_object = e0.getContent();
            v2 = 1;
            int v3 = 0;
            do {
                O o0 = (O)arr_object[v3];
                if(!o0.isFinished$animation_core_release()) {
                    o0.onPlayTimeChanged$animation_core_release(v);
                }
                if(!o0.isFinished$animation_core_release()) {
                    v2 = 0;
                }
                ++v3;
            }
            while(v3 < v1);
        }
        else {
            v2 = 1;
        }
        infiniteTransition0.e.setValue(Boolean.valueOf(((boolean)(v2 ^ 1))));
    }

    public static final void access$setRefreshChildNeeded(InfiniteTransition infiniteTransition0, boolean z) {
        infiniteTransition0.c.setValue(Boolean.valueOf(z));
    }

    public final void addAnimation$animation_core_release(O o0) {
        this.b.add(o0);
        this.c.setValue(Boolean.TRUE);
    }

    public final List getAnimations() {
        return this.b.asMutableList();
    }

    public final String getLabel() {
        return this.a;
    }

    public final void removeAnimation$animation_core_release(O o0) {
        this.b.remove(o0);
    }

    public final void run$animation_core_release(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xED0B0967);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(null, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            if(((Boolean)this.e.getValue()).booleanValue() || ((Boolean)this.c.getValue()).booleanValue()) {
                ((s)o1).startReplaceGroup(0x6683D52A);
                boolean z = ((s)o1).changedInstance(this);
                Object object1 = ((s)o1).rememberedValue();
                if(z || object1 == n0.getEmpty()) {
                    object1 = new p(this, null) {
                        final D0 $toolingOverride;
                        private Object L$0;
                        Object L$1;
                        int label;

                        {
                            this.$toolingOverride = d00;
                            InfiniteTransition.this = infiniteTransition0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new androidx.compose.animation.core.InfiniteTransition.run.1.1(this.$toolingOverride, InfiniteTransition.this, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.compose.animation.core.InfiniteTransition.run.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Ref.FloatRef ref$FloatRef0;
                            V v0;
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    v0 = (V)this.L$0;
                                    ref$FloatRef0 = new Ref.FloatRef();
                                    ref$FloatRef0.element = 1.0f;
                                    break;
                                }
                                case 1: {
                                    ref$FloatRef0 = (Ref.FloatRef)this.L$1;
                                    V v1 = (V)this.L$0;
                                    r.throwOnFailure(object0);
                                    v0 = v1;
                                    goto label_23;
                                }
                                case 2: {
                                    ref$FloatRef0 = (Ref.FloatRef)this.L$1;
                                    V v2 = (V)this.L$0;
                                    r.throwOnFailure(object0);
                                    v0 = v2;
                                    break;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                            do {
                                do {
                                    androidx.compose.animation.core.InfiniteTransition.run.1.1.1 infiniteTransition$run$1$1$10 = new l(InfiniteTransition.this, ref$FloatRef0, v0) {
                                        final V $$this$LaunchedEffect;
                                        final Ref.FloatRef $durationScale;
                                        final D0 $toolingOverride;

                                        {
                                            this.$toolingOverride = d00;
                                            InfiniteTransition.this = infiniteTransition0;
                                            this.$durationScale = ref$FloatRef0;
                                            this.$$this$LaunchedEffect = v0;
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke(((Number)object0).longValue());
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(long v) {
                                            a2 a20 = (a2)this.$toolingOverride.getValue();
                                            long v1 = a20 == null ? v : ((Number)a20.getValue()).longValue();
                                            int v2 = 0;
                                            if(Long.compare(InfiniteTransition.this.d, 0x8000000000000000L) == 0 || this.$durationScale.element != SuspendAnimationKt.getDurationScale(this.$$this$LaunchedEffect.getCoroutineContext())) {
                                                InfiniteTransition.this.d = v;
                                                e e0 = InfiniteTransition.this.b;
                                                int v3 = e0.getSize();
                                                if(v3 > 0) {
                                                    Object[] arr_object = e0.getContent();
                                                    int v4 = 0;
                                                    while(true) {
                                                        ((O)arr_object[v4]).reset$animation_core_release();
                                                        ++v4;
                                                        if(v4 >= v3) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                this.$durationScale.element = SuspendAnimationKt.getDurationScale(this.$$this$LaunchedEffect.getCoroutineContext());
                                            }
                                            if(this.$durationScale.element == 0.0f) {
                                                e e1 = InfiniteTransition.this.b;
                                                int v5 = e1.getSize();
                                                if(v5 > 0) {
                                                    Object[] arr_object1 = e1.getContent();
                                                    do {
                                                        ((O)arr_object1[v2]).skipToEnd$animation_core_release();
                                                        ++v2;
                                                    }
                                                    while(v2 < v5);
                                                }
                                            }
                                            else {
                                                InfiniteTransition.access$onFrame(InfiniteTransition.this, ((long)(((float)(v1 - InfiniteTransition.this.d)) / this.$durationScale.element)));
                                            }
                                        }
                                    };
                                    this.L$0 = v0;
                                    this.L$1 = ref$FloatRef0;
                                    this.label = 1;
                                    if(InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(infiniteTransition$run$1$1$10, this) == object1) {
                                        return object1;
                                    }
                                label_23:
                                }
                                while(ref$FloatRef0.element != 0.0f);
                                h h0 = N1.snapshotFlow(new U7.a() {
                                    final V $$this$LaunchedEffect;

                                    {
                                        this.$$this$LaunchedEffect = v0;
                                        super(0);
                                    }

                                    public final Float invoke() {
                                        return SuspendAnimationKt.getDurationScale(this.$$this$LaunchedEffect.getCoroutineContext());
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        return this.invoke();
                                    }
                                });
                                androidx.compose.animation.core.InfiniteTransition.run.1.1.3 infiniteTransition$run$1$1$30 = new p() {
                                    float F$0;
                                    int label;

                                    {
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        d d1 = new androidx.compose.animation.core.InfiniteTransition.run.1.1.3(d0);
                                        d1.F$0 = ((Number)object0).floatValue();
                                        return d1;
                                    }

                                    public final Object invoke(float f, d d0) {
                                        return ((androidx.compose.animation.core.InfiniteTransition.run.1.1.3)this.create(f, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((Number)object0).floatValue(), ((d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        return this.F$0 > 0.0f ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
                                    }
                                };
                                this.L$0 = v0;
                                this.L$1 = ref$FloatRef0;
                                this.label = 2;
                            }
                            while(j.first(h0, infiniteTransition$run$1$1$30, this) != object1);
                            return object1;
                        }
                    };
                    ((s)o1).updateRememberedValue(object1);
                }
                EffectsKt.LaunchedEffect(this, ((p)object1), ((s)o1), v1 & 14);
            }
            else {
                ((s)o1).startReplaceGroup(0x669B07D8);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;
                final InfiniteTransition $tmp2_rcvr;

                {
                    this.$tmp2_rcvr = infiniteTransition0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp2_rcvr.run$animation_core_release(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

