package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.googlefonts.i;
import kotlin.coroutines.d;

public final class k implements a0 {
    public static final int $stable = 8;
    public final p a;
    public final Context b;
    public final Object c;

    public k(p p0, Context context0) {
        super();
        this.a = p0;
        this.b = context0;
        this.c = new Object();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.text.font.a0
    public Object awaitLoad(q q0, d d0) {
        return q0 instanceof b ? ((i)((b)q0).getTypefaceLoader()).awaitLoad(this.b, ((b)q0), d0) : this.a.load(q0);
    }

    @Override  // androidx.compose.ui.text.font.a0
    public Object getCacheKey() {
        return this.c;
    }

    public final p getLoader$ui_text_release() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.font.a0
    public Object loadBlocking(q q0) {
        return q0 instanceof b ? ((i)((b)q0).getTypefaceLoader()).loadBlocking(this.b, ((b)q0)) : this.a.load(q0);
    }
}

