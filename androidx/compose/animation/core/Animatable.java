package androidx.compose.animation.core;

import U7.l;
import Z7.B;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;

public final class Animatable {
    public static final int $stable = 8;
    public final F0 a;
    public final Object b;
    public final String c;
    public final g d;
    public final D0 e;
    public final D0 f;
    public Object g;
    public Object h;
    public final MutatorMutex i;
    public final l0 j;
    public final m k;
    public final m l;
    public m m;
    public m n;

    @f
    public Animatable(Object object0, F0 f00, Object object1) {
        this(object0, f00, object1, "Animatable");
    }

    public Animatable(Object object0, F0 f00, Object object1, int v, s s0) {
        if((v & 4) != 0) {
            object1 = null;
        }
        this(object0, f00, object1);
    }

    public Animatable(Object object0, F0 f00, Object object1, String s) {
        super();
        i i1;
        i i0;
        this.a = f00;
        this.b = object1;
        this.c = s;
        this.d = new g(f00, object0, null, 0L, 0L, false, 60, null);
        this.e = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.f = S1.mutableStateOf$default(object0, null, 2, null);
        this.i = new MutatorMutex();
        this.j = new l0(0.0f, 0.0f, object1, 3, null);
        m m0 = this.getVelocityVector();
        if(m0 instanceof i) {
            i0 = a.access$getNegativeInfinityBounds1D$p();
        }
        else if(m0 instanceof j) {
            i0 = a.access$getNegativeInfinityBounds2D$p();
        }
        else if(m0 instanceof k) {
            i0 = a.access$getNegativeInfinityBounds3D$p();
        }
        else {
            i0 = a.access$getNegativeInfinityBounds4D$p();
        }
        A.checkNotNull(i0, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.k = i0;
        m m1 = this.getVelocityVector();
        if(m1 instanceof i) {
            i1 = a.access$getPositiveInfinityBounds1D$p();
        }
        else if(m1 instanceof j) {
            i1 = a.access$getPositiveInfinityBounds2D$p();
        }
        else if(m1 instanceof k) {
            i1 = a.access$getPositiveInfinityBounds3D$p();
        }
        else {
            i1 = a.access$getPositiveInfinityBounds4D$p();
        }
        A.checkNotNull(i1, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.l = i1;
        this.m = i0;
        this.n = i1;
    }

    public Animatable(Object object0, F0 f00, Object object1, String s, int v, s s1) {
        if((v & 4) != 0) {
            object1 = null;
        }
        if((v & 8) != 0) {
            s = "Animatable";
        }
        this(object0, f00, object1, s);
    }

    public final Object a(Object object0) {
        if(A.areEqual(this.m, this.k) && A.areEqual(this.n, this.l)) {
            return object0;
        }
        F0 f00 = this.a;
        m m0 = (m)((G0)f00).getConvertToVector().invoke(object0);
        int v = m0.getSize$animation_core_release();
        boolean z = false;
        for(int v1 = 0; v1 < v; ++v1) {
            if(m0.get$animation_core_release(v1) < this.m.get$animation_core_release(v1) || m0.get$animation_core_release(v1) > this.n.get$animation_core_release(v1)) {
                m0.set$animation_core_release(v1, B.coerceIn(m0.get$animation_core_release(v1), this.m.get$animation_core_release(v1), this.n.get$animation_core_release(v1)));
                z = true;
            }
        }
        return z ? ((G0)f00).getConvertFromVector().invoke(m0) : object0;
    }

    public static final void access$endAnimation(Animatable animatable0) {
        animatable0.d.getVelocityVector().reset$animation_core_release();
        animatable0.d.setLastFrameTimeNanos$animation_core_release(0x8000000000000000L);
        animatable0.e.setValue(Boolean.FALSE);
    }

    public static final Object access$runAnimation(Animatable animatable0, b b0, Object object0, l l0, d d0) {
        return animatable0.b(b0, object0, l0, d0);
    }

    public static final void access$setRunning(Animatable animatable0, boolean z) {
        animatable0.e.setValue(Boolean.valueOf(z));
    }

    public static final void access$setTargetValue(Animatable animatable0, Object object0) {
        animatable0.f.setValue(object0);
    }

    public final Object animateDecay(Object object0, z z0, l l0, d d0) {
        Object object1 = this.getValue();
        m m0 = (m)((G0)this.a).getConvertToVector().invoke(object0);
        return this.b(new y(z0, this.a, object1, m0), object0, l0, d0);
    }

    public static Object animateDecay$default(Animatable animatable0, Object object0, z z0, l l0, d d0, int v, Object object1) {
        if((v & 4) != 0) {
            l0 = null;
        }
        return animatable0.animateDecay(object0, z0, l0, d0);
    }

    public final Object animateTo(Object object0, e e0, Object object1, l l0, d d0) {
        Object object2 = this.getValue();
        return this.b(AnimationKt.TargetBasedAnimation(e0, this.a, object2, object0, object1), object1, l0, d0);
    }

    public static Object animateTo$default(Animatable animatable0, Object object0, e e0, Object object1, l l0, d d0, int v, Object object2) {
        if((v & 2) != 0) {
            e0 = animatable0.j;
        }
        if((v & 4) != 0) {
            object1 = animatable0.getVelocity();
        }
        if((v & 8) != 0) {
            l0 = null;
        }
        return animatable0.animateTo(object0, e0, object1, l0, d0);
    }

    public final a2 asState() {
        return this.d;
    }

    public final Object b(b b0, Object object0, l l0, d d0) {
        Animatable.runAnimation.2 animatable$runAnimation$20 = new Animatable.runAnimation.2(this, object0, b0, this.d.getLastFrameTimeNanos(), l0, null);
        return MutatorMutex.mutate$default(this.i, null, animatable$runAnimation$20, d0, 1, null);
    }

    public final l0 getDefaultSpringSpec$animation_core_release() {
        return this.j;
    }

    public final g getInternalState$animation_core_release() {
        return this.d;
    }

    public final String getLabel() {
        return this.c;
    }

    public final Object getLowerBound() {
        return this.g;
    }

    public final Object getTargetValue() {
        return this.f.getValue();
    }

    public final F0 getTypeConverter() {
        return this.a;
    }

    public final Object getUpperBound() {
        return this.h;
    }

    public final Object getValue() {
        return this.d.getValue();
    }

    public final Object getVelocity() {
        return ((G0)this.a).getConvertFromVector().invoke(this.getVelocityVector());
    }

    public final m getVelocityVector() {
        return this.d.getVelocityVector();
    }

    public final boolean isRunning() {
        return ((Boolean)this.e.getValue()).booleanValue();
    }

    public final Object snapTo(Object object0, d d0) {
        androidx.compose.animation.core.Animatable.snapTo.2 animatable$snapTo$20 = new l(object0, null) {
            final Object $targetValue;
            int label;

            {
                Animatable.this = animatable0;
                this.$targetValue = object0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.animation.core.Animatable.snapTo.2(Animatable.this, this.$targetValue, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.animation.core.Animatable.snapTo.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Animatable.access$endAnimation(Animatable.this);
                Object object1 = Animatable.this.a(this.$targetValue);
                Animatable.this.getInternalState$animation_core_release().setValue$animation_core_release(object1);
                Animatable.access$setTargetValue(Animatable.this, object1);
                return L.INSTANCE;
            }
        };
        Object object1 = MutatorMutex.mutate$default(this.i, null, animatable$snapTo$20, d0, 1, null);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public final Object stop(d d0) {
        androidx.compose.animation.core.Animatable.stop.2 animatable$stop$20 = new l(null) {
            int label;

            {
                Animatable.this = animatable0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.animation.core.Animatable.stop.2(Animatable.this, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.animation.core.Animatable.stop.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Animatable.access$endAnimation(Animatable.this);
                return L.INSTANCE;
            }
        };
        Object object0 = MutatorMutex.mutate$default(this.i, null, animatable$stop$20, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void updateBounds(Object object0, Object object1) {
        m m1;
        m m0;
        F0 f00 = this.a;
        if(object0 == null) {
            m0 = this.k;
        }
        else {
            m0 = (m)((G0)f00).getConvertToVector().invoke(object0);
            if(m0 == null) {
                m0 = this.k;
            }
        }
        if(object1 == null) {
            m1 = this.l;
        }
        else {
            m1 = (m)((G0)f00).getConvertToVector().invoke(object1);
            if(m1 == null) {
                m1 = this.l;
            }
        }
        int v = m0.getSize$animation_core_release();
        for(int v1 = 0; v1 < v; ++v1) {
            if(m0.get$animation_core_release(v1) > m1.get$animation_core_release(v1)) {
                d0.throwIllegalStateException(("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + m0 + " is greater than upper bound " + m1 + " on index " + v1));
            }
        }
        this.m = m0;
        this.n = m1;
        this.h = object1;
        this.g = object0;
        if(!this.isRunning()) {
            Object object2 = this.a(this.getValue());
            if(!A.areEqual(object2, this.getValue())) {
                this.d.setValue$animation_core_release(object2);
            }
        }
    }

    public static void updateBounds$default(Animatable animatable0, Object object0, Object object1, int v, Object object2) {
        if((v & 1) != 0) {
            object0 = animatable0.g;
        }
        if((v & 2) != 0) {
            object1 = animatable0.h;
        }
        animatable0.updateBounds(object0, object1);
    }
}

