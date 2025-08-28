package androidx.compose.material3;

import O.i;
import U7.a;
import U7.l;
import U7.p;
import Z7.A;
import Z7.B;
import Z7.h;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.D;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class SliderState implements D {
    public static final int $stable = 8;
    public final int a;
    public a b;
    public final h c;
    public final z0 d;
    public l e;
    public final float[] f;
    public final A0 g;
    public boolean h;
    public final z0 i;
    public final z0 j;
    public final D0 k;
    public final a l;
    public final z0 m;
    public final z0 n;
    public final o2 o;
    public final MutatorMutex p;

    public SliderState() {
        this(0.0f, 0, null, null, 15, null);
    }

    public SliderState(float f, int v, a a0, h h0) {
        super();
        this.a = v;
        this.b = a0;
        this.c = h0;
        this.d = U0.mutableFloatStateOf(f);
        this.f = SliderKt.access$stepsToTickFractions(v);
        this.g = D1.mutableIntStateOf(0);
        this.i = U0.mutableFloatStateOf(0.0f);
        this.j = U0.mutableFloatStateOf(0.0f);
        this.k = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.l = new a() {
            {
                SliderState.this = sliderState0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                if(!SliderState.this.isDragging$material3_release()) {
                    a a0 = SliderState.this.getOnValueChangeFinished();
                    if(a0 != null) {
                        a0.invoke();
                    }
                }
            }
        };
        this.m = U0.mutableFloatStateOf(SliderKt.access$scale(((Number)h0.getStart()).floatValue(), ((Number)h0.getEndInclusive()).floatValue(), f, 0.0f, 0.0f));
        this.n = U0.mutableFloatStateOf(0.0f);
        this.o = new o2(this);
        this.p = new MutatorMutex();
    }

    public SliderState(float f, int v, a a0, h h0, int v1, s s0) {
        if((v1 & 1) != 0) {
            f = 0.0f;
        }
        if((v1 & 2) != 0) {
            v = 0;
        }
        if((v1 & 4) != 0) {
            a0 = null;
        }
        if((v1 & 8) != 0) {
            h0 = A.rangeTo(0.0f, 1.0f);
        }
        this(f, v, a0, h0);
    }

    public static final void access$setDragging(SliderState sliderState0, boolean z) {
        sliderState0.k.setValue(Boolean.valueOf(z));
    }

    @Override  // androidx.compose.foundation.gestures.D
    public void dispatchRawDelta(float f) {
        float f1 = Math.max(((float)this.g.getIntValue()) - this.getThumbWidth$material3_release() / 2.0f, 0.0f);
        float f2 = Math.min(this.getThumbWidth$material3_release() / 2.0f, f1);
        float f3 = this.m.getFloatValue();
        float f4 = this.n.getFloatValue();
        this.m.setFloatValue(f4 + (f3 + f));
        this.n.setFloatValue(0.0f);
        float f5 = SliderKt.access$scale(f2, f1, SliderKt.access$snapValueToTick(this.m.getFloatValue(), this.f, f2, f1), ((Number)this.c.getStart()).floatValue(), ((Number)this.c.getEndInclusive()).floatValue());
        if(f5 != this.getValue()) {
            l l0 = this.e;
            if(l0 != null) {
                l0.invoke(f5);
                return;
            }
            this.setValue(f5);
        }
    }

    @Override  // androidx.compose.foundation.gestures.D
    public Object drag(MutatePriority mutatePriority0, p p0, d d0) {
        Object object0 = W.coroutineScope(new p(mutatePriority0, p0, null) {
            final p $block;
            final MutatePriority $dragPriority;
            int label;

            {
                SliderState.this = sliderState0;
                this.$dragPriority = mutatePriority0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.SliderState.drag.2(SliderState.this, this.$dragPriority, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.SliderState.drag.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        SliderState.access$setDragging(SliderState.this, true);
                        this.label = 1;
                        if(SliderState.this.p.mutateWith(SliderState.this.o, this.$dragPriority, this.$block, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                SliderState.access$setDragging(SliderState.this, false);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final float getCoercedValueAsFraction$material3_release() {
        return SliderKt.access$calcFraction(((Number)this.c.getStart()).floatValue(), ((Number)this.c.getEndInclusive()).floatValue(), B.coerceIn(this.getValue(), ((Number)this.c.getStart()).floatValue(), ((Number)this.c.getEndInclusive()).floatValue()));
    }

    public final a getGestureEndAction$material3_release() {
        return this.l;
    }

    public final l getOnValueChange$material3_release() {
        return this.e;
    }

    public final a getOnValueChangeFinished() {
        return this.b;
    }

    public final int getSteps() {
        return this.a;
    }

    public final float getThumbWidth$material3_release() {
        return this.j.getFloatValue();
    }

    public final float[] getTickFractions$material3_release() {
        return this.f;
    }

    public final float getTrackHeight$material3_release() {
        return this.i.getFloatValue();
    }

    public final float getValue() {
        return this.d.getFloatValue();
    }

    public final h getValueRange() {
        return this.c;
    }

    public final boolean isDragging$material3_release() {
        return ((Boolean)this.k.getValue()).booleanValue();
    }

    public final boolean isRtl$material3_release() {
        return this.h;
    }

    public final void onPress-k-4lQ0M$material3_release(long v) {
        float f = this.h ? ((float)this.g.getIntValue()) - i.getX-impl(v) : i.getX-impl(v);
        float f1 = this.m.getFloatValue();
        this.n.setFloatValue(f - f1);
    }

    public final void setOnValueChange$material3_release(l l0) {
        this.e = l0;
    }

    public final void setOnValueChangeFinished(a a0) {
        this.b = a0;
    }

    public final void setRtl$material3_release(boolean z) {
        this.h = z;
    }

    public final void setThumbWidth$material3_release(float f) {
        this.j.setFloatValue(f);
    }

    public final void setTrackHeight$material3_release(float f) {
        this.i.setFloatValue(f);
    }

    public final void setValue(float f) {
        float f1 = B.coerceIn(f, ((Number)this.c.getStart()).floatValue(), ((Number)this.c.getEndInclusive()).floatValue());
        float f2 = ((Number)this.c.getStart()).floatValue();
        float f3 = ((Number)this.c.getEndInclusive()).floatValue();
        float f4 = SliderKt.access$snapValueToTick(f1, this.f, f2, f3);
        this.d.setFloatValue(f4);
    }

    public final void updateDimensions$material3_release(float f, int v) {
        this.setTrackHeight$material3_release(f);
        this.g.setIntValue(v);
    }
}

