package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.ui.w;

public abstract class a {
    public static final float a;
    public static final float b;

    static {
        a.a = 40.0f;
        a.b = 10.0f;
    }

    public static final float getHandwritingBoundsHorizontalOffset() {
        return a.b;
    }

    public static final float getHandwritingBoundsVerticalOffset() {
        return a.a;
    }

    // 去混淆评级： 低(20)
    public static final w stylusHandwriting(w w0, boolean z, U7.a a0) {
        return !z || !b.isStylusHandwritingSupported() ? w0 : PaddingKt.padding-VpY3zN4(w0.then(new StylusHandwritingElementWithNegativePadding(a0)), a.b, a.a);
    }
}

