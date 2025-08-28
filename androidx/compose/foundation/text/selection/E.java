package androidx.compose.foundation.text.selection;

import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.drawscope.c;

public final class e {
    public static final e INSTANCE;
    public static A0 a;
    public static T b;
    public static c c;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final T getCanvas() {
        return e.b;
    }

    public final c getCanvasDrawScope() {
        return e.c;
    }

    public final A0 getImageBitmap() {
        return e.a;
    }

    public final void setCanvas(T t0) {
        e.b = t0;
    }

    public final void setCanvasDrawScope(c c0) {
        e.c = c0;
    }

    public final void setImageBitmap(A0 a00) {
        e.a = a00;
    }
}

