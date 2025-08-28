package androidx.compose.animation.core;

import O7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.MonotonicFrameClockKt;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.u;
import kotlin.r;

public abstract class SuspendAnimationKt {
    // 去混淆评级： 低(20)
    public static final Object a(b b0, l l0, d d0) {
        return b0.isInfinite() ? InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(l0, d0) : MonotonicFrameClockKt.withFrameNanos(new SuspendAnimationKt.callWithFrameNanos.2(l0), d0);
    }

    public static final Object access$callWithFrameNanos(b b0, l l0, d d0) {
        return SuspendAnimationKt.a(b0, l0, d0);
    }

    public static final Object animate(float f, float f1, float f2, e e0, p p0, d d0) {
        Float float0 = a.boxFloat(f);
        Float float1 = a.boxFloat(f1);
        Float float2 = a.boxFloat(f2);
        Object object0 = SuspendAnimationKt.animate(H0.getVectorConverter(u.INSTANCE), float0, float1, float2, e0, p0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object animate(F0 f00, Object object0, Object object1, Object object2, e e0, p p0, d d0) {
        m m0;
        if(object2 == null) {
            m0 = n.newInstance(((m)((G0)f00).getConvertToVector().invoke(object0)));
        }
        else {
            m0 = (m)((G0)f00).getConvertToVector().invoke(object2);
            if(m0 == null) {
                m0 = n.newInstance(((m)((G0)f00).getConvertToVector().invoke(object0)));
            }
        }
        r0 r00 = new r0(e0, f00, object0, object1, m0);
        Object object3 = SuspendAnimationKt.animate$default(new g(f00, object0, m0, 0L, 0L, false, 56, null), r00, 0L, new l(p0, f00) {
            final p $block;
            final F0 $typeConverter;

            {
                this.$block = p0;
                this.$typeConverter = f00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.animation.core.d)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.d d0) {
                Object object0 = d0.getValue();
                Object object1 = ((G0)this.$typeConverter).getConvertFromVector().invoke(d0.getVelocityVector());
                this.$block.invoke(object0, object1);
            }
        }, d0, 2, null);
        return object3 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object3 : L.INSTANCE;
    }

    public static final Object animate(g g0, b b0, long v, l l0, d d0) {
        b b2;
        l l2;
        Ref.ObjectRef ref$ObjectRef1;
        g g2;
        l l1;
        androidx.compose.animation.core.SuspendAnimationKt.animate.4 suspendAnimationKt$animate$40;
        g g1 = g0;
        b b1 = b0;
        if(d0 instanceof androidx.compose.animation.core.SuspendAnimationKt.animate.4) {
            suspendAnimationKt$animate$40 = (androidx.compose.animation.core.SuspendAnimationKt.animate.4)d0;
            int v1 = suspendAnimationKt$animate$40.label;
            if((v1 & 0x80000000) == 0) {
                suspendAnimationKt$animate$40 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SuspendAnimationKt.animate(null, null, 0L, null, this);
                    }
                };
            }
            else {
                suspendAnimationKt$animate$40.label = v1 ^ 0x80000000;
            }
        }
        else {
            suspendAnimationKt$animate$40 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SuspendAnimationKt.animate(null, null, 0L, null, this);
                }
            };
        }
        Object object0 = suspendAnimationKt$animate$40.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(suspendAnimationKt$animate$40.label) {
            case 0: {
                r.throwOnFailure(object0);
                Object object2 = b1.getValueFromNanos(0L);
                m m0 = b1.getVelocityVectorFromNanos(0L);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                try {
                    if(v == 0x8000000000000000L) {
                        androidx.compose.animation.core.SuspendAnimationKt.animate.6 suspendAnimationKt$animate$60 = new l(ref$ObjectRef0, object2, b0, m0, g0, SuspendAnimationKt.getDurationScale(suspendAnimationKt$animate$40.getContext()), l0) {
                            final b $animation;
                            final l $block;
                            final float $durationScale;
                            final Object $initialValue;
                            final m $initialVelocityVector;
                            final Ref.ObjectRef $lateInitScope;
                            final g $this_animate;

                            {
                                this.$lateInitScope = ref$ObjectRef0;
                                this.$initialValue = object0;
                                this.$animation = b0;
                                this.$initialVelocityVector = m0;
                                this.$this_animate = g0;
                                this.$durationScale = f;
                                this.$block = l0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Number)object0).longValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(long v) {
                                F0 f00 = this.$animation.getTypeConverter();
                                Object object0 = this.$animation.getTargetValue();
                                androidx.compose.animation.core.SuspendAnimationKt.animate.6.1 suspendAnimationKt$animate$6$10 = new U7.a() {
                                    final g $this_animate;

                                    {
                                        this.$this_animate = g0;
                                        super(0);
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        this.invoke();
                                        return L.INSTANCE;
                                    }

                                    public final void invoke() {
                                        this.$this_animate.setRunning$animation_core_release(false);
                                    }
                                };
                                androidx.compose.animation.core.d d0 = new androidx.compose.animation.core.d(this.$initialValue, f00, this.$initialVelocityVector, v, object0, v, true, suspendAnimationKt$animate$6$10);
                                SuspendAnimationKt.b(d0, v, this.$durationScale, this.$animation, this.$this_animate, this.$block);
                                this.$lateInitScope.element = d0;
                            }
                        };
                        suspendAnimationKt$animate$40.L$0 = g1;
                        suspendAnimationKt$animate$40.L$1 = b1;
                        l1 = l0;
                        suspendAnimationKt$animate$40.L$2 = l1;
                        suspendAnimationKt$animate$40.L$3 = ref$ObjectRef0;
                        suspendAnimationKt$animate$40.label = 1;
                        if(SuspendAnimationKt.a(b1, suspendAnimationKt$animate$60, suspendAnimationKt$animate$40) == object1) {
                            return object1;
                        }
                    }
                    else {
                        l1 = l0;
                        androidx.compose.animation.core.d d1 = new androidx.compose.animation.core.d(object2, b0.getTypeConverter(), m0, v, b0.getTargetValue(), v, true, new U7.a(g1) {
                            final g $this_animate;

                            {
                                this.$this_animate = g0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                this.$this_animate.setRunning$animation_core_release(false);
                            }
                        });
                        SuspendAnimationKt.b(d1, v, SuspendAnimationKt.getDurationScale(suspendAnimationKt$animate$40.getContext()), b0, g0, l0);
                        ref$ObjectRef0.element = d1;
                    }
                    g2 = g1;
                    ref$ObjectRef1 = ref$ObjectRef0;
                    goto label_51;
                }
                catch(CancellationException cancellationException0) {
                    ref$ObjectRef1 = ref$ObjectRef0;
                    goto label_65;
                }
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)suspendAnimationKt$animate$40.L$3;
                l2 = (l)suspendAnimationKt$animate$40.L$2;
                b2 = (b)suspendAnimationKt$animate$40.L$1;
                g2 = (g)suspendAnimationKt$animate$40.L$0;
                goto label_48;
            }
            case 2: {
                ref$ObjectRef1 = (Ref.ObjectRef)suspendAnimationKt$animate$40.L$3;
                l2 = (l)suspendAnimationKt$animate$40.L$2;
                b2 = (b)suspendAnimationKt$animate$40.L$1;
                g2 = (g)suspendAnimationKt$animate$40.L$0;
                try {
                label_48:
                    r.throwOnFailure(object0);
                    l1 = l2;
                    b1 = b2;
                    do {
                    label_51:
                        Object object3 = ref$ObjectRef1.element;
                        A.checkNotNull(object3);
                        if(!((androidx.compose.animation.core.d)object3).isRunning()) {
                            return L.INSTANCE;
                        }
                        androidx.compose.animation.core.SuspendAnimationKt.animate.9 suspendAnimationKt$animate$90 = new l(ref$ObjectRef1, SuspendAnimationKt.getDurationScale(suspendAnimationKt$animate$40.getContext()), b1, g2, l1) {
                            final b $animation;
                            final l $block;
                            final float $durationScale;
                            final Ref.ObjectRef $lateInitScope;
                            final g $this_animate;

                            {
                                this.$lateInitScope = ref$ObjectRef0;
                                this.$durationScale = f;
                                this.$animation = b0;
                                this.$this_animate = g0;
                                this.$block = l0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Number)object0).longValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(long v) {
                                Object object0 = this.$lateInitScope.element;
                                A.checkNotNull(object0);
                                SuspendAnimationKt.b(((androidx.compose.animation.core.d)object0), v, this.$durationScale, this.$animation, this.$this_animate, this.$block);
                            }
                        };
                        suspendAnimationKt$animate$40.L$0 = g2;
                        suspendAnimationKt$animate$40.L$1 = b1;
                        suspendAnimationKt$animate$40.L$2 = l1;
                        suspendAnimationKt$animate$40.L$3 = ref$ObjectRef1;
                        suspendAnimationKt$animate$40.label = 2;
                    }
                    while(SuspendAnimationKt.a(b1, suspendAnimationKt$animate$90, suspendAnimationKt$animate$40) != object1);
                    return object1;
                }
                catch(CancellationException cancellationException0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        g1 = g2;
    label_65:
        androidx.compose.animation.core.d d2 = (androidx.compose.animation.core.d)ref$ObjectRef1.element;
        if(d2 != null) {
            d2.setRunning$animation_core_release(false);
        }
        androidx.compose.animation.core.d d3 = (androidx.compose.animation.core.d)ref$ObjectRef1.element;
        if(d3 != null && d3.getLastFrameTimeNanos() == g1.getLastFrameTimeNanos()) {
            g1.setRunning$animation_core_release(false);
        }
        throw cancellationException0;
    }

    public static Object animate$default(float f, float f1, float f2, e e0, p p0, d d0, int v, Object object0) {
        if((v & 8) != 0) {
            e0 = f.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return SuspendAnimationKt.animate(f, f1, ((v & 4) == 0 ? f2 : 0.0f), e0, p0, d0);
    }

    public static Object animate$default(F0 f00, Object object0, Object object1, Object object2, e e0, p p0, d d0, int v, Object object3) {
        Object object4 = (v & 8) == 0 ? object2 : null;
        return (v & 16) == 0 ? SuspendAnimationKt.animate(f00, object0, object1, object4, e0, p0, d0) : SuspendAnimationKt.animate(f00, object0, object1, object4, f.spring$default(0.0f, 0.0f, null, 7, null), p0, d0);
    }

    public static Object animate$default(g g0, b b0, long v, l l0, d d0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0x8000000000000000L;
        }
        if((v1 & 4) != 0) {
            l0 = androidx.compose.animation.core.SuspendAnimationKt.animate.5.INSTANCE;
        }
        return SuspendAnimationKt.animate(g0, b0, v, l0, d0);

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/animation/core/m;", "V", "Landroidx/compose/animation/core/d;", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/d;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.core.SuspendAnimationKt.animate.5 extends Lambda implements l {
            public static final androidx.compose.animation.core.SuspendAnimationKt.animate.5 INSTANCE;

            static {
                androidx.compose.animation.core.SuspendAnimationKt.animate.5.INSTANCE = new androidx.compose.animation.core.SuspendAnimationKt.animate.5();
            }

            public androidx.compose.animation.core.SuspendAnimationKt.animate.5() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.animation.core.d)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.d d0) {
            }
        }

    }

    public static final Object animateDecay(float f, float f1, J j0, p p0, d d0) {
        y y0 = AnimationKt.DecayAnimation(j0, f, f1);
        Object object0 = SuspendAnimationKt.animate$default(h.AnimationState$default(f, f1, 0L, 0L, false, 28, null), y0, 0L, new l(p0) {
            final p $block;

            {
                this.$block = p0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.animation.core.d)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.d d0) {
                Object object0 = d0.getValue();
                Float float0 = ((i)d0.getVelocityVector()).getValue();
                this.$block.invoke(object0, float0);
            }
        }, d0, 2, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object animateDecay(g g0, z z0, boolean z1, l l0, d d0) {
        Object object0 = SuspendAnimationKt.animate(g0, new y(z0, g0.getTypeConverter(), g0.getValue(), g0.getVelocityVector()), (z1 ? g0.getLastFrameTimeNanos() : 0x8000000000000000L), l0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object animateDecay$default(g g0, z z0, boolean z1, l l0, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            z1 = false;
        }
        if((v & 4) != 0) {
            l0 = androidx.compose.animation.core.SuspendAnimationKt.animateDecay.4.INSTANCE;
        }
        return SuspendAnimationKt.animateDecay(g0, z0, z1, l0, d0);

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/animation/core/m;", "V", "Landroidx/compose/animation/core/d;", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/d;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.core.SuspendAnimationKt.animateDecay.4 extends Lambda implements l {
            public static final androidx.compose.animation.core.SuspendAnimationKt.animateDecay.4 INSTANCE;

            static {
                androidx.compose.animation.core.SuspendAnimationKt.animateDecay.4.INSTANCE = new androidx.compose.animation.core.SuspendAnimationKt.animateDecay.4();
            }

            public androidx.compose.animation.core.SuspendAnimationKt.animateDecay.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.animation.core.d)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.d d0) {
            }
        }

    }

    public static final Object animateTo(g g0, Object object0, e e0, boolean z, l l0, d d0) {
        Object object1 = SuspendAnimationKt.animate(g0, new r0(e0, g0.getTypeConverter(), g0.getValue(), object0, g0.getVelocityVector()), (z ? g0.getLastFrameTimeNanos() : 0x8000000000000000L), l0, d0);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public static Object animateTo$default(g g0, Object object0, e e0, boolean z, l l0, d d0, int v, Object object1) {
        if((v & 2) != 0) {
            e0 = f.spring$default(0.0f, 0.0f, null, 7, null);
        }
        if((v & 4) != 0) {
            z = false;
        }
        if((v & 8) != 0) {
            l0 = androidx.compose.animation.core.SuspendAnimationKt.animateTo.2.INSTANCE;
        }
        return SuspendAnimationKt.animateTo(g0, object0, e0, z, l0, d0);

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/animation/core/m;", "V", "Landroidx/compose/animation/core/d;", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/d;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.core.SuspendAnimationKt.animateTo.2 extends Lambda implements l {
            public static final androidx.compose.animation.core.SuspendAnimationKt.animateTo.2 INSTANCE;

            static {
                androidx.compose.animation.core.SuspendAnimationKt.animateTo.2.INSTANCE = new androidx.compose.animation.core.SuspendAnimationKt.animateTo.2();
            }

            public androidx.compose.animation.core.SuspendAnimationKt.animateTo.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.animation.core.d)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.d d0) {
            }
        }

    }

    public static final void b(androidx.compose.animation.core.d d0, long v, float f, b b0, g g0, l l0) {
        long v1 = f == 0.0f ? b0.getDurationNanos() : ((long)(((float)(v - d0.getStartTimeNanos())) / f));
        d0.setLastFrameTimeNanos$animation_core_release(v);
        d0.setValue$animation_core_release(b0.getValueFromNanos(v1));
        d0.setVelocityVector$animation_core_release(b0.getVelocityVectorFromNanos(v1));
        if(b0.isFinishedFromNanos(v1)) {
            d0.setFinishedTimeNanos$animation_core_release(d0.getLastFrameTimeNanos());
            d0.setRunning$animation_core_release(false);
        }
        SuspendAnimationKt.updateState(d0, g0);
        l0.invoke(d0);
    }

    public static final float getDurationScale(kotlin.coroutines.m m0) {
        androidx.compose.ui.A a0 = (androidx.compose.ui.A)m0.get(androidx.compose.ui.A.Key);
        float f = a0 == null ? 1.0f : a0.getScaleFactor();
        if(f < 0.0f) {
            d0.throwIllegalStateException("negative scale factor");
        }
        return f;
    }

    public static final void updateState(androidx.compose.animation.core.d d0, g g0) {
        g0.setValue$animation_core_release(d0.getValue());
        n.copyFrom(g0.getVelocityVector(), d0.getVelocityVector());
        g0.setFinishedTimeNanos$animation_core_release(d0.getFinishedTimeNanos());
        g0.setLastFrameTimeNanos$animation_core_release(d0.getLastFrameTimeNanos());
        g0.setRunning$animation_core_release(d0.isRunning());
    }
}

