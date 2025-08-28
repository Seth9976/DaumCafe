package androidx.compose.ui.layout;

import g0.d;

public final class u0 {
    public static final u0 INSTANCE;

    static {
        u0.INSTANCE = new u0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int maxHeight(U u0, K k0, J j0, int v) {
        s0 s00 = new s0(j0, MeasuringIntrinsics.IntrinsicMinMax.Max, MeasuringIntrinsics.IntrinsicWidthHeight.Height);
        long v1 = d.Constraints$default(0, v, 0, 0, 13, null);
        return u0.measure-3p2s80s(new M(k0, k0.getLayoutDirection()), s00, v1).getHeight();
    }

    public final int maxWidth(U u0, K k0, J j0, int v) {
        s0 s00 = new s0(j0, MeasuringIntrinsics.IntrinsicMinMax.Max, MeasuringIntrinsics.IntrinsicWidthHeight.Width);
        long v1 = d.Constraints$default(0, 0, 0, v, 7, null);
        return u0.measure-3p2s80s(new M(k0, k0.getLayoutDirection()), s00, v1).getWidth();
    }

    public final int minHeight(U u0, K k0, J j0, int v) {
        s0 s00 = new s0(j0, MeasuringIntrinsics.IntrinsicMinMax.Min, MeasuringIntrinsics.IntrinsicWidthHeight.Height);
        long v1 = d.Constraints$default(0, v, 0, 0, 13, null);
        return u0.measure-3p2s80s(new M(k0, k0.getLayoutDirection()), s00, v1).getHeight();
    }

    public final int minWidth(U u0, K k0, J j0, int v) {
        s0 s00 = new s0(j0, MeasuringIntrinsics.IntrinsicMinMax.Min, MeasuringIntrinsics.IntrinsicWidthHeight.Width);
        long v1 = d.Constraints$default(0, 0, 0, v, 7, null);
        return u0.measure-3p2s80s(new M(k0, k0.getLayoutDirection()), s00, v1).getWidth();
    }
}

