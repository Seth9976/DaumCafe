package b0;

import android.graphics.Canvas;
import android.graphics.Paint;

public final class f {
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void drawTextRun(Canvas canvas0, CharSequence charSequence0, int v, int v1, int v2, int v3, float f, float f1, boolean z, Paint paint0) {
        canvas0.drawTextRun(charSequence0, v, v1, v2, v3, f, f1, z, paint0);
    }

    public final void drawTextRun(Canvas canvas0, char[] arr_c, int v, int v1, int v2, int v3, float f, float f1, boolean z, Paint paint0) {
        canvas0.drawTextRun(arr_c, v, v1, v2, v3, f, f1, z, paint0);
    }
}

