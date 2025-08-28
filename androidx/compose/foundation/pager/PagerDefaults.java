package androidx.compose.foundation.pager;

import U7.q;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.z;
import androidx.compose.animation.m0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.V;
import androidx.compose.foundation.gestures.snapping.k;
import androidx.compose.foundation.gestures.snapping.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;

public final class PagerDefaults {
    public static final int $stable;
    public static final int BeyondViewportPageCount;
    public static final PagerDefaults INSTANCE;

    static {
        PagerDefaults.INSTANCE = new PagerDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final V flingBehavior(PagerState pagerState0, A a0, z z0, e e0, float f, o o0, int v, int v1) {
        int v2 = 1;
        if((v1 & 2) != 0) {
            a0 = A.Companion.atMost(1);
        }
        if((v1 & 4) != 0) {
            z0 = m0.rememberSplineBasedDecay(o0, 0);
        }
        if((v1 & 8) != 0) {
            e0 = f.spring$default(0.0f, 400.0f, 1.0f, 1, null);
        }
        if((v1 & 16) != 0) {
            f = 0.5f;
        }
        if(0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException(("snapPositionalThreshold should be a number between 0 and 1. You\'ve specified " + f).toString());
        }
        g0.e e1 = (g0.e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        LayoutDirection layoutDirection0 = (LayoutDirection)((s)o0).consume(CompositionLocalsKt.getLocalLayoutDirection());
        boolean z1 = (v & 14 ^ 6) > 4 && ((s)o0).changed(pagerState0) || (v & 6) == 4;
        boolean z2 = ((s)o0).changed(z0);
        boolean z3 = ((s)o0).changed(e0);
        if(((v & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(a0)) && (v & 0x30) != 0x20) {
            v2 = 0;
        }
        boolean z4 = ((s)o0).changed(e1);
        boolean z5 = ((s)o0).changed(layoutDirection0);
        Object object0 = ((s)o0).rememberedValue();
        if((z1 | z2 | z3 | v2 | z4 | z5) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = l.snapFlingBehavior(k.SnapLayoutInfoProvider(pagerState0, a0, new q(layoutDirection0, f) {
                final LayoutDirection $layoutDirection;
                final float $snapPositionalThreshold;
                final PagerState $state;

                {
                    this.$state = pagerState0;
                    this.$layoutDirection = layoutDirection0;
                    this.$snapPositionalThreshold = f;
                    super(3);
                }

                public final Float invoke(float f, float f1, float f2) {
                    return k.calculateFinalSnappingBound(this.$state, this.$layoutDirection, this.$snapPositionalThreshold, f, f1, f2);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue(), ((Number)object2).floatValue());
                }
            }), z0, e0);
            ((s)o0).updateRememberedValue(object0);
        }
        return (V)object0;
    }

    public final a pageNestedScrollConnection(PagerState pagerState0, Orientation orientation0, o o0, int v) {
        int v1 = 0;
        int v2 = ((v & 14 ^ 6) <= 4 || !((s)o0).changed(pagerState0)) && (v & 6) != 4 ? 0 : 1;
        if((v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(orientation0) || (v & 0x30) == 0x20) {
            v1 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v2 | v1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new androidx.compose.foundation.pager.a(pagerState0, orientation0);
            ((s)o0).updateRememberedValue(object0);
        }
        return (androidx.compose.foundation.pager.a)object0;
    }
}

