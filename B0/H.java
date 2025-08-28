package b0;

import Q1.s;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.text.MeasuredText;

public final class h {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void disableZ(Canvas canvas0) {
        canvas0.disableZ();
    }

    public final void drawColor(Canvas canvas0, int v, BlendMode blendMode0) {
        canvas0.drawColor(v, blendMode0);
    }

    public final void drawColor(Canvas canvas0, long v) {
        canvas0.drawColor(v);
    }

    public final void drawColor(Canvas canvas0, long v, BlendMode blendMode0) {
        canvas0.drawColor(v, blendMode0);
    }

    public final void drawDoubleRoundRect(Canvas canvas0, RectF rectF0, float f, float f1, RectF rectF1, float f2, float f3, Paint paint0) {
        canvas0.drawDoubleRoundRect(rectF0, f, f1, rectF1, f2, f3, paint0);
    }

    public final void drawDoubleRoundRect(Canvas canvas0, RectF rectF0, float[] arr_f, RectF rectF1, float[] arr_f1, Paint paint0) {
        canvas0.drawDoubleRoundRect(rectF0, arr_f, rectF1, arr_f1, paint0);
    }

    public final void drawRenderNode(Canvas canvas0, RenderNode renderNode0) {
        s.l(canvas0, renderNode0);
    }

    public final void drawTextRun(Canvas canvas0, MeasuredText measuredText0, int v, int v1, int v2, int v3, float f, float f1, boolean z, Paint paint0) {
        canvas0.drawTextRun(measuredText0, v, v1, v2, v3, f, f1, z, paint0);
    }

    public final void enableZ(Canvas canvas0) {
        canvas0.enableZ();
    }
}

