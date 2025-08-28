package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.runtime.a2;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class u {
    public final a2 a;
    public final u b;
    public final Object c;

    public u(a2 a20, u u0) {
        super();
        this.a = a20;
        this.b = u0;
        this.c = a20.getValue();
    }

    public u(a2 a20, u u0, int v, s s0) {
        if((v & 2) != 0) {
            u0 = null;
        }
        this(a20, u0);
    }

    public final Object getInitial() {
        return this.c;
    }

    public final Typeface getTypeface() {
        A.checkNotNull(this.c, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface)this.c;
    }

    // 去混淆评级： 低(20)
    public final boolean isStaleResolvedFont() {
        return this.a.getValue() != this.c || this.b != null && this.b.isStaleResolvedFont();
    }
}

