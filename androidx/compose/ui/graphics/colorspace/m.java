package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class m {
    public m(s s0) {
        super();
    }

    public static final float[] access$computeTransform-YBCOT_4(m m0, i i0, i i1, int v) {
        float[] arr_f1;
        m0.getClass();
        if(x.equals-impl0(v, x.Companion.getAbsolute-uksYyKA())) {
            boolean z = g.equals-impl0(i0.getModel-xdoWZVw(), g.Companion.getRgb-xdoWZVw());
            boolean z1 = g.equals-impl0(i1.getModel-xdoWZVw(), g.Companion.getRgb-xdoWZVw());
            if((!z || !z1) && (z || z1)) {
                if(!z) {
                    i0 = i1;
                }
                A.checkNotNull(i0, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
                float[] arr_f = z ? ((Rgb)i0).getWhitePoint().toXyz$ui_graphics_release() : r.INSTANCE.getD50Xyz$ui_graphics_release();
                if(z1) {
                    arr_f1 = ((Rgb)i0).getWhitePoint().toXyz$ui_graphics_release();
                    return new float[]{arr_f[0] / arr_f1[0], arr_f[1] / arr_f1[1], arr_f[2] / arr_f1[2]};
                }
                arr_f1 = r.INSTANCE.getD50Xyz$ui_graphics_release();
                return new float[]{arr_f[0] / arr_f1[0], arr_f[1] / arr_f1[1], arr_f[2] / arr_f1[2]};
            }
        }
        return null;
    }

    public final o identity$ui_graphics_release(i i0) {
        return new l(i0, i0, x.Companion.getRelative-uksYyKA(), null);  // 初始化器: Landroidx/compose/ui/graphics/colorspace/o;-><init>(Landroidx/compose/ui/graphics/colorspace/i;Landroidx/compose/ui/graphics/colorspace/i;ILkotlin/jvm/internal/s;)V
    }
}

