package androidx.compose.animation.core;

import O7.f;
import U7.a;
import U7.l;
import U7.p;
import W7.d;
import Z7.B;
import Z7.q;
import androidx.collection.c0;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.collections.G;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class SeekableTransitionState extends D0 {
    public static final int $stable;
    public final androidx.compose.runtime.D0 b;
    public final androidx.compose.runtime.D0 c;
    public Object d;
    public Transition e;
    public long f;
    public final a g;
    public final z0 h;
    public r i;
    public final b j;
    public final MutatorMutex k;
    public long l;
    public final c0 m;
    public g0 n;
    public final l o;
    public float p;
    public final l q;
    public static final f0 r;
    public static final i s;
    public static final i t;

    static {
        SeekableTransitionState.r = new f0(null);
        SeekableTransitionState.$stable = 8;
        SeekableTransitionState.s = new i(0.0f);
        SeekableTransitionState.t = new i(1.0f);
    }

    public SeekableTransitionState(Object object0) {
        super(null);
        this.b = S1.mutableStateOf$default(object0, null, 2, null);
        this.c = S1.mutableStateOf$default(object0, null, 2, null);
        this.d = object0;
        this.g = new a() {
            {
                SeekableTransitionState.this = seekableTransitionState0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                Transition transition0 = SeekableTransitionState.access$getTransition$p(SeekableTransitionState.this);
                long v = transition0 == null ? 0L : transition0.getTotalDurationNanos();
                SeekableTransitionState.this.setTotalDurationNanos$animation_core_release(v);
            }
        };
        this.h = U0.mutableFloatStateOf(0.0f);
        this.j = MutexKt.Mutex$default(false, 1, null);
        this.k = new MutatorMutex();
        this.l = 0x8000000000000000L;
        this.m = new c0(0, 1, null);
        this.o = new l() {
            {
                SeekableTransitionState.this = seekableTransitionState0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).longValue());
                return L.INSTANCE;
            }

            public final void invoke(long v) {
                SeekableTransitionState.access$setLastFrameTimeNanos$p(SeekableTransitionState.this, v);
            }
        };
        this.q = new l() {
            {
                SeekableTransitionState.this = seekableTransitionState0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).longValue());
                return L.INSTANCE;
            }

            public final void invoke(long v) {
                SeekableTransitionState.access$setLastFrameTimeNanos$p(SeekableTransitionState.this, v);
                long v1 = d.roundToLong(((double)(v - SeekableTransitionState.access$getLastFrameTimeNanos$p(SeekableTransitionState.this))) / ((double)SeekableTransitionState.access$getDurationScale$p(SeekableTransitionState.this)));
                if(SeekableTransitionState.access$getInitialValueAnimations$p(SeekableTransitionState.this).isNotEmpty()) {
                    c0 c00 = SeekableTransitionState.access$getInitialValueAnimations$p(SeekableTransitionState.this);
                    SeekableTransitionState seekableTransitionState0 = SeekableTransitionState.this;
                    Object[] arr_object = c00.content;
                    int v2 = c00._size;
                    int v3 = 0;
                    for(int v4 = 0; v4 < v2; ++v4) {
                        g0 g00 = (g0)arr_object[v4];
                        SeekableTransitionState.access$recalculateAnimationValue(seekableTransitionState0, g00, v1);
                        g00.setComplete(true);
                    }
                    Transition transition0 = SeekableTransitionState.access$getTransition$p(SeekableTransitionState.this);
                    if(transition0 != null) {
                        transition0.updateInitialValues$animation_core_release();
                    }
                    c0 c01 = SeekableTransitionState.access$getInitialValueAnimations$p(SeekableTransitionState.this);
                    int v5 = c01._size;
                    Object[] arr_object1 = c01.content;
                    q q0 = B.until(0, v5);
                    int v6 = q0.getFirst();
                    int v7 = q0.getLast();
                    if(v6 <= v7) {
                        while(true) {
                            arr_object1[v6 - v3] = arr_object1[v6];
                            if(((g0)arr_object1[v6]).isComplete()) {
                                ++v3;
                            }
                            if(v6 == v7) {
                                break;
                            }
                            ++v6;
                        }
                    }
                    G.fill(arr_object1, null, v5 - v3, v5);
                    c01._size -= v3;
                }
                g0 g01 = SeekableTransitionState.access$getCurrentAnimation$p(SeekableTransitionState.this);
                if(g01 != null) {
                    g01.setDurationNanos(SeekableTransitionState.this.getTotalDurationNanos$animation_core_release());
                    SeekableTransitionState.access$recalculateAnimationValue(SeekableTransitionState.this, g01, v1);
                    SeekableTransitionState.access$setFraction(SeekableTransitionState.this, g01.getValue());
                    if(g01.getValue() == 1.0f) {
                        SeekableTransitionState.access$setCurrentAnimation$p(SeekableTransitionState.this, null);
                    }
                    SeekableTransitionState.access$seekToFraction(SeekableTransitionState.this);
                }
            }
        };
    }

    public final Object a(kotlin.coroutines.d d0) {
        float f = SuspendAnimationKt.getDurationScale(d0.getContext());
        if(f <= 0.0f) {
            this.b();
            return L.INSTANCE;
        }
        this.p = f;
        Object object0 = MonotonicFrameClockKt.withFrameNanos(this.q, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object access$animateOneFrame(SeekableTransitionState seekableTransitionState0, kotlin.coroutines.d d0) {
        return seekableTransitionState0.a(d0);
    }

    public static final Object access$doOneFrame(SeekableTransitionState seekableTransitionState0, kotlin.coroutines.d d0) {
        Object object0;
        if(seekableTransitionState0.l == 0x8000000000000000L) {
            object0 = MonotonicFrameClockKt.withFrameNanos(seekableTransitionState0.o, d0);
            if(object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                return L.INSTANCE;
            }
        }
        else {
            object0 = seekableTransitionState0.a(d0);
            if(object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                return L.INSTANCE;
            }
        }
        return object0;
    }

    public static final float access$getDurationScale$p(SeekableTransitionState seekableTransitionState0) {
        return seekableTransitionState0.p;
    }

    public static final long access$getLastFrameTimeNanos$p(SeekableTransitionState seekableTransitionState0) {
        return seekableTransitionState0.l;
    }

    public static final Transition access$getTransition$p(SeekableTransitionState seekableTransitionState0) {
        return seekableTransitionState0.e;
    }

    public static final void access$moveAnimationToInitialState(SeekableTransitionState seekableTransitionState0) {
        Transition transition0 = seekableTransitionState0.e;
        if(transition0 != null) {
            g0 g00 = seekableTransitionState0.n;
            if(g00 == null) {
                if(seekableTransitionState0.f <= 0L || seekableTransitionState0.getFraction() == 1.0f || A.areEqual(seekableTransitionState0.getCurrentState(), seekableTransitionState0.getTargetState())) {
                    g00 = null;
                }
                else {
                    g00 = new g0();
                    g00.setValue(seekableTransitionState0.getFraction());
                    long v = seekableTransitionState0.f;
                    g00.setDurationNanos(v);
                    g00.setAnimationSpecDuration(d.roundToLong((1.0 - ((double)seekableTransitionState0.getFraction())) * ((double)v)));
                    g00.getStart().set$animation_core_release(0, seekableTransitionState0.getFraction());
                }
            }
            if(g00 != null) {
                g00.setDurationNanos(seekableTransitionState0.f);
                seekableTransitionState0.m.add(g00);
                transition0.setInitialAnimations$animation_core_release(g00);
            }
            seekableTransitionState0.n = null;
        }
    }

    public static final void access$recalculateAnimationValue(SeekableTransitionState seekableTransitionState0, g0 g00, long v) {
        seekableTransitionState0.getClass();
        long v1 = g00.getProgressNanos() + v;
        g00.setProgressNanos(v1);
        long v2 = g00.getAnimationSpecDuration();
        if(Long.compare(v1, v2) >= 0) {
            g00.setValue(1.0f);
            return;
        }
        I0 i00 = g00.getAnimationSpec();
        if(i00 != null) {
            g00.setValue(B.coerceIn(((i)i00.getValueFromNanos(v1, g00.getStart(), SeekableTransitionState.t, (g00.getInitialVelocity() == null ? SeekableTransitionState.s : g00.getInitialVelocity()))).get$animation_core_release(0), 0.0f, 1.0f));
            return;
        }
        g00.setValue(H0.lerp(g00.getStart().get$animation_core_release(0), 1.0f, ((float)v1) / ((float)v2)));
    }

    public static final Object access$runAnimations(SeekableTransitionState seekableTransitionState0, kotlin.coroutines.d d0) {
        SeekableTransitionState.runAnimations.1 seekableTransitionState$runAnimations$10;
        seekableTransitionState0.getClass();
        if(d0 instanceof SeekableTransitionState.runAnimations.1) {
            seekableTransitionState$runAnimations$10 = (SeekableTransitionState.runAnimations.1)d0;
            int v = seekableTransitionState$runAnimations$10.label;
            if((v & 0x80000000) == 0) {
                seekableTransitionState$runAnimations$10 = new SeekableTransitionState.runAnimations.1(seekableTransitionState0, d0);
            }
            else {
                seekableTransitionState$runAnimations$10.label = v ^ 0x80000000;
            }
        }
        else {
            seekableTransitionState$runAnimations$10 = new SeekableTransitionState.runAnimations.1(seekableTransitionState0, d0);
        }
        Object object0 = seekableTransitionState$runAnimations$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(seekableTransitionState$runAnimations$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                if(seekableTransitionState0.m.isEmpty() && seekableTransitionState0.n == null) {
                    return L.INSTANCE;
                }
                if(SuspendAnimationKt.getDurationScale(seekableTransitionState$runAnimations$10.getContext()) == 0.0f) {
                    seekableTransitionState0.b();
                    seekableTransitionState0.l = 0x8000000000000000L;
                    return L.INSTANCE;
                }
                if(seekableTransitionState0.l == 0x8000000000000000L) {
                    seekableTransitionState$runAnimations$10.L$0 = seekableTransitionState0;
                    seekableTransitionState$runAnimations$10.label = 1;
                    if(MonotonicFrameClockKt.withFrameNanos(seekableTransitionState0.o, seekableTransitionState$runAnimations$10) != object1) {
                        goto label_28;
                    }
                }
                else {
                    goto label_28;
                }
                break;
            }
            case 1: 
            case 2: {
                seekableTransitionState0 = (SeekableTransitionState)seekableTransitionState$runAnimations$10.L$0;
                kotlin.r.throwOnFailure(object0);
                while(true) {
                label_28:
                    if(!seekableTransitionState0.m.isNotEmpty() && seekableTransitionState0.n == null) {
                        seekableTransitionState0.l = 0x8000000000000000L;
                        return L.INSTANCE;
                    }
                    seekableTransitionState$runAnimations$10.L$0 = seekableTransitionState0;
                    seekableTransitionState$runAnimations$10.label = 2;
                    if(seekableTransitionState0.a(seekableTransitionState$runAnimations$10) != object1) {
                        continue;
                    }
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public static final void access$setFraction(SeekableTransitionState seekableTransitionState0, float f) {
        seekableTransitionState0.h.setFloatValue(f);
    }

    public static final Object access$waitForComposition(SeekableTransitionState seekableTransitionState0, kotlin.coroutines.d d0) {
        Object object5;
        SeekableTransitionState seekableTransitionState2;
        Object object2;
        SeekableTransitionState.waitForComposition.1 seekableTransitionState$waitForComposition$10;
        seekableTransitionState0.getClass();
        if(d0 instanceof SeekableTransitionState.waitForComposition.1) {
            seekableTransitionState$waitForComposition$10 = (SeekableTransitionState.waitForComposition.1)d0;
            int v = seekableTransitionState$waitForComposition$10.label;
            if((v & 0x80000000) == 0) {
                seekableTransitionState$waitForComposition$10 = new SeekableTransitionState.waitForComposition.1(seekableTransitionState0, d0);
            }
            else {
                seekableTransitionState$waitForComposition$10.label = v ^ 0x80000000;
            }
        }
        else {
            seekableTransitionState$waitForComposition$10 = new SeekableTransitionState.waitForComposition.1(seekableTransitionState0, d0);
        }
        Object object0 = seekableTransitionState$waitForComposition$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(seekableTransitionState$waitForComposition$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                object2 = seekableTransitionState0.getTargetState();
                seekableTransitionState$waitForComposition$10.L$0 = seekableTransitionState0;
                seekableTransitionState$waitForComposition$10.L$1 = object2;
                seekableTransitionState$waitForComposition$10.label = 1;
                if(kotlinx.coroutines.sync.a.lock$default(seekableTransitionState0.j, null, seekableTransitionState$waitForComposition$10, 1, null) != object1) {
                    goto label_26;
                }
                return object1;
            }
            case 1: {
                Object object3 = seekableTransitionState$waitForComposition$10.L$1;
                SeekableTransitionState seekableTransitionState1 = (SeekableTransitionState)seekableTransitionState$waitForComposition$10.L$0;
                kotlin.r.throwOnFailure(object0);
                object2 = object3;
                seekableTransitionState0 = seekableTransitionState1;
            label_26:
                seekableTransitionState$waitForComposition$10.L$0 = seekableTransitionState0;
                seekableTransitionState$waitForComposition$10.L$1 = object2;
                seekableTransitionState$waitForComposition$10.label = 2;
                s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(seekableTransitionState$waitForComposition$10), 1);
                s0.initCancellability();
                seekableTransitionState0.setCompositionContinuation$animation_core_release(s0);
                kotlinx.coroutines.sync.a.unlock$default(seekableTransitionState0.getCompositionContinuationMutex$animation_core_release(), null, 1, null);
                Object object4 = s0.getResult();
                if(object4 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(seekableTransitionState$waitForComposition$10);
                }
                if(object4 != object1) {
                    seekableTransitionState2 = seekableTransitionState0;
                    object5 = object2;
                    object0 = object4;
                    break;
                }
                return object1;
            }
            case 2: {
                object5 = seekableTransitionState$waitForComposition$10.L$1;
                seekableTransitionState2 = (SeekableTransitionState)seekableTransitionState$waitForComposition$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(A.areEqual(object0, object5)) {
            return L.INSTANCE;
        }
        seekableTransitionState2.l = 0x8000000000000000L;
        throw new CancellationException("targetState while waiting for composition");
    }

    public static final Object access$waitForCompositionAfterTargetStateChange(SeekableTransitionState seekableTransitionState0, kotlin.coroutines.d d0) {
        SeekableTransitionState seekableTransitionState2;
        Object object3;
        SeekableTransitionState seekableTransitionState1;
        SeekableTransitionState.waitForCompositionAfterTargetStateChange.1 seekableTransitionState$waitForCompositionAfterTargetStateChange$10;
        seekableTransitionState0.getClass();
        if(d0 instanceof SeekableTransitionState.waitForCompositionAfterTargetStateChange.1) {
            seekableTransitionState$waitForCompositionAfterTargetStateChange$10 = (SeekableTransitionState.waitForCompositionAfterTargetStateChange.1)d0;
            int v = seekableTransitionState$waitForCompositionAfterTargetStateChange$10.label;
            if((v & 0x80000000) == 0) {
                seekableTransitionState$waitForCompositionAfterTargetStateChange$10 = new SeekableTransitionState.waitForCompositionAfterTargetStateChange.1(seekableTransitionState0, d0);
            }
            else {
                seekableTransitionState$waitForCompositionAfterTargetStateChange$10.label = v ^ 0x80000000;
            }
        }
        else {
            seekableTransitionState$waitForCompositionAfterTargetStateChange$10 = new SeekableTransitionState.waitForCompositionAfterTargetStateChange.1(seekableTransitionState0, d0);
        }
        Object object0 = seekableTransitionState$waitForCompositionAfterTargetStateChange$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(seekableTransitionState$waitForCompositionAfterTargetStateChange$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                Object object2 = seekableTransitionState0.getTargetState();
                seekableTransitionState$waitForCompositionAfterTargetStateChange$10.L$0 = seekableTransitionState0;
                seekableTransitionState$waitForCompositionAfterTargetStateChange$10.L$1 = object2;
                seekableTransitionState$waitForCompositionAfterTargetStateChange$10.label = 1;
                if(kotlinx.coroutines.sync.a.lock$default(seekableTransitionState0.j, null, seekableTransitionState$waitForCompositionAfterTargetStateChange$10, 1, null) != object1) {
                    seekableTransitionState1 = seekableTransitionState0;
                    object3 = object2;
                    goto label_26;
                }
                return object1;
            }
            case 1: {
                object3 = seekableTransitionState$waitForCompositionAfterTargetStateChange$10.L$1;
                seekableTransitionState1 = (SeekableTransitionState)seekableTransitionState$waitForCompositionAfterTargetStateChange$10.L$0;
                kotlin.r.throwOnFailure(object0);
            label_26:
                if(A.areEqual(object3, seekableTransitionState1.d)) {
                    kotlinx.coroutines.sync.a.unlock$default(seekableTransitionState1.j, null, 1, null);
                    return L.INSTANCE;
                }
                seekableTransitionState$waitForCompositionAfterTargetStateChange$10.L$0 = seekableTransitionState1;
                seekableTransitionState$waitForCompositionAfterTargetStateChange$10.L$1 = object3;
                seekableTransitionState$waitForCompositionAfterTargetStateChange$10.label = 2;
                s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(seekableTransitionState$waitForCompositionAfterTargetStateChange$10), 1);
                s0.initCancellability();
                seekableTransitionState1.setCompositionContinuation$animation_core_release(s0);
                kotlinx.coroutines.sync.a.unlock$default(seekableTransitionState1.getCompositionContinuationMutex$animation_core_release(), null, 1, null);
                object0 = s0.getResult();
                if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(seekableTransitionState$waitForCompositionAfterTargetStateChange$10);
                }
                if(object0 != object1) {
                    seekableTransitionState2 = seekableTransitionState1;
                    break;
                }
                return object1;
            }
            case 2: {
                object3 = seekableTransitionState$waitForCompositionAfterTargetStateChange$10.L$1;
                seekableTransitionState2 = (SeekableTransitionState)seekableTransitionState$waitForCompositionAfterTargetStateChange$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(A.areEqual(object0, object3)) {
            return L.INSTANCE;
        }
        seekableTransitionState2.l = 0x8000000000000000L;
        throw new CancellationException("snapTo() was canceled because state was changed to " + object0 + " instead of " + object3);
    }

    public final Object animateTo(Object object0, H h0, kotlin.coroutines.d d0) {
        Transition transition0 = this.e;
        if(transition0 == null) {
            return L.INSTANCE;
        }
        androidx.compose.animation.core.SeekableTransitionState.animateTo.2 seekableTransitionState$animateTo$20 = new l(this, object0, h0, null) {
            final H $animationSpec;
            final Object $targetState;
            final Transition $transition;
            int label;

            {
                this.$transition = transition0;
                SeekableTransitionState.this = seekableTransitionState0;
                this.$targetState = object0;
                this.$animationSpec = h0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new androidx.compose.animation.core.SeekableTransitionState.animateTo.2(this.$transition, SeekableTransitionState.this, this.$targetState, this.$animationSpec, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((androidx.compose.animation.core.SeekableTransitionState.animateTo.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        androidx.compose.animation.core.SeekableTransitionState.animateTo.2.1 seekableTransitionState$animateTo$2$10 = new p(this.$targetState, this.$transition, this.$animationSpec, null) {
                            final H $animationSpec;
                            final Object $targetState;
                            final Transition $transition;
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                SeekableTransitionState.this = seekableTransitionState0;
                                this.$targetState = object0;
                                this.$transition = transition0;
                                this.$animationSpec = h0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new androidx.compose.animation.core.SeekableTransitionState.animateTo.2.1(SeekableTransitionState.this, this.$targetState, this.$transition, this.$animationSpec, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((androidx.compose.animation.core.SeekableTransitionState.animateTo.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                i i0;
                                b b0;
                                SeekableTransitionState seekableTransitionState0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        Object object2 = SeekableTransitionState.this.getTargetState();
                                        if(!A.areEqual(this.$targetState, object2)) {
                                            SeekableTransitionState.access$moveAnimationToInitialState(SeekableTransitionState.this);
                                            SeekableTransitionState.access$setFraction(SeekableTransitionState.this, 0.0f);
                                            this.$transition.updateTarget$animation_core_release(this.$targetState);
                                            this.$transition.setPlayTimeNanos(0L);
                                            SeekableTransitionState.this.setCurrentState$animation_core_release(object2);
                                            SeekableTransitionState.this.setTargetState$animation_core_release(this.$targetState);
                                        }
                                        b b1 = SeekableTransitionState.this.getCompositionContinuationMutex$animation_core_release();
                                        SeekableTransitionState seekableTransitionState1 = SeekableTransitionState.this;
                                        this.L$0 = b1;
                                        this.L$1 = seekableTransitionState1;
                                        this.label = 1;
                                        if(b1.lock(null, this) == object1) {
                                            return object1;
                                        }
                                        b0 = b1;
                                        seekableTransitionState0 = seekableTransitionState1;
                                        break;
                                    }
                                    case 1: {
                                        seekableTransitionState0 = (SeekableTransitionState)this.L$1;
                                        b0 = (b)this.L$0;
                                        kotlin.r.throwOnFailure(object0);
                                        break;
                                    }
                                    case 2: {
                                        kotlin.r.throwOnFailure(object0);
                                        goto label_45;
                                    }
                                    case 3: {
                                        kotlin.r.throwOnFailure(object0);
                                        goto label_48;
                                    }
                                    case 4: {
                                        kotlin.r.throwOnFailure(object0);
                                        goto label_81;
                                    }
                                    case 5: {
                                        kotlin.r.throwOnFailure(object0);
                                        SeekableTransitionState.access$setFraction(SeekableTransitionState.this, 0.0f);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                try {
                                    Object object3 = seekableTransitionState0.getComposedTargetState$animation_core_release();
                                }
                                catch(Throwable throwable0) {
                                    b0.unlock(null);
                                    throw throwable0;
                                }
                                b0.unlock(null);
                                if(!A.areEqual(this.$targetState, object3)) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if(SeekableTransitionState.access$doOneFrame(SeekableTransitionState.this, this) == object1) {
                                        return object1;
                                    }
                                label_45:
                                    this.label = 3;
                                    if(SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(SeekableTransitionState.this, this) == object1) {
                                        return object1;
                                    }
                                }
                            label_48:
                                if(!A.areEqual(SeekableTransitionState.this.getCurrentState(), this.$targetState)) {
                                    if(SeekableTransitionState.this.getFraction() < 1.0f) {
                                        g0 g00 = SeekableTransitionState.this.n;
                                        O0 o00 = this.$animationSpec == null ? null : this.$animationSpec.vectorize(H0.getVectorConverter(u.INSTANCE));
                                        if(g00 == null || !A.areEqual(o00, g00.getAnimationSpec())) {
                                            I0 i00 = g00 == null ? null : g00.getAnimationSpec();
                                            if(i00 != null) {
                                                i0 = (i)i00.getVelocityFromNanos(g00.getProgressNanos(), g00.getStart(), SeekableTransitionState.r.getTarget1(), (g00.getInitialVelocity() == null ? SeekableTransitionState.r.getZeroVelocity() : g00.getInitialVelocity()));
                                            }
                                            else if(g00 == null || g00.getProgressNanos() == 0L) {
                                                i0 = SeekableTransitionState.r.getZeroVelocity();
                                            }
                                            else {
                                                long v = g00.getDurationNanos() == 0x8000000000000000L ? SeekableTransitionState.this.getTotalDurationNanos$animation_core_release() : g00.getDurationNanos();
                                                i0 = ((float)v) / 1000000000.0f <= 0.0f ? SeekableTransitionState.r.getZeroVelocity() : new i(1.0f / (((float)v) / 1000000000.0f));
                                            }
                                            if(g00 == null) {
                                                g00 = new g0();
                                            }
                                            g00.setAnimationSpec(o00);
                                            g00.setComplete(false);
                                            g00.setValue(SeekableTransitionState.this.getFraction());
                                            g00.getStart().set$animation_core_release(0, SeekableTransitionState.this.getFraction());
                                            g00.setDurationNanos(SeekableTransitionState.this.getTotalDurationNanos$animation_core_release());
                                            g00.setProgressNanos(0L);
                                            g00.setInitialVelocity(i0);
                                            g00.setAnimationSpecDuration((o00 == null ? d.roundToLong((1.0 - ((double)SeekableTransitionState.this.getFraction())) * ((double)SeekableTransitionState.this.getTotalDurationNanos$animation_core_release())) : o00.getDurationNanos(g00.getStart(), SeekableTransitionState.r.getTarget1(), i0)));
                                            SeekableTransitionState.this.n = g00;
                                        }
                                    }
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.label = 4;
                                    if(SeekableTransitionState.access$runAnimations(SeekableTransitionState.this, this) == object1) {
                                        return object1;
                                    }
                                label_81:
                                    SeekableTransitionState.this.setCurrentState$animation_core_release(this.$targetState);
                                    this.label = 5;
                                    if(SeekableTransitionState.access$waitForComposition(SeekableTransitionState.this, this) == object1) {
                                        return object1;
                                    }
                                    SeekableTransitionState.access$setFraction(SeekableTransitionState.this, 0.0f);
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(W.coroutineScope(seekableTransitionState$animateTo$2$10, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.$transition.onTransitionEnd$animation_core_release();
                return L.INSTANCE;
            }
        };
        Object object1 = MutatorMutex.mutate$default(this.k, null, seekableTransitionState$animateTo$20, d0, 1, null);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public static Object animateTo$default(SeekableTransitionState seekableTransitionState0, Object object0, H h0, kotlin.coroutines.d d0, int v, Object object1) {
        if((v & 1) != 0) {
            object0 = seekableTransitionState0.getTargetState();
        }
        if((v & 2) != 0) {
            h0 = null;
        }
        return seekableTransitionState0.animateTo(object0, h0, d0);
    }

    public final void b() {
        Transition transition0 = this.e;
        if(transition0 != null) {
            transition0.clearInitialAnimations$animation_core_release();
        }
        this.m.clear();
        if(this.n != null) {
            this.n = null;
            this.h.setFloatValue(1.0f);
            this.c();
        }
    }

    public final void c() {
        Transition transition0 = this.e;
        if(transition0 == null) {
            return;
        }
        transition0.seekAnimations$animation_core_release(d.roundToLong(((double)this.getFraction()) * ((double)transition0.getTotalDurationNanos())));
    }

    public final Object getComposedTargetState$animation_core_release() {
        return this.d;
    }

    public final r getCompositionContinuation$animation_core_release() {
        return this.i;
    }

    public final b getCompositionContinuationMutex$animation_core_release() {
        return this.j;
    }

    @Override  // androidx.compose.animation.core.D0
    public Object getCurrentState() {
        return this.c.getValue();
    }

    public final float getFraction() {
        return this.h.getFloatValue();
    }

    @Override  // androidx.compose.animation.core.D0
    public Object getTargetState() {
        return this.b.getValue();
    }

    public final long getTotalDurationNanos$animation_core_release() {
        return this.f;
    }

    public final void observeTotalDuration$animation_core_release() {
        TransitionKt.getSeekableStateObserver().observeReads(this, TransitionKt.access$getSeekableTransitionStateTotalDurationChanged$p(), this.g);
    }

    public final void onTotalDurationChanged$animation_core_release() {
        long v = this.f;
        this.observeTotalDuration$animation_core_release();
        long v1 = this.f;
        if(v != v1) {
            g0 g00 = this.n;
            if(g00 != null) {
                g00.setDurationNanos(v1);
                if(g00.getAnimationSpec() == null) {
                    g00.setAnimationSpecDuration(d.roundToLong((1.0 - ((double)g00.getStart().get$animation_core_release(0))) * ((double)this.f)));
                }
            }
            else if(v1 != 0L) {
                this.c();
            }
        }
    }

    public final Object seekTo(float f, Object object0, kotlin.coroutines.d d0) {
        if(Float.compare(0.0f, f) > 0 || f > 1.0f) {
            d0.throwIllegalArgumentException(("Expecting fraction between 0 and 1. Got " + f));
        }
        Transition transition0 = this.e;
        if(transition0 == null) {
            return L.INSTANCE;
        }
        androidx.compose.animation.core.SeekableTransitionState.seekTo.3 seekableTransitionState$seekTo$30 = new l(this.getTargetState(), this, transition0, f, null) {
            final float $fraction;
            final Object $oldTargetState;
            final Object $targetState;
            final Transition $transition;
            int label;

            {
                this.$targetState = object0;
                this.$oldTargetState = object1;
                SeekableTransitionState.this = seekableTransitionState0;
                this.$transition = transition0;
                this.$fraction = f;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new androidx.compose.animation.core.SeekableTransitionState.seekTo.3(this.$targetState, this.$oldTargetState, SeekableTransitionState.this, this.$transition, this.$fraction, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((androidx.compose.animation.core.SeekableTransitionState.seekTo.3)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        androidx.compose.animation.core.SeekableTransitionState.seekTo.3.1 seekableTransitionState$seekTo$3$10 = new p(this.$oldTargetState, SeekableTransitionState.this, this.$transition, this.$fraction, null) {
                            final float $fraction;
                            final Object $oldTargetState;
                            final Object $targetState;
                            final Transition $transition;
                            private Object L$0;
                            int label;

                            {
                                this.$targetState = object0;
                                this.$oldTargetState = object1;
                                SeekableTransitionState.this = seekableTransitionState0;
                                this.$transition = transition0;
                                this.$fraction = f;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new androidx.compose.animation.core.SeekableTransitionState.seekTo.3.1(this.$targetState, this.$oldTargetState, SeekableTransitionState.this, this.$transition, this.$fraction, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((androidx.compose.animation.core.SeekableTransitionState.seekTo.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        V v0 = (V)this.L$0;
                                        if(A.areEqual(this.$targetState, this.$oldTargetState)) {
                                            SeekableTransitionState.this.n = null;
                                            if(A.areEqual(SeekableTransitionState.this.getCurrentState(), this.$targetState)) {
                                                return L.INSTANCE;
                                            }
                                        }
                                        else {
                                            SeekableTransitionState.access$moveAnimationToInitialState(SeekableTransitionState.this);
                                        }
                                        if(!A.areEqual(this.$targetState, this.$oldTargetState)) {
                                            this.$transition.updateTarget$animation_core_release(this.$targetState);
                                            this.$transition.setPlayTimeNanos(0L);
                                            SeekableTransitionState.this.setTargetState$animation_core_release(this.$targetState);
                                            this.$transition.resetAnimationFraction$animation_core_release(this.$fraction);
                                        }
                                        SeekableTransitionState.access$setFraction(SeekableTransitionState.this, this.$fraction);
                                        if(SeekableTransitionState.this.m.isNotEmpty()) {
                                            kotlinx.coroutines.l.launch$default(v0, null, null, new p(null) {
                                                int label;

                                                {
                                                    SeekableTransitionState.this = seekableTransitionState0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                    return new androidx.compose.animation.core.SeekableTransitionState.seekTo.3.1.1(SeekableTransitionState.this, d0);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                                }

                                                public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                    return ((androidx.compose.animation.core.SeekableTransitionState.seekTo.3.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            kotlin.r.throwOnFailure(object0);
                                                            this.label = 1;
                                                            return SeekableTransitionState.access$runAnimations(SeekableTransitionState.this, this) == object1 ? object1 : L.INSTANCE;
                                                        }
                                                        case 1: {
                                                            kotlin.r.throwOnFailure(object0);
                                                            return L.INSTANCE;
                                                        }
                                                        default: {
                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                        }
                                                    }
                                                }
                                            }, 3, null);
                                        }
                                        else {
                                            SeekableTransitionState.this.l = 0x8000000000000000L;
                                        }
                                        this.label = 1;
                                        if(SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(SeekableTransitionState.this, this) == object1) {
                                            return object1;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                SeekableTransitionState.this.c();
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return W.coroutineScope(seekableTransitionState$seekTo$3$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object1 = MutatorMutex.mutate$default(this.k, null, seekableTransitionState$seekTo$30, d0, 1, null);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public static Object seekTo$default(SeekableTransitionState seekableTransitionState0, float f, Object object0, kotlin.coroutines.d d0, int v, Object object1) {
        if((v & 2) != 0) {
            object0 = seekableTransitionState0.getTargetState();
        }
        return seekableTransitionState0.seekTo(f, object0, d0);
    }

    public final void setComposedTargetState$animation_core_release(Object object0) {
        this.d = object0;
    }

    public final void setCompositionContinuation$animation_core_release(r r0) {
        this.i = r0;
    }

    @Override  // androidx.compose.animation.core.D0
    public void setCurrentState$animation_core_release(Object object0) {
        this.c.setValue(object0);
    }

    @Override  // androidx.compose.animation.core.D0
    public void setTargetState$animation_core_release(Object object0) {
        this.b.setValue(object0);
    }

    public final void setTotalDurationNanos$animation_core_release(long v) {
        this.f = v;
    }

    public final Object snapTo(Object object0, kotlin.coroutines.d d0) {
        Transition transition0 = this.e;
        if(transition0 == null) {
            return L.INSTANCE;
        }
        if(A.areEqual(this.getCurrentState(), object0) && A.areEqual(this.getTargetState(), object0)) {
            return L.INSTANCE;
        }
        androidx.compose.animation.core.SeekableTransitionState.snapTo.2 seekableTransitionState$snapTo$20 = new l(object0, transition0, null) {
            final Object $targetState;
            final Transition $transition;
            int label;

            {
                SeekableTransitionState.this = seekableTransitionState0;
                this.$targetState = object0;
                this.$transition = transition0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new androidx.compose.animation.core.SeekableTransitionState.snapTo.2(SeekableTransitionState.this, this.$targetState, this.$transition, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((androidx.compose.animation.core.SeekableTransitionState.snapTo.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                float f;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        SeekableTransitionState.this.b();
                        SeekableTransitionState.this.l = 0x8000000000000000L;
                        SeekableTransitionState.access$setFraction(SeekableTransitionState.this, 0.0f);
                        Object object2 = this.$targetState;
                        if(A.areEqual(object2, SeekableTransitionState.this.getCurrentState())) {
                            f = -4.0f;
                        }
                        else {
                            f = A.areEqual(object2, SeekableTransitionState.this.getTargetState()) ? -5.0f : -3.0f;
                        }
                        this.$transition.updateTarget$animation_core_release(this.$targetState);
                        this.$transition.setPlayTimeNanos(0L);
                        SeekableTransitionState.this.setTargetState$animation_core_release(this.$targetState);
                        SeekableTransitionState.access$setFraction(SeekableTransitionState.this, 0.0f);
                        SeekableTransitionState.this.setCurrentState$animation_core_release(this.$targetState);
                        this.$transition.resetAnimationFraction$animation_core_release(f);
                        if(f == -3.0f) {
                            this.label = 1;
                            if(SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(SeekableTransitionState.this, this) == object1) {
                                return object1;
                            }
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.$transition.onTransitionEnd$animation_core_release();
                return L.INSTANCE;
            }
        };
        Object object1 = MutatorMutex.mutate$default(this.k, null, seekableTransitionState$snapTo$20, d0, 1, null);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    @Override  // androidx.compose.animation.core.D0
    public void transitionConfigured$animation_core_release(Transition transition0) {
        if(this.e != null && !A.areEqual(transition0, this.e)) {
            d0.throwIllegalStateException(("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.e + ", new instance: " + transition0));
        }
        this.e = transition0;
    }

    @Override  // androidx.compose.animation.core.D0
    public void transitionRemoved$animation_core_release() {
        this.e = null;
        TransitionKt.getSeekableStateObserver().clear(this);
    }
}

