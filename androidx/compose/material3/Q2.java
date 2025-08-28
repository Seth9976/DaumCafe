package androidx.compose.material3;

import G.b0;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.w1;

public final class q2 {
    public static final int $stable;
    public static final q2 INSTANCE;

    static {
        q2.INSTANCE = new q2();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final long getActionColor(o o0, int v) {
        return I.getValue(b0.INSTANCE.getActionLabelTextColor(), o0, 6);
    }

    public final long getActionContentColor(o o0, int v) {
        return I.getValue(b0.INSTANCE.getActionLabelTextColor(), o0, 6);
    }

    public final long getColor(o o0, int v) {
        return I.getValue(b0.INSTANCE.getContainerColor(), o0, 6);
    }

    public final long getContentColor(o o0, int v) {
        return I.getValue(b0.INSTANCE.getSupportingTextColor(), o0, 6);
    }

    public final long getDismissActionContentColor(o o0, int v) {
        return I.getValue(b0.INSTANCE.getIconColor(), o0, 6);
    }

    public final w1 getShape(o o0, int v) {
        return f2.getValue(b0.INSTANCE.getContainerShape(), o0, 6);
    }
}

