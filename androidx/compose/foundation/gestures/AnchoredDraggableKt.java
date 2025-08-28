package androidx.compose.foundation.gestures;

import U7.l;
import U7.p;
import androidx.collection.X;
import androidx.collection.p0;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.g;
import androidx.compose.animation.core.h;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.l0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;
import kotlinx.coroutines.W;

public abstract class AnchoredDraggableKt {
    public static final l a;

    static {
        AnchoredDraggableKt.a = AnchoredDraggableKt.AlwaysDrag.1.INSTANCE;
    }

    public static final A DraggableAnchors(l l0) {
        B b0 = new B();
        l0.invoke(b0);
        return new F(b0.getAnchors$foundation_release());
    }

    public static final Object access$animateTo(AnchoredDraggableState anchoredDraggableState0, float f, a a0, A a1, Object object0, d d0) {
        float f1 = ((F)a1).positionOf(object0);
        Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
        ref$FloatRef0.element = Float.isNaN(anchoredDraggableState0.getOffset()) ? 0.0f : anchoredDraggableState0.getOffset();
        if(!Float.isNaN(f1)) {
            float f2 = ref$FloatRef0.element;
            if(f2 != f1) {
                Object object1 = SuspendAnimationKt.animate(f2, f1, f, anchoredDraggableState0.getSnapAnimationSpec(), new AnchoredDraggableKt.animateTo.2.2(a0, ref$FloatRef0), d0);
                if(object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    return object1;
                }
            }
        }
        return L.INSTANCE;
    }

    public static final float access$coerceToTarget(float f, float f1) {
        if(f1 != 0.0f) {
            return f1 > 0.0f ? Z7.B.coerceAtMost(f, f1) : Z7.B.coerceAtLeast(f, f1);
        }
        return 0.0f;
    }

    public static final F access$emptyDraggableAnchors() {
        return new F(new X(0, 1, null));
    }

    public static final float access$maxValueOrNaN(p0 p00) {
        if(p00.getSize() == 1) {
            return NaNf;
        }
        float[] arr_f = p00.values;
        long[] arr_v = p00.metadata;
        int v = arr_v.length - 2;
        float f = -Infinityf;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            float f1 = arr_f[(v1 << 3) + v4];
                            if(f1 >= f) {
                                f = f1;
                            }
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_21;
                    }
                    break;
                }
            label_21:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
        return f;
    }

    public static final float access$minValueOrNaN(p0 p00) {
        if(p00.getSize() == 1) {
            return NaNf;
        }
        float[] arr_f = p00.values;
        long[] arr_v = p00.metadata;
        int v = arr_v.length - 2;
        float f = Infinityf;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            float f1 = arr_f[(v1 << 3) + v4];
                            if(f1 <= f) {
                                f = f1;
                            }
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_21;
                    }
                    break;
                }
            label_21:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
        return f;
    }

    public static final Object access$restartable(U7.a a0, p p0, d d0) {
        AnchoredDraggableKt.restartable.1 anchoredDraggableKt$restartable$10;
        if(d0 instanceof AnchoredDraggableKt.restartable.1) {
            anchoredDraggableKt$restartable$10 = (AnchoredDraggableKt.restartable.1)d0;
            int v = anchoredDraggableKt$restartable$10.label;
            if((v & 0x80000000) == 0) {
                anchoredDraggableKt$restartable$10 = new AnchoredDraggableKt.restartable.1(d0);
            }
            else {
                anchoredDraggableKt$restartable$10.label = v ^ 0x80000000;
            }
        }
        else {
            anchoredDraggableKt$restartable$10 = new AnchoredDraggableKt.restartable.1(d0);
        }
        Object object0 = anchoredDraggableKt$restartable$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(anchoredDraggableKt$restartable$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    AnchoredDraggableKt.restartable.2 anchoredDraggableKt$restartable$20 = new AnchoredDraggableKt.restartable.2(a0, p0, null);
                    anchoredDraggableKt$restartable$10.label = 1;
                    return W.coroutineScope(anchoredDraggableKt$restartable$20, anchoredDraggableKt$restartable$10) != object1 ? L.INSTANCE : object1;
                }
                catch(AnchoredDragFinishedSignal unused_ex) {
                    return L.INSTANCE;
                }
            }
            case 1: {
                try {
                    r.throwOnFailure(object0);
                }
                catch(AnchoredDragFinishedSignal unused_ex) {
                }
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final w anchoredDraggable(w w0, AnchoredDraggableState anchoredDraggableState0, Orientation orientation0, boolean z, o o0, l0 l00, boolean z1) {
        return w0.then(new AnchoredDraggableElement(anchoredDraggableState0, orientation0, z, null, o0, z1, l00));
    }

    public static final w anchoredDraggable(w w0, AnchoredDraggableState anchoredDraggableState0, boolean z, Orientation orientation0, boolean z1, o o0, l0 l00, boolean z2) {
        return w0.then(new AnchoredDraggableElement(anchoredDraggableState0, orientation0, z1, Boolean.valueOf(z), o0, z2, l00));
    }

    public static w anchoredDraggable$default(w w0, AnchoredDraggableState anchoredDraggableState0, Orientation orientation0, boolean z, o o0, l0 l00, boolean z1, int v, Object object0) {
        if((v & 4) != 0) {
            z = true;
        }
        if((v & 0x20) != 0) {
            z1 = anchoredDraggableState0.isAnimationRunning();
        }
        return AnchoredDraggableKt.anchoredDraggable(w0, anchoredDraggableState0, orientation0, z, ((v & 8) == 0 ? o0 : null), ((v & 16) == 0 ? l00 : null), z1);
    }

    public static w anchoredDraggable$default(w w0, AnchoredDraggableState anchoredDraggableState0, boolean z, Orientation orientation0, boolean z1, o o0, l0 l00, boolean z2, int v, Object object0) {
        boolean z3 = (v & 8) == 0 ? z1 : true;
        o o1 = (v & 16) == 0 ? o0 : null;
        l0 l01 = (v & 0x20) == 0 ? l00 : null;
        return (v & 0x40) == 0 ? AnchoredDraggableKt.anchoredDraggable(w0, anchoredDraggableState0, z, orientation0, z3, o1, l01, z2) : AnchoredDraggableKt.anchoredDraggable(w0, anchoredDraggableState0, z, orientation0, z3, o1, l01, anchoredDraggableState0.isAnimationRunning());
    }

    public static final Object animateTo(AnchoredDraggableState anchoredDraggableState0, Object object0, d d0) {
        Object object1 = AnchoredDraggableState.anchoredDrag$default(anchoredDraggableState0, object0, null, new U7.r(anchoredDraggableState0, null) {
            final AnchoredDraggableState $this_animateTo;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$this_animateTo = anchoredDraggableState0;
                super(4, d0);
            }

            public final Object invoke(a a0, A a1, Object object0, d d0) {
                androidx.compose.foundation.gestures.AnchoredDraggableKt.animateTo.4 anchoredDraggableKt$animateTo$40 = new androidx.compose.foundation.gestures.AnchoredDraggableKt.animateTo.4(this.$this_animateTo, d0);
                anchoredDraggableKt$animateTo$40.L$0 = a0;
                anchoredDraggableKt$animateTo$40.L$1 = a1;
                anchoredDraggableKt$animateTo$40.L$2 = object0;
                return anchoredDraggableKt$animateTo$40.invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((a)object0), ((A)object1), object2, ((d)object3));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        a a0 = (a)this.L$0;
                        A a1 = (A)this.L$1;
                        Object object2 = this.L$2;
                        float f = this.$this_animateTo.getLastVelocity();
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return AnchoredDraggableKt.access$animateTo(this.$this_animateTo, f, a0, a1, object2, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0, 2, null);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public static final Object animateToWithDecay(AnchoredDraggableState anchoredDraggableState0, Object object0, float f, d d0) {
        androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay.1 anchoredDraggableKt$animateToWithDecay$10;
        if(d0 instanceof androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay.1) {
            anchoredDraggableKt$animateToWithDecay$10 = (androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay.1)d0;
            int v = anchoredDraggableKt$animateToWithDecay$10.label;
            if((v & 0x80000000) == 0) {
                anchoredDraggableKt$animateToWithDecay$10 = new ContinuationImpl(d0) {
                    float F$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AnchoredDraggableKt.animateToWithDecay(null, null, 0.0f, this);
                    }
                };
            }
            else {
                anchoredDraggableKt$animateToWithDecay$10.label = v ^ 0x80000000;
            }
        }
        else {
            anchoredDraggableKt$animateToWithDecay$10 = new ContinuationImpl(d0) {
                float F$0;
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AnchoredDraggableKt.animateToWithDecay(null, null, 0.0f, this);
                }
            };
        }
        Object object1 = anchoredDraggableKt$animateToWithDecay$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(anchoredDraggableKt$animateToWithDecay$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                ref$FloatRef0.element = f;
                androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay.2 anchoredDraggableKt$animateToWithDecay$20 = new U7.r(anchoredDraggableState0, f, ref$FloatRef0, null) {
                    final Ref.FloatRef $remainingVelocity;
                    final AnchoredDraggableState $this_animateToWithDecay;
                    final float $velocity;
                    private Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;

                    {
                        this.$this_animateToWithDecay = anchoredDraggableState0;
                        this.$velocity = f;
                        this.$remainingVelocity = ref$FloatRef0;
                        super(4, d0);
                    }

                    public final Object invoke(a a0, A a1, Object object0, d d0) {
                        androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay.2 anchoredDraggableKt$animateToWithDecay$20 = new androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay.2(this.$this_animateToWithDecay, this.$velocity, this.$remainingVelocity, d0);
                        anchoredDraggableKt$animateToWithDecay$20.L$0 = a0;
                        anchoredDraggableKt$animateToWithDecay$20.L$1 = a1;
                        anchoredDraggableKt$animateToWithDecay$20.L$2 = object0;
                        return anchoredDraggableKt$animateToWithDecay$20.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.r
                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                        return this.invoke(((a)object0), ((A)object1), object2, ((d)object3));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                a a0 = (a)this.L$0;
                                Object object2 = this.L$2;
                                F f0 = (F)(((A)this.L$1));
                                float f1 = f0.positionOf(object2);
                                if(Float.isNaN(f1)) {
                                    return L.INSTANCE;
                                }
                                Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                                float f2 = Float.isNaN(this.$this_animateToWithDecay.getOffset()) ? 0.0f : this.$this_animateToWithDecay.getOffset();
                                ref$FloatRef0.element = f2;
                                if(f2 == f1) {
                                    return L.INSTANCE;
                                }
                                float f3 = this.$velocity;
                                if(Float.compare((f1 - f2) * f3, 0.0f) < 0 || f3 == 0.0f) {
                                    goto label_35;
                                }
                                float f4 = androidx.compose.animation.core.B.calculateTargetValue(this.$this_animateToWithDecay.getDecayAnimationSpec(), ref$FloatRef0.element, this.$velocity);
                                float f5 = this.$velocity;
                                if(f5 <= 0.0f) {
                                    if(f4 <= f1) {
                                    label_23:
                                        g g0 = h.AnimationState$default(ref$FloatRef0.element, f5, 0L, 0L, false, 28, null);
                                        androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay.2.3 anchoredDraggableKt$animateToWithDecay$2$30 = new l(a0, this.$remainingVelocity, ref$FloatRef0) {
                                            final a $$this$anchoredDrag;
                                            final Ref.FloatRef $prev;
                                            final Ref.FloatRef $remainingVelocity;
                                            final float $targetOffset;

                                            {
                                                this.$targetOffset = f;
                                                this.$$this$anchoredDrag = a0;
                                                this.$remainingVelocity = ref$FloatRef0;
                                                this.$prev = ref$FloatRef1;
                                                super(1);
                                            }

                                            @Override  // U7.l
                                            public Object invoke(Object object0) {
                                                this.invoke(((androidx.compose.animation.core.d)object0));
                                                return L.INSTANCE;
                                            }

                                            public final void invoke(androidx.compose.animation.core.d d0) {
                                                if(Math.abs(((Number)d0.getValue()).floatValue()) >= Math.abs(this.$targetOffset)) {
                                                    float f = AnchoredDraggableKt.access$coerceToTarget(((Number)d0.getValue()).floatValue(), this.$targetOffset);
                                                    float f1 = ((Number)d0.getVelocity()).floatValue();
                                                    ((b)this.$$this$anchoredDrag).dragTo(f, f1);
                                                    this.$remainingVelocity.element = Float.isNaN(((Number)d0.getVelocity()).floatValue()) ? 0.0f : ((Number)d0.getVelocity()).floatValue();
                                                    this.$prev.element = f;
                                                    d0.cancelAnimation();
                                                    return;
                                                }
                                                float f2 = ((Number)d0.getValue()).floatValue();
                                                float f3 = ((Number)d0.getVelocity()).floatValue();
                                                ((b)this.$$this$anchoredDrag).dragTo(f2, f3);
                                                this.$remainingVelocity.element = ((Number)d0.getVelocity()).floatValue();
                                                this.$prev.element = ((Number)d0.getValue()).floatValue();
                                            }
                                        };
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.label = 2;
                                        return SuspendAnimationKt.animateDecay$default(g0, this.$this_animateToWithDecay.getDecayAnimationSpec(), false, anchoredDraggableKt$animateToWithDecay$2$30, this, 2, null) != object1 ? L.INSTANCE : object1;
                                    }
                                }
                                else if(f4 >= f1) {
                                    goto label_23;
                                }
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 3;
                                if(AnchoredDraggableKt.access$animateTo(this.$this_animateToWithDecay, f5, a0, f0, object2, this) == object1) {
                                    return object1;
                                label_35:
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.label = 1;
                                    if(AnchoredDraggableKt.access$animateTo(this.$this_animateToWithDecay, f3, a0, f0, object2, this) == object1) {
                                        return object1;
                                    }
                                    this.$remainingVelocity.element = 0.0f;
                                    return L.INSTANCE;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                this.$remainingVelocity.element = 0.0f;
                                return L.INSTANCE;
                            }
                            case 2: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            case 3: {
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        this.$remainingVelocity.element = 0.0f;
                        return L.INSTANCE;
                    }
                };
                anchoredDraggableKt$animateToWithDecay$10.L$0 = ref$FloatRef0;
                anchoredDraggableKt$animateToWithDecay$10.F$0 = f;
                anchoredDraggableKt$animateToWithDecay$10.label = 1;
                return AnchoredDraggableState.anchoredDrag$default(anchoredDraggableState0, object0, null, anchoredDraggableKt$animateToWithDecay$20, anchoredDraggableKt$animateToWithDecay$10, 2, null) == object2 ? object2 : O7.a.boxFloat(f - ref$FloatRef0.element);
            }
            case 1: {
                f = anchoredDraggableKt$animateToWithDecay$10.F$0;
                Ref.FloatRef ref$FloatRef1 = (Ref.FloatRef)anchoredDraggableKt$animateToWithDecay$10.L$0;
                r.throwOnFailure(object1);
                return O7.a.boxFloat(f - ref$FloatRef1.element);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object snapTo(AnchoredDraggableState anchoredDraggableState0, Object object0, d d0) {
        Object object1 = AnchoredDraggableState.anchoredDrag$default(anchoredDraggableState0, object0, null, new U7.r(null) {
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                super(4, d0);
            }

            public final Object invoke(a a0, A a1, Object object0, d d0) {
                androidx.compose.foundation.gestures.AnchoredDraggableKt.snapTo.2 anchoredDraggableKt$snapTo$20 = new androidx.compose.foundation.gestures.AnchoredDraggableKt.snapTo.2(d0);
                anchoredDraggableKt$snapTo$20.L$0 = a0;
                anchoredDraggableKt$snapTo$20.L$1 = a1;
                anchoredDraggableKt$snapTo$20.L$2 = object0;
                return anchoredDraggableKt$snapTo$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((a)object0), ((A)object1), object2, ((d)object3));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                a a0 = (a)this.L$0;
                float f = ((F)(((A)this.L$1))).positionOf(this.L$2);
                if(!Float.isNaN(f)) {
                    a.dragTo$default(a0, f, 0.0f, 2, null);
                }
                return L.INSTANCE;
            }
        }, d0, 2, null);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }
}

