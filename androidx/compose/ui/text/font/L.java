package androidx.compose.ui.text.font;

import kotlin.coroutines.d;

public final class l implements a0 {
    public static final int $stable = 8;
    public final p a;
    public final Object b;

    public l(p p0) {
        super();
        this.a = p0;
        this.b = new Object();
    }

    @Override  // androidx.compose.ui.text.font.a0
    public Object awaitLoad(q q0, d d0) {
        return this.a.load(q0);
    }

    @Override  // androidx.compose.ui.text.font.a0
    public Object getCacheKey() {
        return this.b;
    }

    public final p getLoader$ui_text_release() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.font.a0
    public Object loadBlocking(q q0) {
        return this.a.load(q0);
    }
}

