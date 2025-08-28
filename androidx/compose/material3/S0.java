package androidx.compose.material3;

import G.F;
import G.U;
import G.l;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.material3.internal.Q;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import kotlin.f;

public final class s0 {
    public static final int $stable;
    public static final s0 INSTANCE;
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;

    static {
        s0.INSTANCE = new s0();  // 初始化器: Ljava/lang/Object;-><init>()V
        s0.a = l.INSTANCE.getLevel0-D9Ej5fM();
        s0.b = F.INSTANCE.getStandardContainerElevation-D9Ej5fM();
        s0.c = F.INSTANCE.getStandardContainerElevation-D9Ej5fM();
        s0.d = F.INSTANCE.getContainerWidth-D9Ej5fM();
    }

    public final long getContainerColor(o o0, int v) {
        return I.getValue(F.INSTANCE.getStandardContainerColor(), o0, 6);
    }

    @f
    public static void getContainerColor$annotations() {
    }

    public final float getDismissibleDrawerElevation-D9Ej5fM() {
        return s0.c;
    }

    public final float getMaximumDrawerWidth-D9Ej5fM() {
        return s0.d;
    }

    public final long getModalContainerColor(o o0, int v) {
        return I.getValue(F.INSTANCE.getModalContainerColor(), o0, 6);
    }

    public final float getModalDrawerElevation-D9Ej5fM() {
        return s0.a;
    }

    public final float getPermanentDrawerElevation-D9Ej5fM() {
        return s0.b;
    }

    public final long getScrimColor(o o0, int v) {
        return b0.copy-wmQWz5c$default(I.getValue(U.INSTANCE.getContainerColor(), o0, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final w1 getShape(o o0, int v) {
        return f2.getValue(F.INSTANCE.getContainerShape(), o0, 6);
    }

    public final long getStandardContainerColor(o o0, int v) {
        return I.getValue(F.INSTANCE.getStandardContainerColor(), o0, 6);
    }

    public final p1 getWindowInsets(o o0, int v) {
        return t1.only-bOOhFvg(Q.getSystemBarsForVisualComponents(p1.Companion, o0, 6), v1.plus-gK_yJZ4(v1.Companion.getVertical-JoeWqyM(), v1.Companion.getStart-JoeWqyM()));
    }
}

