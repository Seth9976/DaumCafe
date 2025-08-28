package androidx.compose.foundation.layout;

import androidx.compose.ui.input.nestedscroll.a;
import kotlin.coroutines.d;

public final class d0 implements a {
    public static final d0 INSTANCE;

    static {
        d0.INSTANCE = new d0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        return a.super.onPostFling-RZ2iAVY(v, v1, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        return a.super.onPostScroll-DzOQY0M(v, v1, v2);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        return a.super.onPreFling-QWom1Mo(v, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        return a.super.onPreScroll-OzD1aCk(v, v1);
    }
}

