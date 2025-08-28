package androidx.compose.animation;

import Z7.B;

public final class b {
    public static final int $stable;
    public static final b INSTANCE;
    public static final float[] a;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        float[] arr_f = new float[101];
        b.a = arr_f;
        k0.access$computeSplineInfo(arr_f, new float[101], 100);
        b.$stable = 8;
    }

    public final double deceleration(float f, float f1) {
        return Math.log(((double)(Math.abs(f) * 0.35f)) / ((double)f1));
    }

    public final a flingPosition(float f) {
        float f1 = 0.0f;
        float f2 = 1.0f;
        float f3 = B.coerceIn(f, 0.0f, 1.0f);
        int v = (int)(100.0f * f3);
        if(v < 100) {
            float f4 = b.a[v];
            float f5 = (b.a[v + 1] - f4) / (((float)(v + 1)) / 100.0f - ((float)v) / 100.0f);
            f1 = f5;
            f2 = (f3 - ((float)v) / 100.0f) * f5 + f4;
        }
        return new a(f2, f1);
    }
}

