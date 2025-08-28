package androidx.compose.ui.scrollcapture;

import U7.p;
import androidx.compose.ui.A;
import androidx.compose.ui.y;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;

public final class d implements A {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.A
    public Object fold(Object object0, p p0) {
        return y.fold(this, object0, p0);
    }

    @Override  // androidx.compose.ui.A
    public k get(l l0) {
        return y.get(this, l0);
    }

    @Override  // androidx.compose.ui.A
    public l getKey() {
        return A.super.getKey();
    }

    @Override  // androidx.compose.ui.A
    public float getScaleFactor() {
        return 0.0f;
    }

    @Override  // androidx.compose.ui.A
    public m minusKey(l l0) {
        return y.minusKey(this, l0);
    }

    @Override  // androidx.compose.ui.A
    public m plus(m m0) {
        return y.plus(this, m0);
    }
}

