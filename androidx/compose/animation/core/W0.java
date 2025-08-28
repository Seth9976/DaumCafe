package androidx.compose.animation.core;

import W7.d;
import androidx.compose.runtime.B0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.z0;
import kotlin.jvm.internal.A;

public final class w0 implements a2 {
    public final F0 b;
    public final String c;
    public final D0 d;
    public final D0 e;
    public final D0 f;
    public g0 g;
    public r0 h;
    public final D0 i;
    public final z0 j;
    public boolean k;
    public final D0 l;
    public m m;
    public final B0 n;
    public boolean o;
    public final l0 p;
    public final Transition q;

    public w0(Transition transition0, Object object0, m m0, F0 f00, String s) {
        Object object1;
        this.q = transition0;
        super();
        this.b = f00;
        this.c = s;
        D0 d00 = S1.mutableStateOf$default(object0, null, 2, null);
        this.d = d00;
        this.e = S1.mutableStateOf$default(f.spring$default(0.0f, 0.0f, null, 7, null), null, 2, null);
        this.f = S1.mutableStateOf$default(new r0(this.getAnimationSpec(), f00, object0, d00.getValue(), m0), null, 2, null);
        this.i = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.j = U0.mutableFloatStateOf(-1.0f);
        this.l = S1.mutableStateOf$default(object0, null, 2, null);
        this.m = m0;
        this.n = F1.mutableLongStateOf(this.getAnimation().getDurationNanos());
        Float float0 = (Float)a1.getVisibilityThresholdMap().get(f00);
        if(float0 == null) {
            object1 = null;
        }
        else {
            float f = float0.floatValue();
            m m1 = (m)((G0)f00).getConvertToVector().invoke(object0);
            int v = m1.getSize$animation_core_release();
            for(int v1 = 0; v1 < v; ++v1) {
                m1.set$animation_core_release(v1, f);
            }
            object1 = ((G0)this.b).getConvertFromVector().invoke(m1);
        }
        this.p = f.spring$default(0.0f, 0.0f, object1, 3, null);
    }

    public final void a(Object object0, boolean z) {
        D0 d00 = this.d;
        boolean z1 = A.areEqual((this.h == null ? null : this.h.getTargetValue()), d00.getValue());
        D0 d01 = this.f;
        e e0 = this.p;
        if(z1) {
            m m0 = n.newInstance(this.m);
            d01.setValue(new r0(e0, this.b, object0, object0, m0));
            this.k = true;
            this.setDurationNanos$animation_core_release(this.getAnimation().getDurationNanos());
            return;
        }
        if(!z || this.o) {
            e0 = this.getAnimationSpec();
        }
        else if(this.getAnimationSpec() instanceof l0) {
            e0 = this.getAnimationSpec();
        }
        Transition transition0 = this.q;
        if(transition0.getPlayTimeNanos() > 0L) {
            e0 = f.delayed(e0, transition0.getPlayTimeNanos());
        }
        Object object1 = d00.getValue();
        d01.setValue(new r0(e0, this.b, object0, object1, this.m));
        this.setDurationNanos$animation_core_release(this.getAnimation().getDurationNanos());
        this.k = false;
        Transition.access$onChildAnimationUpdated(transition0);
    }

    public final void clearInitialAnimation$animation_core_release() {
        this.h = null;
        this.g = null;
        this.k = false;
    }

    public final r0 getAnimation() {
        return (r0)this.f.getValue();
    }

    public final H getAnimationSpec() {
        return (H)this.e.getValue();
    }

    public final long getDurationNanos$animation_core_release() {
        return this.n.getLongValue();
    }

    public final g0 getInitialValueState$animation_core_release() {
        return this.g;
    }

    public final String getLabel() {
        return this.c;
    }

    public final float getResetSnapValue$animation_core_release() {
        return this.j.getFloatValue();
    }

    public final F0 getTypeConverter() {
        return this.b;
    }

    @Override  // androidx.compose.runtime.a2
    public Object getValue() {
        return this.l.getValue();
    }

    public final boolean isFinished$animation_core_release() {
        return ((Boolean)this.i.getValue()).booleanValue();
    }

    public final void onPlayTimeChanged$animation_core_release(long v, boolean z) {
        if(z) {
            v = this.getAnimation().getDurationNanos();
        }
        this.setValue$animation_core_release(this.getAnimation().getValueFromNanos(v));
        this.m = this.getAnimation().getVelocityVectorFromNanos(v);
        if(this.getAnimation().isFinishedFromNanos(v)) {
            this.setFinished$animation_core_release(true);
        }
    }

    public final void resetAnimation$animation_core_release() {
        this.setResetSnapValue$animation_core_release(-2.0f);
    }

    public final void resetAnimationValue$animation_core_release(float f) {
        int v = Float.compare(f, -4.0f);
        if(v == 0 || f == -5.0f) {
            r0 r00 = this.h;
            if(r00 != null) {
                this.getAnimation().setMutableInitialValue$animation_core_release(r00.getTargetValue());
                this.g = null;
                this.h = null;
            }
            Object object0 = v == 0 ? this.getAnimation().getInitialValue() : this.getAnimation().getTargetValue();
            this.getAnimation().setMutableInitialValue$animation_core_release(object0);
            this.getAnimation().setMutableTargetValue$animation_core_release(object0);
            this.setValue$animation_core_release(object0);
            this.setDurationNanos$animation_core_release(this.getAnimation().getDurationNanos());
            return;
        }
        this.setResetSnapValue$animation_core_release(f);
    }

    public final void seekTo$animation_core_release(long v) {
        if(this.getResetSnapValue$animation_core_release() == -1.0f) {
            this.o = true;
            if(A.areEqual(this.getAnimation().getTargetValue(), this.getAnimation().getInitialValue())) {
                this.setValue$animation_core_release(this.getAnimation().getTargetValue());
                return;
            }
            this.setValue$animation_core_release(this.getAnimation().getValueFromNanos(v));
            this.m = this.getAnimation().getVelocityVectorFromNanos(v);
        }
    }

    public final void setDurationNanos$animation_core_release(long v) {
        this.n.setLongValue(v);
    }

    public final void setFinished$animation_core_release(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }

    public final void setInitialValueAnimation$animation_core_release(g0 g00) {
        if(!A.areEqual(this.getAnimation().getTargetValue(), this.getAnimation().getInitialValue())) {
            this.h = this.getAnimation();
            this.g = g00;
        }
        Object object0 = this.getValue();
        Object object1 = this.getValue();
        m m0 = n.newInstance(this.m);
        r0 r00 = new r0(this.p, this.b, object0, object1, m0);
        this.f.setValue(r00);
        this.setDurationNanos$animation_core_release(this.getAnimation().getDurationNanos());
        this.k = true;
    }

    public final void setInitialValueState$animation_core_release(g0 g00) {
        this.g = g00;
    }

    public final void setResetSnapValue$animation_core_release(float f) {
        this.j.setFloatValue(f);
    }

    public void setValue$animation_core_release(Object object0) {
        this.l.setValue(object0);
    }

    @Override
    public String toString() {
        return "current value: " + this.getValue() + ", target: " + this.d.getValue() + ", spec: " + this.getAnimationSpec();
    }

    public final void updateInitialAndTargetValue$animation_core_release(Object object0, Object object1, H h0) {
        this.d.setValue(object1);
        this.e.setValue(h0);
        if(A.areEqual(this.getAnimation().getInitialValue(), object0) && A.areEqual(this.getAnimation().getTargetValue(), object1)) {
            return;
        }
        this.a(object0, false);
    }

    public final void updateInitialValue$animation_core_release() {
        g0 g00 = this.g;
        if(g00 == null) {
            return;
        }
        r0 r00 = this.h;
        if(r00 == null) {
            return;
        }
        long v = d.roundToLong(((double)g00.getDurationNanos()) * ((double)g00.getValue()));
        Object object0 = r00.getValueFromNanos(v);
        if(this.k) {
            this.getAnimation().setMutableTargetValue$animation_core_release(object0);
        }
        this.getAnimation().setMutableInitialValue$animation_core_release(object0);
        this.setDurationNanos$animation_core_release(this.getAnimation().getDurationNanos());
        if(this.getResetSnapValue$animation_core_release() != -2.0f && !this.k) {
            this.seekTo$animation_core_release(this.q.getPlayTimeNanos());
        }
        else {
            this.setValue$animation_core_release(object0);
        }
        if(v >= g00.getDurationNanos()) {
            this.g = null;
            this.h = null;
            return;
        }
        g00.setComplete(false);
    }

    public final void updateTargetValue$animation_core_release(Object object0, H h0) {
        if(this.k && A.areEqual(object0, (this.h == null ? null : this.h.getTargetValue()))) {
            return;
        }
        D0 d00 = this.d;
        if(A.areEqual(d00.getValue(), object0) && this.getResetSnapValue$animation_core_release() == -1.0f) {
            return;
        }
        d00.setValue(object0);
        this.e.setValue(h0);
        boolean z = true;
        this.a((this.getResetSnapValue$animation_core_release() == -3.0f ? object0 : this.getValue()), !this.isFinished$animation_core_release());
        if(Float.compare(this.getResetSnapValue$animation_core_release(), -3.0f) != 0) {
            z = false;
        }
        this.setFinished$animation_core_release(z);
        if(this.getResetSnapValue$animation_core_release() >= 0.0f) {
            long v = this.getAnimation().getDurationNanos();
            this.setValue$animation_core_release(this.getAnimation().getValueFromNanos(((long)(this.getResetSnapValue$animation_core_release() * ((float)v)))));
        }
        else if(this.getResetSnapValue$animation_core_release() == -3.0f) {
            this.setValue$animation_core_release(object0);
        }
        this.k = false;
        this.setResetSnapValue$animation_core_release(-1.0f);
    }
}

