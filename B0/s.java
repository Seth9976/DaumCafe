package b0;

import android.graphics.Paint;
import android.graphics.Rect;

public final class s {
    public static final s INSTANCE;

    static {
        s.INSTANCE = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void getTextBounds(Paint paint0, CharSequence charSequence0, int v, int v1, Rect rect0) {
        paint0.getTextBounds(charSequence0, v, v1, rect0);
    }
}

