package androidx.compose.ui.graphics;

import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build.VERSION;

public abstract class f {
    public static final ColorFilter actualColorMatrixColorFilter-jHG-Opc(float[] arr_f) {
        return new ColorMatrixColorFilter(arr_f);
    }

    public static final float[] actualColorMatrixFromFilter(ColorFilter colorFilter0) {
        if(!(colorFilter0 instanceof ColorMatrixColorFilter)) {
            throw new IllegalArgumentException("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
        }
        return h0.INSTANCE.getColorMatrix-8unuwjk(((ColorMatrixColorFilter)colorFilter0));
    }

    public static final ColorFilter actualLightingColorFilter--OWjLjI(long v, long v1) {
        return new LightingColorFilter(e0.toArgb-8_81llA(v), e0.toArgb-8_81llA(v1));
    }

    public static final ColorFilter actualTintColorFilter-xETnrds(long v, int v1) {
        return Build.VERSION.SDK_INT >= 29 ? M.INSTANCE.BlendModeColorFilter-xETnrds(v, v1) : new PorterDuffColorFilter(e0.toArgb-8_81llA(v), c.toPorterDuffMode-s9anfk8(v1));
    }

    public static final ColorFilter asAndroidColorFilter(d0 d00) {
        return d00.getNativeColorFilter$ui_graphics_release();
    }

    public static final d0 asComposeColorFilter(ColorFilter colorFilter0) {
        if(29 <= Build.VERSION.SDK_INT && a.l(colorFilter0)) {
            return M.INSTANCE.createBlendModeColorFilter(((BlendModeColorFilter)colorFilter0));
        }
        if(colorFilter0 instanceof LightingColorFilter) {
            return new F0(e0.Color(((LightingColorFilter)colorFilter0).getColorMultiply()), e0.Color(((LightingColorFilter)colorFilter0).getColorAdd()), colorFilter0, null);
        }
        return colorFilter0 instanceof ColorMatrixColorFilter ? new g0(null, colorFilter0, null) : new d0(colorFilter0);
    }

    public static final boolean supportsColorMatrixQuery() [...] // Inlined contents

    public static final boolean supportsLightingColorFilterQuery() [...] // Inlined contents
}

