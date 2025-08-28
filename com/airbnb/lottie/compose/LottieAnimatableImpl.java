package com.airbnb.lottie.compose;

import U7.a;
import U7.l;
import U7.p;
import Z7.B;
import androidx.compose.animation.core.InfiniteAnimationPolicyKt;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import com.airbnb.lottie.j;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.e1;

public final class LottieAnimatableImpl implements b {
    public final D0 b;
    public final D0 c;
    public final D0 d;
    public final D0 e;
    public final D0 f;
    public final D0 g;
    public final D0 h;
    public final a2 i;
    public final D0 j;
    public final D0 k;
    public final D0 l;
    public final D0 m;
    public final a2 n;
    public final a2 o;
    public final MutatorMutex p;

    public LottieAnimatableImpl() {
        super();
        this.b = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.c = S1.mutableStateOf$default(1, null, 2, null);
        this.d = S1.mutableStateOf$default(1, null, 2, null);
        this.e = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.f = S1.mutableStateOf$default(null, null, 2, null);
        this.g = S1.mutableStateOf$default(1.0f, null, 2, null);
        this.h = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.i = N1.derivedStateOf(new a() {
            {
                LottieAnimatableImpl.this = lottieAnimatableImpl0;
                super(0);
            }

            public final Float invoke() {
                return !LottieAnimatableImpl.this.getReverseOnRepeat() || LottieAnimatableImpl.this.getIteration() % 2 != 0 ? LottieAnimatableImpl.this.getSpeed() : ((float)(-LottieAnimatableImpl.this.getSpeed()));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.j = S1.mutableStateOf$default(null, null, 2, null);
        this.k = S1.mutableStateOf$default(0.0f, null, 2, null);
        this.l = S1.mutableStateOf$default(0.0f, null, 2, null);
        this.m = S1.mutableStateOf$default(0x8000000000000000L, null, 2, null);
        this.n = N1.derivedStateOf(new a() {
            {
                LottieAnimatableImpl.this = lottieAnimatableImpl0;
                super(0);
            }

            public final Float invoke() {
                j j0 = LottieAnimatableImpl.this.getComposition();
                float f = 0.0f;
                if(j0 != null) {
                    if(LottieAnimatableImpl.this.getSpeed() < 0.0f) {
                        i i0 = LottieAnimatableImpl.this.getClipSpec();
                        return i0 == null ? 0.0f : i0.getMinProgress$lottie_compose_release(j0);
                    }
                    i i1 = LottieAnimatableImpl.this.getClipSpec();
                    if(i1 != null) {
                        return i1.getMaxProgress$lottie_compose_release(j0);
                    }
                    f = 1.0f;
                }
                return f;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.o = N1.derivedStateOf(new a() {
            {
                LottieAnimatableImpl.this = lottieAnimatableImpl0;
                super(0);
            }

            public final Boolean invoke() {
                return LottieAnimatableImpl.this.getIteration() != LottieAnimatableImpl.this.getIterations() || LottieAnimatableImpl.this.getProgress() != LottieAnimatableImpl.access$getEndProgress(LottieAnimatableImpl.this) ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.p = new MutatorMutex();
    }

    public final void a(float f) {
        this.k.setValue(f);
        if(this.getUseCompositionFrameRate()) {
            j j0 = this.getComposition();
            if(j0 != null) {
                f -= f % (1.0f / j0.getFrameRate());
            }
        }
        this.l.setValue(f);
    }

    public static final Object access$doFrame(LottieAnimatableImpl lottieAnimatableImpl0, int v, d d0) {
        lottieAnimatableImpl0.getClass();
        return v == 0x7FFFFFFF ? InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(new LottieAnimatableImpl.doFrame.2(lottieAnimatableImpl0, 0x7FFFFFFF), d0) : MonotonicFrameClockKt.withFrameNanos(new LottieAnimatableImpl.doFrame.3(lottieAnimatableImpl0, v), d0);
    }

    public static final float access$getEndProgress(LottieAnimatableImpl lottieAnimatableImpl0) {
        return ((Number)lottieAnimatableImpl0.n.getValue()).floatValue();
    }

    public static final boolean access$onFrame(LottieAnimatableImpl lottieAnimatableImpl0, int v, long v1) {
        j j0 = lottieAnimatableImpl0.getComposition();
        if(j0 != null) {
            long v2 = lottieAnimatableImpl0.getLastFrameNanos() == 0x8000000000000000L ? 0L : v1 - lottieAnimatableImpl0.getLastFrameNanos();
            lottieAnimatableImpl0.m.setValue(v1);
            i i0 = lottieAnimatableImpl0.getClipSpec();
            float f = i0 == null ? 0.0f : i0.getMinProgress$lottie_compose_release(j0);
            i i1 = lottieAnimatableImpl0.getClipSpec();
            float f1 = i1 == null ? 1.0f : i1.getMaxProgress$lottie_compose_release(j0);
            float f2 = j0.getDuration();
            a2 a20 = lottieAnimatableImpl0.i;
            float f3 = ((Number)a20.getValue()).floatValue() * (((float)(v2 / 1000000L)) / f2);
            int v3 = Float.compare(((Number)a20.getValue()).floatValue(), 0.0f);
            D0 d00 = lottieAnimatableImpl0.k;
            float f4 = v3 >= 0 ? ((Number)d00.getValue()).floatValue() + f3 - f1 : f - (((Number)d00.getValue()).floatValue() + f3);
            if(f4 < 0.0f) {
                lottieAnimatableImpl0.a(B.coerceIn(((Number)d00.getValue()).floatValue(), f, f1) + f3);
                return true;
            }
            float f5 = f1 - f;
            int v4 = (int)(f4 / f5);
            int v5 = lottieAnimatableImpl0.getIteration();
            D0 d01 = lottieAnimatableImpl0.c;
            if(v5 + (v4 + 1) > v) {
                lottieAnimatableImpl0.a(((Number)lottieAnimatableImpl0.n.getValue()).floatValue());
                d01.setValue(v);
                return false;
            }
            d01.setValue(((int)(lottieAnimatableImpl0.getIteration() + (v4 + 1))));
            float f6 = f4 - ((float)v4) * f5;
            lottieAnimatableImpl0.a((((Number)a20.getValue()).floatValue() < 0.0f ? f1 - f6 : f + f6));
        }
        return true;
    }

    public static final void access$setClipSpec(LottieAnimatableImpl lottieAnimatableImpl0, i i0) {
        lottieAnimatableImpl0.f.setValue(i0);
    }

    public static final void access$setComposition(LottieAnimatableImpl lottieAnimatableImpl0, j j0) {
        lottieAnimatableImpl0.j.setValue(j0);
    }

    public static final void access$setIteration(LottieAnimatableImpl lottieAnimatableImpl0, int v) {
        lottieAnimatableImpl0.c.setValue(v);
    }

    public static final void access$setIterations(LottieAnimatableImpl lottieAnimatableImpl0, int v) {
        lottieAnimatableImpl0.d.setValue(v);
    }

    public static final void access$setLastFrameNanos(LottieAnimatableImpl lottieAnimatableImpl0, long v) {
        lottieAnimatableImpl0.m.setValue(v);
    }

    public static final void access$setPlaying(LottieAnimatableImpl lottieAnimatableImpl0, boolean z) {
        lottieAnimatableImpl0.b.setValue(Boolean.valueOf(z));
    }

    public static final void access$setReverseOnRepeat(LottieAnimatableImpl lottieAnimatableImpl0, boolean z) {
        lottieAnimatableImpl0.e.setValue(Boolean.valueOf(z));
    }

    public static final void access$setSpeed(LottieAnimatableImpl lottieAnimatableImpl0, float f) {
        lottieAnimatableImpl0.g.setValue(f);
    }

    public static final void access$setUseCompositionFrameRate(LottieAnimatableImpl lottieAnimatableImpl0, boolean z) {
        lottieAnimatableImpl0.h.setValue(Boolean.valueOf(z));
    }

    @Override  // com.airbnb.lottie.compose.b
    public Object animate(j j0, int v, int v1, boolean z, float f, i i0, float f1, boolean z1, LottieCancellationBehavior lottieCancellationBehavior0, boolean z2, boolean z3, d d0) {
        com.airbnb.lottie.compose.LottieAnimatableImpl.animate.2 lottieAnimatableImpl$animate$20 = new l(v, v1, z, f, i0, j0, f1, z3, z1, lottieCancellationBehavior0, null) {
            final LottieCancellationBehavior $cancellationBehavior;
            final i $clipSpec;
            final j $composition;
            final boolean $continueFromPreviousAnimate;
            final float $initialProgress;
            final int $iteration;
            final int $iterations;
            final boolean $reverseOnRepeat;
            final float $speed;
            final boolean $useCompositionFrameRate;
            int label;

            {
                LottieAnimatableImpl.this = lottieAnimatableImpl0;
                this.$iteration = v;
                this.$iterations = v1;
                this.$reverseOnRepeat = z;
                this.$speed = f;
                this.$clipSpec = i0;
                this.$composition = j0;
                this.$initialProgress = f1;
                this.$useCompositionFrameRate = z1;
                this.$continueFromPreviousAnimate = z2;
                this.$cancellationBehavior = lottieCancellationBehavior0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new com.airbnb.lottie.compose.LottieAnimatableImpl.animate.2(LottieAnimatableImpl.this, this.$iteration, this.$iterations, this.$reverseOnRepeat, this.$speed, this.$clipSpec, this.$composition, this.$initialProgress, this.$useCompositionFrameRate, this.$continueFromPreviousAnimate, this.$cancellationBehavior, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((com.airbnb.lottie.compose.LottieAnimatableImpl.animate.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                e1 e10;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        LottieAnimatableImpl.access$setIteration(LottieAnimatableImpl.this, this.$iteration);
                        LottieAnimatableImpl.access$setIterations(LottieAnimatableImpl.this, this.$iterations);
                        LottieAnimatableImpl.access$setReverseOnRepeat(LottieAnimatableImpl.this, this.$reverseOnRepeat);
                        LottieAnimatableImpl.access$setSpeed(LottieAnimatableImpl.this, this.$speed);
                        LottieAnimatableImpl.access$setClipSpec(LottieAnimatableImpl.this, this.$clipSpec);
                        LottieAnimatableImpl.access$setComposition(LottieAnimatableImpl.this, this.$composition);
                        LottieAnimatableImpl.this.a(this.$initialProgress);
                        LottieAnimatableImpl.access$setUseCompositionFrameRate(LottieAnimatableImpl.this, this.$useCompositionFrameRate);
                        if(!this.$continueFromPreviousAnimate) {
                            LottieAnimatableImpl.access$setLastFrameNanos(LottieAnimatableImpl.this, 0x8000000000000000L);
                        }
                        if(this.$composition == null) {
                            LottieAnimatableImpl.access$setPlaying(LottieAnimatableImpl.this, false);
                            return L.INSTANCE;
                        }
                        if(Float.isInfinite(this.$speed)) {
                            float f = LottieAnimatableImpl.access$getEndProgress(LottieAnimatableImpl.this);
                            LottieAnimatableImpl.this.a(f);
                            LottieAnimatableImpl.access$setPlaying(LottieAnimatableImpl.this, false);
                            LottieAnimatableImpl.access$setIteration(LottieAnimatableImpl.this, this.$iterations);
                            return L.INSTANCE;
                        }
                        LottieAnimatableImpl.access$setPlaying(LottieAnimatableImpl.this, true);
                        try {
                            switch(com.airbnb.lottie.compose.d.$EnumSwitchMapping$0[this.$cancellationBehavior.ordinal()]) {
                                case 1: {
                                    e10 = e1.INSTANCE;
                                    break;
                                }
                                case 2: {
                                    e10 = EmptyCoroutineContext.INSTANCE;
                                    break;
                                }
                                default: {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            N0 n00 = Q0.getJob(this.getContext());
                            com.airbnb.lottie.compose.LottieAnimatableImpl.animate.2.1 lottieAnimatableImpl$animate$2$10 = new p(n00, this.$iterations, this.$iteration, LottieAnimatableImpl.this, null) {
                                final LottieCancellationBehavior $cancellationBehavior;
                                final int $iteration;
                                final int $iterations;
                                final N0 $parentJob;
                                int label;

                                {
                                    this.$cancellationBehavior = lottieCancellationBehavior0;
                                    this.$parentJob = n00;
                                    this.$iterations = v;
                                    this.$iteration = v1;
                                    LottieAnimatableImpl.this = lottieAnimatableImpl0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new com.airbnb.lottie.compose.LottieAnimatableImpl.animate.2.1(this.$cancellationBehavior, this.$parentJob, this.$iterations, this.$iteration, LottieAnimatableImpl.this, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((com.airbnb.lottie.compose.LottieAnimatableImpl.animate.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    int v;
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            goto label_8;
                                        }
                                        case 1: {
                                            r.throwOnFailure(object0);
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    do {
                                        if(!((Boolean)object0).booleanValue()) {
                                            return L.INSTANCE;
                                        }
                                    label_8:
                                        if(c.$EnumSwitchMapping$0[this.$cancellationBehavior.ordinal()] != 1) {
                                            v = this.$iterations;
                                        }
                                        else if(this.$parentJob.isActive()) {
                                            v = this.$iterations;
                                        }
                                        else {
                                            v = this.$iteration;
                                        }
                                        this.label = 1;
                                        object0 = LottieAnimatableImpl.access$doFrame(LottieAnimatableImpl.this, v, this);
                                    }
                                    while(object0 != object1);
                                    return object1;
                                }
                            };
                            this.label = 1;
                            if(kotlinx.coroutines.j.withContext(e10, lottieAnimatableImpl$animate$2$10, this) == object1) {
                                return object1;
                            label_34:
                                r.throwOnFailure(object0);
                            }
                            Q0.ensureActive(this.getContext());
                            goto label_40;
                        }
                        catch(Throwable throwable0) {
                        }
                        break;
                    }
                    case 1: {
                        goto label_34;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                LottieAnimatableImpl.access$setPlaying(LottieAnimatableImpl.this, false);
                throw throwable0;
            label_40:
                LottieAnimatableImpl.access$setPlaying(LottieAnimatableImpl.this, false);
                return L.INSTANCE;
            }
        };
        Object object0 = MutatorMutex.mutate$default(this.p, null, lottieAnimatableImpl$animate$20, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // com.airbnb.lottie.compose.b
    public i getClipSpec() {
        return (i)this.f.getValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public j getComposition() {
        return (j)this.j.getValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public int getIteration() {
        return ((Number)this.c.getValue()).intValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public int getIterations() {
        return ((Number)this.d.getValue()).intValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public long getLastFrameNanos() {
        return ((Number)this.m.getValue()).longValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public float getProgress() {
        return ((Number)this.l.getValue()).floatValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public boolean getReverseOnRepeat() {
        return ((Boolean)this.e.getValue()).booleanValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public float getSpeed() {
        return ((Number)this.g.getValue()).floatValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public boolean getUseCompositionFrameRate() {
        return ((Boolean)this.h.getValue()).booleanValue();
    }

    public Float getValue() {
        return this.getProgress();
    }

    @Override  // com.airbnb.lottie.compose.b
    public Object getValue() {
        return this.getValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public boolean isAtEnd() {
        return ((Boolean)this.o.getValue()).booleanValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public boolean isPlaying() {
        return ((Boolean)this.b.getValue()).booleanValue();
    }

    @Override  // com.airbnb.lottie.compose.b
    public Object snapTo(j j0, float f, int v, boolean z, d d0) {
        com.airbnb.lottie.compose.LottieAnimatableImpl.snapTo.2 lottieAnimatableImpl$snapTo$20 = new l(j0, f, v, z, null) {
            final j $composition;
            final int $iteration;
            final float $progress;
            final boolean $resetLastFrameNanos;
            int label;

            {
                LottieAnimatableImpl.this = lottieAnimatableImpl0;
                this.$composition = j0;
                this.$progress = f;
                this.$iteration = v;
                this.$resetLastFrameNanos = z;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new com.airbnb.lottie.compose.LottieAnimatableImpl.snapTo.2(LottieAnimatableImpl.this, this.$composition, this.$progress, this.$iteration, this.$resetLastFrameNanos, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((com.airbnb.lottie.compose.LottieAnimatableImpl.snapTo.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                LottieAnimatableImpl.access$setComposition(LottieAnimatableImpl.this, this.$composition);
                LottieAnimatableImpl.this.a(this.$progress);
                LottieAnimatableImpl.access$setIteration(LottieAnimatableImpl.this, this.$iteration);
                LottieAnimatableImpl.access$setPlaying(LottieAnimatableImpl.this, false);
                if(this.$resetLastFrameNanos) {
                    LottieAnimatableImpl.access$setLastFrameNanos(LottieAnimatableImpl.this, 0x8000000000000000L);
                }
                return L.INSTANCE;
            }
        };
        Object object0 = MutatorMutex.mutate$default(this.p, null, lottieAnimatableImpl$snapTo$20, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

