package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import java.util.Arrays;
import kotlin.collections.G;
import kotlin.jvm.internal.s;

public final class g0 extends d0 {
    public float[] b;

    public g0(float[] arr_f, ColorFilter colorFilter0, s s0) {
        super(colorFilter0);
        this.b = arr_f;
    }

    public g0(float[] arr_f, s s0) {
        this(arr_f, f.actualColorMatrixColorFilter-jHG-Opc(arr_f), null);
    }

    public final float[] copyColorMatrix-gBh15pI(float[] arr_f) {
        float[] arr_f1 = this.b;
        if(arr_f1 == null) {
            arr_f1 = f.actualColorMatrixFromFilter(this.getNativeColorFilter$ui_graphics_release());
            this.b = arr_f1;
        }
        G.copyInto$default(arr_f1, arr_f, 0, 0, 0, 14, null);
        return arr_f;
    }

    public static float[] copyColorMatrix-gBh15pI$default(g0 g00, float[] arr_f, int v, Object object0) {
        if((v & 1) != 0) {
            arr_f = f0.constructor-impl$default(null, 1, null);
        }
        return g00.copyColorMatrix-gBh15pI(arr_f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g0)) {
            return false;
        }
        float[] arr_f = this.b;
        if(arr_f == null) {
            arr_f = f.actualColorMatrixFromFilter(this.getNativeColorFilter$ui_graphics_release());
            this.b = arr_f;
        }
        float[] arr_f1 = ((g0)object0).b;
        if(arr_f1 == null) {
            arr_f1 = f.actualColorMatrixFromFilter(((g0)object0).getNativeColorFilter$ui_graphics_release());
            ((g0)object0).b = arr_f1;
        }
        return Arrays.equals(arr_f, arr_f1);
    }

    @Override
    public int hashCode() {
        return this.b == null ? 0 : f0.hashCode-impl(this.b);
    }

    @Override
    public String toString() {
        return "ColorMatrixColorFilter(colorMatrix=" + (this.b == null ? "null" : f0.toString-impl(this.b)) + ')';
    }
}

