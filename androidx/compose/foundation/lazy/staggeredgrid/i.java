package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.core.H;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.ui.w;
import kotlin.f;

public final class i implements h {
    public static final int $stable;
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.h
    public w animateItem(w w0, H h0, H h1, H h2) {
        return h0 == null && h1 == null && h2 == null ? w0 : w0.then(new LazyLayoutAnimateItemElement(h0, h1, h2));
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.h
    @f
    public w animateItemPlacement(w w0, H h0) {
        return h.super.animateItemPlacement(w0, h0);
    }
}

