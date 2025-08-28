package androidx.compose.foundation.pager;

import U7.a;
import U7.p;
import Z7.B;
import androidx.compose.animation.core.e;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.o;
import androidx.compose.foundation.lazy.layout.j;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import g0.A;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public abstract class PagerStateKt {
    public static final int PagesToPrefetch = 1;
    public static final float a;
    public static final t b;
    public static final E c;

    static {
        PagerStateKt.a = 56.0f;
        D d0 = new D();
        V v0 = W.CoroutineScope(EmptyCoroutineContext.INSTANCE);
        PagerStateKt.b = new t(h0.emptyList(), 0, 0, 0, Orientation.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, o.INSTANCE, d0, false, null, null, v0, 0x60000, null);
        PagerStateKt.c = new E();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final PagerState PagerState(int v, float f, a a0) {
        return new c(v, f, a0);
    }

    public static PagerState PagerState$default(int v, float f, a a0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        return PagerStateKt.PagerState(v, f, a0);
    }

    public static final Object access$animateScrollToPage(j j0, int v, float f, e e0, p p0, d d0) {
        Object object0 = j0.scroll(new PagerStateKt.animateScrollToPage.2(p0, v, j0, f, e0, null), d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final long access$calculateNewMinScrollOffset(t t0, int v) {
        int v1;
        if(t0.getOrientation() == Orientation.Horizontal) {
            v1 = A.getWidth-impl(t0.getViewportSize-YbymL2g());
            return (long)B.coerceIn(t0.getSnapPosition().position(v1, t0.getPageSize(), t0.getBeforeContentPadding(), t0.getAfterContentPadding(), 0, v), 0, v1);
        }
        v1 = A.getHeight-impl(t0.getViewportSize-YbymL2g());
        return (long)B.coerceIn(t0.getSnapPosition().position(v1, t0.getPageSize(), t0.getBeforeContentPadding(), t0.getAfterContentPadding(), 0, v), 0, v1);
    }

    public static final E access$getUnitDensity$p() {
        return PagerStateKt.c;
    }

    public static final Object animateToNextPage(PagerState pagerState0, d d0) {
        if(pagerState0.getCurrentPage() + 1 < pagerState0.getPageCount()) {
            Object object0 = PagerState.animateScrollToPage$default(pagerState0, pagerState0.getCurrentPage() + 1, 0.0f, null, d0, 6, null);
            return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public static final Object animateToPreviousPage(PagerState pagerState0, d d0) {
        if(pagerState0.getCurrentPage() - 1 >= 0) {
            Object object0 = PagerState.animateScrollToPage$default(pagerState0, pagerState0.getCurrentPage() - 1, 0.0f, null, d0, 6, null);
            return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public static final long calculateNewMaxScrollOffset(androidx.compose.foundation.pager.o o0, int v) {
        int v2;
        long v1 = ((long)v) * ((long)(((t)o0).getPageSize() + ((t)o0).getPageSpacing())) + ((long)((t)o0).getBeforeContentPadding()) + ((long)((t)o0).getAfterContentPadding());
        if(((t)o0).getOrientation() == Orientation.Horizontal) {
            v2 = A.getWidth-impl(((t)o0).getViewportSize-YbymL2g());
            return B.coerceAtLeast(v1 - ((long)(v2 - B.coerceIn(((t)o0).getSnapPosition().position(v2, ((t)o0).getPageSize(), ((t)o0).getBeforeContentPadding(), ((t)o0).getAfterContentPadding(), v - 1, v), 0, v2))), 0L);
        }
        v2 = A.getHeight-impl(((t)o0).getViewportSize-YbymL2g());
        return B.coerceAtLeast(v1 - ((long)(v2 - B.coerceIn(((t)o0).getSnapPosition().position(v2, ((t)o0).getPageSize(), ((t)o0).getBeforeContentPadding(), ((t)o0).getAfterContentPadding(), v - 1, v), 0, v2))), 0L);
    }

    public static final float getDefaultPositionThreshold() {
        return PagerStateKt.a;
    }

    public static final t getEmptyLayoutInfo() {
        return PagerStateKt.b;
    }

    public static final PagerState rememberPagerState(int v, float f, a a0, androidx.compose.runtime.o o0, int v1, int v2) {
        int v3 = 0;
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            f = 0.0f;
        }
        i i0 = c.Companion.getSaver();
        int v4 = ((v1 & 14 ^ 6) <= 4 || !((s)o0).changed(v)) && (v1 & 6) != 4 ? 0 : 1;
        int v5 = ((v1 & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(f)) && (v1 & 0x30) != 0x20 ? 0 : 1;
        if((v1 & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(a0) || (v1 & 0x180) == 0x100) {
            v3 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v4 | v5 | v3) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object0 = new a(v, f, a0) {
                final int $initialPage;
                final float $initialPageOffsetFraction;
                final a $pageCount;

                {
                    this.$initialPage = v;
                    this.$initialPageOffsetFraction = f;
                    this.$pageCount = a0;
                    super(0);
                }

                public final c invoke() {
                    return new c(this.$initialPage, this.$initialPageOffsetFraction, this.$pageCount);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        PagerState pagerState0 = (c)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((s)o0), 0, 4);
        ((c)pagerState0).getPageCountState().setValue(a0);
        return pagerState0;
    }
}

