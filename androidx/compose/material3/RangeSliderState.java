package androidx.compose.material3;

import U7.a;
import U7.l;
import Z7.A;
import Z7.B;
import Z7.h;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;
import kotlin.L;
import kotlin.jvm.internal.s;

public final class RangeSliderState {
    public static final int $stable = 8;
    public final int a;
    public a b;
    public final h c;
    public final z0 d;
    public final z0 e;
    public l f;
    public final float[] g;
    public final z0 h;
    public final z0 i;
    public final z0 j;
    public final A0 k;
    public final z0 l;
    public final z0 m;
    public final D0 n;
    public final l o;
    public final z0 p;
    public final z0 q;

    public RangeSliderState() {
        this(0.0f, 0.0f, 0, null, null, 0x1F, null);
    }

    public RangeSliderState(float f, float f1, int v, a a0, h h0) {
        super();
        this.a = v;
        this.b = a0;
        this.c = h0;
        this.d = U0.mutableFloatStateOf(f);
        this.e = U0.mutableFloatStateOf(f1);
        this.g = SliderKt.access$stepsToTickFractions(v);
        this.h = U0.mutableFloatStateOf(0.0f);
        this.i = U0.mutableFloatStateOf(0.0f);
        this.j = U0.mutableFloatStateOf(0.0f);
        this.k = D1.mutableIntStateOf(0);
        this.l = U0.mutableFloatStateOf(0.0f);
        this.m = U0.mutableFloatStateOf(0.0f);
        this.n = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.o = new l() {
            {
                RangeSliderState.this = rangeSliderState0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z) {
                a a0 = RangeSliderState.this.getOnValueChangeFinished();
                if(a0 != null) {
                    a0.invoke();
                }
            }
        };
        this.p = U0.mutableFloatStateOf(0.0f);
        this.q = U0.mutableFloatStateOf(0.0f);
    }

    public RangeSliderState(float f, float f1, int v, a a0, h h0, int v1, s s0) {
        if((v1 & 4) != 0) {
            v = 0;
        }
        if((v1 & 8) != 0) {
            a0 = null;
        }
        if((v1 & 16) != 0) {
            h0 = A.rangeTo(0.0f, 1.0f);
        }
        this(((v1 & 1) == 0 ? f : 0.0f), ((v1 & 2) == 0 ? f1 : 1.0f), v, a0, h0);
    }

    public final float a(float f, float f1, float f2) {
        return SliderKt.access$scale(((Number)this.c.getStart()).floatValue(), ((Number)this.c.getEndInclusive()).floatValue(), f2, f, f1);
    }

    public final float getActiveRangeEnd() {
        return this.e.getFloatValue();
    }

    public final float getActiveRangeStart() {
        return this.d.getFloatValue();
    }

    public final float getCoercedActiveRangeEndAsFraction$material3_release() {
        return SliderKt.access$calcFraction(((Number)this.c.getStart()).floatValue(), ((Number)this.c.getEndInclusive()).floatValue(), this.getActiveRangeEnd());
    }

    public final float getCoercedActiveRangeStartAsFraction$material3_release() {
        return SliderKt.access$calcFraction(((Number)this.c.getStart()).floatValue(), ((Number)this.c.getEndInclusive()).floatValue(), this.getActiveRangeStart());
    }

    public final int getEndSteps$material3_release() {
        return (int)(((float)Math.floor((1.0f - this.getCoercedActiveRangeStartAsFraction$material3_release()) * ((float)this.a))));
    }

    public final float getEndThumbWidth$material3_release() {
        return this.j.getFloatValue();
    }

    public final l getGestureEndAction$material3_release() {
        return this.o;
    }

    public final l getOnValueChange$material3_release() {
        return this.f;
    }

    public final a getOnValueChangeFinished() {
        return this.b;
    }

    public final float getRawOffsetEnd$material3_release() {
        return this.m.getFloatValue();
    }

    public final float getRawOffsetStart$material3_release() {
        return this.l.getFloatValue();
    }

    public final int getStartSteps$material3_release() {
        return (int)(((float)Math.floor(this.getCoercedActiveRangeEndAsFraction$material3_release() * ((float)this.a))));
    }

    public final float getStartThumbWidth$material3_release() {
        return this.i.getFloatValue();
    }

    public final int getSteps() {
        return this.a;
    }

    public final float[] getTickFractions$material3_release() {
        return this.g;
    }

    public final int getTotalWidth$material3_release() {
        return this.k.getIntValue();
    }

    public final float getTrackHeight$material3_release() {
        return this.h.getFloatValue();
    }

    public final h getValueRange() {
        return this.c;
    }

    public final boolean isRtl$material3_release() {
        return ((Boolean)this.n.getValue()).booleanValue();
    }

    public final void onDrag$material3_release(boolean z, float f) {
        long v;
        float[] arr_f = this.g;
        z0 z00 = this.p;
        z0 z01 = this.q;
        if(z) {
            this.setRawOffsetStart$material3_release(this.getRawOffsetStart$material3_release() + f);
            this.setRawOffsetEnd$material3_release(this.a(z01.getFloatValue(), z00.getFloatValue(), this.getActiveRangeEnd()));
            float f1 = this.getRawOffsetEnd$material3_release();
            v = SliderKt.SliderRange(SliderKt.access$snapValueToTick(B.coerceIn(this.getRawOffsetStart$material3_release(), z01.getFloatValue(), f1), arr_f, z01.getFloatValue(), z00.getFloatValue()), f1);
        }
        else {
            this.setRawOffsetEnd$material3_release(this.getRawOffsetEnd$material3_release() + f);
            this.setRawOffsetStart$material3_release(this.a(z01.getFloatValue(), z00.getFloatValue(), this.getActiveRangeStart()));
            float f2 = this.getRawOffsetStart$material3_release();
            v = SliderKt.SliderRange(f2, SliderKt.access$snapValueToTick(B.coerceIn(this.getRawOffsetEnd$material3_release(), f2, z00.getFloatValue()), arr_f, z01.getFloatValue(), z00.getFloatValue()));
        }
        long v1 = SliderKt.access$scale-ziovWd0(z01.getFloatValue(), z00.getFloatValue(), v, ((Number)this.c.getStart()).floatValue(), ((Number)this.c.getEndInclusive()).floatValue());
        if(!n2.equals-impl0(v1, SliderKt.SliderRange(this.getActiveRangeStart(), this.getActiveRangeEnd()))) {
            l l0 = this.f;
            if(l0 != null) {
                l0.invoke(n2.box-impl(v1));
                return;
            }
            this.setActiveRangeStart(n2.getStart-impl(v1));
            this.setActiveRangeEnd(n2.getEndInclusive-impl(v1));
        }
    }

    public final void setActiveRangeEnd(float f) {
        float f1 = B.coerceIn(f, this.getActiveRangeStart(), ((Number)this.c.getEndInclusive()).floatValue());
        float f2 = ((Number)this.c.getStart()).floatValue();
        float f3 = ((Number)this.c.getEndInclusive()).floatValue();
        float f4 = SliderKt.access$snapValueToTick(f1, this.g, f2, f3);
        this.e.setFloatValue(f4);
    }

    public final void setActiveRangeStart(float f) {
        float f1 = B.coerceIn(f, ((Number)this.c.getStart()).floatValue(), this.getActiveRangeEnd());
        float f2 = ((Number)this.c.getStart()).floatValue();
        float f3 = ((Number)this.c.getEndInclusive()).floatValue();
        float f4 = SliderKt.access$snapValueToTick(f1, this.g, f2, f3);
        this.d.setFloatValue(f4);
    }

    public final void setEndThumbWidth$material3_release(float f) {
        this.j.setFloatValue(f);
    }

    public final void setOnValueChange$material3_release(l l0) {
        this.f = l0;
    }

    public final void setOnValueChangeFinished(a a0) {
        this.b = a0;
    }

    public final void setRawOffsetEnd$material3_release(float f) {
        this.m.setFloatValue(f);
    }

    public final void setRawOffsetStart$material3_release(float f) {
        this.l.setFloatValue(f);
    }

    public final void setRtl$material3_release(boolean z) {
        this.n.setValue(Boolean.valueOf(z));
    }

    public final void setStartThumbWidth$material3_release(float f) {
        this.i.setFloatValue(f);
    }

    public final void setTotalWidth$material3_release(int v) {
        this.k.setIntValue(v);
    }

    public final void setTrackHeight$material3_release(float f) {
        this.h.setFloatValue(f);
    }

    public final void updateMinMaxPx$material3_release() {
        float f = Math.max(((float)this.getTotalWidth$material3_release()) - this.getEndThumbWidth$material3_release() / 2.0f, 0.0f);
        float f1 = Math.min(this.getStartThumbWidth$material3_release() / 2.0f, f);
        z0 z00 = this.q;
        int v = Float.compare(z00.getFloatValue(), f1);
        z0 z01 = this.p;
        if(v != 0 || z01.getFloatValue() != f) {
            z00.setFloatValue(f1);
            z01.setFloatValue(f);
            this.setRawOffsetStart$material3_release(this.a(z00.getFloatValue(), z01.getFloatValue(), this.getActiveRangeStart()));
            this.setRawOffsetEnd$material3_release(this.a(z00.getFloatValue(), z01.getFloatValue(), this.getActiveRangeEnd()));
        }
    }
}

