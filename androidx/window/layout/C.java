package androidx.window.layout;

import android.graphics.Point;
import android.view.Display;
import kotlin.jvm.internal.A;

public final class c {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void getRealSize(Display display0, Point point0) {
        A.checkNotNullParameter(display0, "display");
        A.checkNotNullParameter(point0, "point");
        display0.getRealSize(point0);
    }
}

