package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import androidx.compose.ui.graphics.colorspace.i;

public abstract class g {
    public static final ColorSpace toAndroidColorSpace(i i0) {
        return l0.androidColorSpace(i0);
    }

    public static final i toComposeColorSpace(ColorSpace colorSpace0) {
        return l0.composeColorSpace(colorSpace0);
    }
}

