package androidx.compose.foundation;

import O.i;
import U7.l;
import U7.p;
import androidx.compose.ui.w;
import g0.J;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class i0 implements l0 {
    public static final int $stable;
    public static final i0 INSTANCE;

    static {
        i0.INSTANCE = new i0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.l0
    public Object applyToFling-BMRW4eQ(long v, p p0, d d0) {
        Object object0 = p0.invoke(J.box-impl(v), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.l0
    public long applyToScroll-Rhakbz0(long v, int v1, l l0) {
        return ((i)l0.invoke(i.box-impl(v))).unbox-impl();
    }

    @Override  // androidx.compose.foundation.l0
    public w getEffectModifier() {
        return w.Companion;
    }

    @Override  // androidx.compose.foundation.l0
    public boolean isInProgress() {
        return false;
    }
}

