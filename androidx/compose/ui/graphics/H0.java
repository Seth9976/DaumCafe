package androidx.compose.ui.graphics;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;

public final class h0 {
    public static final h0 INSTANCE;

    static {
        h0.INSTANCE = new h0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final float[] getColorMatrix-8unuwjk(ColorMatrixColorFilter colorMatrixColorFilter0) {
        ColorMatrix colorMatrix0 = new ColorMatrix();
        colorMatrixColorFilter0.getColorMatrix(colorMatrix0);
        return f0.constructor-impl(colorMatrix0.getArray());
    }
}

