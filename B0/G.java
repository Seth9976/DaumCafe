package b0;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

public final class g {
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean clipOutPath(Canvas canvas0, Path path0) {
        return canvas0.clipOutPath(path0);
    }

    public final boolean clipOutRect(Canvas canvas0, float f, float f1, float f2, float f3) {
        return canvas0.clipOutRect(f, f1, f2, f3);
    }

    public final boolean clipOutRect(Canvas canvas0, int v, int v1, int v2, int v3) {
        return canvas0.clipOutRect(v, v1, v2, v3);
    }

    public final boolean clipOutRect(Canvas canvas0, Rect rect0) {
        return canvas0.clipOutRect(rect0);
    }

    public final boolean clipOutRect(Canvas canvas0, RectF rectF0) {
        return canvas0.clipOutRect(rectF0);
    }
}

