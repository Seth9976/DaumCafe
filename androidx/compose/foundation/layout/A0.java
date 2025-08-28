package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.N0;
import androidx.compose.ui.unit.LayoutDirection;

public final class a0 extends c0 {
    public static final a0 INSTANCE;

    static {
        a0.INSTANCE = new a0(null);  // 初始化器: Landroidx/compose/foundation/layout/c0;-><init>(Lkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.foundation.layout.c0
    public int align$foundation_layout_release(int v, LayoutDirection layoutDirection0, N0 n00, int v1) {
        return layoutDirection0 == LayoutDirection.Ltr ? 0 : v;
    }
}

