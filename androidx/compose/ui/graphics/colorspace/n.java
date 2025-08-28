package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class n extends o {
    public final Rgb g;
    public final Rgb h;
    public final float[] i;

    public n(Rgb rgb0, Rgb rgb1, int v, s s0) {
        super(rgb0, rgb1, rgb0, rgb1, v, null, null);
        float[] arr_f;
        this.g = rgb0;
        this.h = rgb1;
        if(j.compare(rgb0.getWhitePoint(), rgb1.getWhitePoint())) {
            arr_f = j.mul3x3(rgb1.getInverseTransform$ui_graphics_release(), rgb0.getTransform$ui_graphics_release());
        }
        else {
            float[] arr_f1 = rgb0.getTransform$ui_graphics_release();
            float[] arr_f2 = rgb1.getInverseTransform$ui_graphics_release();
            float[] arr_f3 = rgb0.getWhitePoint().toXyz$ui_graphics_release();
            float[] arr_f4 = rgb1.getWhitePoint().toXyz$ui_graphics_release();
            r r0 = r.INSTANCE;
            if(!j.compare(rgb0.getWhitePoint(), r0.getD50())) {
                float[] arr_f5 = r0.getD50Xyz$ui_graphics_release();
                float[] arr_f6 = Arrays.copyOf(arr_f5, arr_f5.length);
                A.checkNotNullExpressionValue(arr_f6, "copyOf(this, size)");
                arr_f1 = j.mul3x3(j.chromaticAdaptation(e.Companion.getBradford().getTransform$ui_graphics_release(), arr_f3, arr_f6), rgb0.getTransform$ui_graphics_release());
            }
            if(!j.compare(rgb1.getWhitePoint(), r0.getD50())) {
                float[] arr_f7 = r0.getD50Xyz$ui_graphics_release();
                float[] arr_f8 = Arrays.copyOf(arr_f7, arr_f7.length);
                A.checkNotNullExpressionValue(arr_f8, "copyOf(this, size)");
                arr_f2 = j.inverse3x3(j.mul3x3(j.chromaticAdaptation(e.Companion.getBradford().getTransform$ui_graphics_release(), arr_f4, arr_f8), rgb1.getTransform$ui_graphics_release()));
            }
            if(x.equals-impl0(v, x.Companion.getAbsolute-uksYyKA())) {
                arr_f1 = j.mul3x3Diag(new float[]{arr_f3[0] / arr_f4[0], arr_f3[1] / arr_f4[1], arr_f3[2] / arr_f4[2]}, arr_f1);
            }
            arr_f = j.mul3x3(arr_f2, arr_f1);
        }
        this.i = arr_f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.o
    public float[] transform(float[] arr_f) {
        arr_f[0] = (float)this.g.getEotfFunc$ui_graphics_release().invoke(((double)arr_f[0]));
        arr_f[1] = (float)this.g.getEotfFunc$ui_graphics_release().invoke(((double)arr_f[1]));
        arr_f[2] = (float)this.g.getEotfFunc$ui_graphics_release().invoke(((double)arr_f[2]));
        j.mul3x3Float3(this.i, arr_f);
        arr_f[0] = (float)this.h.getOetfFunc$ui_graphics_release().invoke(((double)arr_f[0]));
        arr_f[1] = (float)this.h.getOetfFunc$ui_graphics_release().invoke(((double)arr_f[1]));
        arr_f[2] = (float)this.h.getOetfFunc$ui_graphics_release().invoke(((double)arr_f[2]));
        return arr_f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.o
    public long transformToColor-l2rxGTc$ui_graphics_release(long v) {
        float f = b0.getRed-impl(v);
        float f1 = b0.getGreen-impl(v);
        float f2 = b0.getBlue-impl(v);
        float f3 = (float)this.g.getEotfFunc$ui_graphics_release().invoke(((double)f));
        float f4 = (float)this.g.getEotfFunc$ui_graphics_release().invoke(((double)f1));
        float f5 = (float)this.g.getEotfFunc$ui_graphics_release().invoke(((double)f2));
        float f6 = this.i[6] * f5 + (this.i[3] * f4 + this.i[0] * f3);
        float f7 = this.i[7] * f5 + (this.i[4] * f4 + this.i[1] * f3);
        float f8 = this.i[8] * f5 + (this.i[5] * f4 + this.i[2] * f3);
        return e0.Color(((float)this.h.getOetfFunc$ui_graphics_release().invoke(((double)f6))), ((float)this.h.getOetfFunc$ui_graphics_release().invoke(((double)f7))), ((float)this.h.getOetfFunc$ui_graphics_release().invoke(((double)f8))), b0.getAlpha-impl(v), this.h);
    }
}

