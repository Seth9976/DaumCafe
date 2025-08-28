package androidx.compose.foundation;

import U7.a;
import U7.l;
import U7.p;
import Z7.B;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.l0;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.k;
import kotlin.L;
import kotlin.coroutines.d;

public final class ScrollState implements S {
    public static final int $stable;
    public static final v0 Companion;
    public final A0 a;
    public final A0 b;
    public final o c;
    public final A0 d;
    public float e;
    public final S f;
    public final a2 g;
    public final a2 h;
    public static final i i;

    static {
        ScrollState.Companion = new v0(null);
        ScrollState.i = k.Saver(ScrollState.Companion.Saver.1.INSTANCE, ScrollState.Companion.Saver.2.INSTANCE);
    }

    public ScrollState(int v) {
        super();
        this.a = D1.mutableIntStateOf(v);
        this.b = D1.mutableIntStateOf(0);
        this.c = n.MutableInteractionSource();
        this.d = D1.mutableIntStateOf(0x7FFFFFFF);
        this.f = ScrollableStateKt.ScrollableState(new l() {
            {
                ScrollState.this = scrollState0;
                super(1);
            }

            public final Float invoke(float f) {
                float f1 = ((float)ScrollState.this.getValue()) + f;
                float f2 = ScrollState.access$getAccumulator$p(ScrollState.this) + f1;
                float f3 = B.coerceIn(f2, 0.0f, ScrollState.this.getMaxValue());
                float f4 = f3 - ((float)ScrollState.this.getValue());
                int v = Math.round(f4);
                int v1 = ScrollState.this.getValue();
                ScrollState.access$setValue(ScrollState.this, v1 + v);
                ScrollState.access$setAccumulator$p(ScrollState.this, f4 - ((float)v));
                if(f2 != f3) {
                    f = f4;
                }
                return f;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).floatValue());
            }
        });
        this.g = N1.derivedStateOf(new a() {
            {
                ScrollState.this = scrollState0;
                super(0);
            }

            public final Boolean invoke() {
                return ScrollState.this.getValue() >= ScrollState.this.getMaxValue() ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.h = N1.derivedStateOf(new a() {
            {
                ScrollState.this = scrollState0;
                super(0);
            }

            public final Boolean invoke() {
                return ScrollState.this.getValue() <= 0 ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public static final float access$getAccumulator$p(ScrollState scrollState0) {
        return scrollState0.e;
    }

    public static final void access$setAccumulator$p(ScrollState scrollState0, float f) {
        scrollState0.e = f;
    }

    public static final void access$setValue(ScrollState scrollState0, int v) {
        scrollState0.a.setIntValue(v);
    }

    public final Object animateScrollTo(int v, e e0, d d0) {
        Object object0 = ScrollExtensionsKt.animateScrollBy(this, ((float)(v - this.getValue())), e0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object animateScrollTo$default(ScrollState scrollState0, int v, e e0, d d0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            e0 = new l0(0.0f, 0.0f, null, 7, null);
        }
        return scrollState0.animateScrollTo(v, e0, d0);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public float dispatchRawDelta(float f) {
        return this.f.dispatchRawDelta(f);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollBackward() {
        return ((Boolean)this.h.getValue()).booleanValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollForward() {
        return ((Boolean)this.g.getValue()).booleanValue();
    }

    public final m getInteractionSource() {
        return this.c;
    }

    public final o getInternalInteractionSource$foundation_release() {
        return this.c;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledBackward() {
        return this.f.getLastScrolledBackward();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledForward() {
        return this.f.getLastScrolledForward();
    }

    public final int getMaxValue() {
        return this.d.getIntValue();
    }

    public final int getValue() {
        return this.a.getIntValue();
    }

    public final int getViewportSize() {
        return this.b.getIntValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean isScrollInProgress() {
        return this.f.isScrollInProgress();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public Object scroll(MutatePriority mutatePriority0, p p0, d d0) {
        Object object0 = this.f.scroll(mutatePriority0, p0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object scrollTo(int v, d d0) {
        return ScrollExtensionsKt.scrollBy(this, ((float)(v - this.getValue())), d0);
    }

    public final void setMaxValue$foundation_release(int v) {
        this.d.setIntValue(v);
        androidx.compose.runtime.snapshots.k k0 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
        l l1 = l0 == null ? null : l0.getReadObserver();
        androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
        try {
            if(this.getValue() > v) {
                this.a.setIntValue(v);
            }
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
        k0.restoreNonObservable(l0, l2, l1);
    }

    public final void setViewportSize$foundation_release(int v) {
        this.b.setIntValue(v);
    }
}

