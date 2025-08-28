package androidx.compose.ui.graphics;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;

public abstract class a {
    public static int a(BlendModeColorFilter blendModeColorFilter0) {
        return blendModeColorFilter0.getColor();
    }

    public static BlendMode e(BlendModeColorFilter blendModeColorFilter0) {
        return blendModeColorFilter0.getMode();
    }

    public static BlendModeColorFilter f(int v, BlendMode blendMode0) {
        return new BlendModeColorFilter(v, blendMode0);
    }

    public static BlendModeColorFilter g(ColorFilter colorFilter0) [...] // Inlined contents

    public static void h() {
    }

    public static boolean l(ColorFilter colorFilter0) {
        return colorFilter0 instanceof BlendModeColorFilter;
    }
}

