package androidx.compose.material3.carousel;

import U7.a;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.i;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.s;

public final class o implements S {
    public static final int $stable;
    public static final n Companion;
    public D0 a;
    public PagerState b;
    public static final i c;

    static {
        o.Companion = new n(null);
        o.$stable = 8;
        o.c = ListSaverKt.listSaver(CarouselState.Companion.Saver.1.INSTANCE, CarouselState.Companion.Saver.2.INSTANCE);
    }

    public o(int v, float f, a a0) {
        super();
        D0 d00 = S1.mutableStateOf$default(a0, null, 2, null);
        this.a = d00;
        this.b = PagerStateKt.PagerState(v, f, ((a)d00.getValue()));
    }

    public o(int v, float f, a a0, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        this(v, f, a0);
    }

    public static final i access$getSaver$cp() {
        return o.c;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public float dispatchRawDelta(float f) {
        return this.b.dispatchRawDelta(f);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollBackward() {
        return S.super.getCanScrollBackward();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollForward() {
        return S.super.getCanScrollForward();
    }

    public final D0 getItemCountState() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledBackward() {
        return S.super.getLastScrolledBackward();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledForward() {
        return S.super.getLastScrolledForward();
    }

    public final PagerState getPagerState$material3_release() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean isScrollInProgress() {
        return this.b.isScrollInProgress();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public Object scroll(MutatePriority mutatePriority0, p p0, d d0) {
        Object object0 = this.b.scroll(mutatePriority0, p0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void setItemCountState(D0 d00) {
        this.a = d00;
    }

    public final void setPagerState$material3_release(PagerState pagerState0) {
        this.b = pagerState0;
    }
}

