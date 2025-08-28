package androidx.compose.material3;

import G.h;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.w1;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;
    public static final float a;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.a = 0.0f;
    }

    public final long getContainerColor(o o0, int v) {
        return I.getValue(h.INSTANCE.getContainerColor(), o0, 6);
    }

    public final long getIconContentColor(o o0, int v) {
        return I.getValue(h.INSTANCE.getIconColor(), o0, 6);
    }

    public final w1 getShape(o o0, int v) {
        return f2.getValue(h.INSTANCE.getContainerShape(), o0, 6);
    }

    public final long getTextContentColor(o o0, int v) {
        return I.getValue(h.INSTANCE.getSupportingTextColor(), o0, 6);
    }

    public final long getTitleContentColor(o o0, int v) {
        return I.getValue(h.INSTANCE.getHeadlineColor(), o0, 6);
    }

    public final float getTonalElevation-D9Ej5fM() {
        return a.a;
    }
}

