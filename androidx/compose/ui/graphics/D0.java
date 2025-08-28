package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;

public class d0 {
    public static final c0 Companion;
    public final ColorFilter a;

    static {
        d0.Companion = new c0(null);
    }

    public d0(ColorFilter colorFilter0) {
        super();
        this.a = colorFilter0;
    }

    public final ColorFilter getNativeColorFilter$ui_graphics_release() {
        return this.a;
    }
}

