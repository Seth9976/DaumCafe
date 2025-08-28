package androidx.compose.animation.core;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;

public final class O implements a2 {
    public Object b;
    public Object c;
    public final F0 d;
    public final String e;
    public final D0 f;
    public e g;
    public r0 h;
    public boolean i;
    public boolean j;
    public long k;
    public final InfiniteTransition l;

    public O(InfiniteTransition infiniteTransition0, Object object0, Object object1, F0 f00, e e0, String s) {
        this.l = infiniteTransition0;
        super();
        this.b = object0;
        this.c = object1;
        this.d = f00;
        this.e = s;
        this.f = S1.mutableStateOf$default(object0, null, 2, null);
        this.g = e0;
        this.h = new r0(e0, f00, this.b, this.c, null, 16, null);
    }

    public final r0 getAnimation() {
        return this.h;
    }

    public final e getAnimationSpec() {
        return this.g;
    }

    public final Object getInitialValue$animation_core_release() {
        return this.b;
    }

    public final String getLabel() {
        return this.e;
    }

    public final Object getTargetValue$animation_core_release() {
        return this.c;
    }

    public final F0 getTypeConverter() {
        return this.d;
    }

    @Override  // androidx.compose.runtime.a2
    public Object getValue() {
        return this.f.getValue();
    }

    public final boolean isFinished$animation_core_release() {
        return this.i;
    }

    public final void onPlayTimeChanged$animation_core_release(long v) {
        InfiniteTransition.access$setRefreshChildNeeded(this.l, false);
        if(this.j) {
            this.j = false;
            this.k = v;
        }
        long v1 = v - this.k;
        this.setValue$animation_core_release(this.h.getValueFromNanos(v1));
        this.i = this.h.isFinishedFromNanos(v1);
    }

    public final void reset$animation_core_release() {
        this.j = true;
    }

    public final void setAnimation$animation_core_release(r0 r00) {
        this.h = r00;
    }

    public final void setFinished$animation_core_release(boolean z) {
        this.i = z;
    }

    public final void setInitialValue$animation_core_release(Object object0) {
        this.b = object0;
    }

    public final void setTargetValue$animation_core_release(Object object0) {
        this.c = object0;
    }

    public void setValue$animation_core_release(Object object0) {
        this.f.setValue(object0);
    }

    public final void skipToEnd$animation_core_release() {
        this.setValue$animation_core_release(this.h.getTargetValue());
        this.j = true;
    }

    public final void updateValues$animation_core_release(Object object0, Object object1, e e0) {
        this.b = object0;
        this.c = object1;
        this.g = e0;
        this.h = new r0(e0, this.d, object0, object1, null, 16, null);
        InfiniteTransition.access$setRefreshChildNeeded(this.l, true);
        this.i = false;
        this.j = true;
    }
}

