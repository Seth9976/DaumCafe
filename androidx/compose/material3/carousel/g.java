package androidx.compose.material3.carousel;

import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.z;
import androidx.compose.animation.m0;
import androidx.compose.foundation.gestures.V;
import androidx.compose.foundation.gestures.snapping.l;
import androidx.compose.foundation.pager.A;
import androidx.compose.foundation.pager.PagerDefaults;
import androidx.compose.runtime.s;

public final class g {
    public static final int $stable = 0;
    public static final g INSTANCE = null;
    public static final float MediumLargeItemDiffThreshold = 0.85f;
    public static final float a;
    public static final float b;
    public static final float c;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.a = 40.0f;
        g.b = 56.0f;
        g.c = 10.0f;
    }

    public final float getAnchorSize-D9Ej5fM$material3_release() {
        return g.c;
    }

    public final float getMaxSmallItemSize-D9Ej5fM$material3_release() {
        return g.b;
    }

    public final float getMinSmallItemSize-D9Ej5fM$material3_release() {
        return g.a;
    }

    public final V multiBrowseFlingBehavior(o o0, z z0, e e0, androidx.compose.runtime.o o1, int v, int v1) {
        if((v1 & 2) != 0) {
            z0 = m0.rememberSplineBasedDecay(o1, 0);
        }
        if((v1 & 4) != 0) {
            e0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        androidx.compose.material3.carousel.e e1 = new androidx.compose.material3.carousel.e();  // 初始化器: Ljava/lang/Object;-><init>()V
        return PagerDefaults.INSTANCE.flingBehavior(o0.getPagerState$material3_release(), e1, z0, e0, 0.0f, o1, v << 3 & 0x1F80 | PagerDefaults.$stable << 15, 16);
    }

    public final V noSnapFlingBehavior(androidx.compose.runtime.o o0, int v) {
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object0 = new androidx.compose.material3.carousel.f();  // 初始化器: Ljava/lang/Object;-><init>()V
            ((s)o0).updateRememberedValue(object0);
        }
        return l.rememberSnapFlingBehavior(((androidx.compose.material3.carousel.f)object0), ((s)o0), 6);
    }

    public final V singleAdvanceFlingBehavior(o o0, e e0, androidx.compose.runtime.o o1, int v, int v1) {
        if((v1 & 2) != 0) {
            e0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        A a0 = A.Companion.atMost(1);
        return PagerDefaults.INSTANCE.flingBehavior(o0.getPagerState$material3_release(), a0, null, e0, 0.0f, o1, v << 6 & 0x1C00 | PagerDefaults.$stable << 15, 20);
    }
}

