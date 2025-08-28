package G;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;

public final class z {
    public static final int $stable = 0;
    public static final float DisabledIconOpacity = 0.38f;
    public static final z INSTANCE;
    public static final ColorSchemeKeyTokens a;
    public static final float b;
    public static final ColorSchemeKeyTokens c;
    public static final ColorSchemeKeyTokens d;
    public static final ColorSchemeKeyTokens e;
    public static final ColorSchemeKeyTokens f;
    public static final ShapeKeyTokens g;
    public static final float h;
    public static final ColorSchemeKeyTokens i;
    public static final ColorSchemeKeyTokens j;
    public static final ColorSchemeKeyTokens k;
    public static final ColorSchemeKeyTokens l;

    static {
        z.INSTANCE = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
        z.a = ColorSchemeKeyTokens.OnSurface;
        z.b = 24.0f;
        z.c = ColorSchemeKeyTokens.Primary;
        z.d = ColorSchemeKeyTokens.Primary;
        z.e = ColorSchemeKeyTokens.Primary;
        z.f = ColorSchemeKeyTokens.Primary;
        z.g = ShapeKeyTokens.CornerFull;
        z.h = 40.0f;
        z.i = ColorSchemeKeyTokens.OnSurfaceVariant;
        z.j = ColorSchemeKeyTokens.OnSurfaceVariant;
        z.k = ColorSchemeKeyTokens.OnSurfaceVariant;
        z.l = ColorSchemeKeyTokens.OnSurfaceVariant;
    }

    public final ColorSchemeKeyTokens getDisabledIconColor() {
        return z.a;
    }

    public final float getIconSize-D9Ej5fM() {
        return z.b;
    }

    public final ColorSchemeKeyTokens getSelectedFocusIconColor() {
        return z.c;
    }

    public final ColorSchemeKeyTokens getSelectedHoverIconColor() {
        return z.d;
    }

    public final ColorSchemeKeyTokens getSelectedIconColor() {
        return z.e;
    }

    public final ColorSchemeKeyTokens getSelectedPressedIconColor() {
        return z.f;
    }

    public final ShapeKeyTokens getStateLayerShape() {
        return z.g;
    }

    public final float getStateLayerSize-D9Ej5fM() {
        return z.h;
    }

    public final ColorSchemeKeyTokens getUnselectedFocusIconColor() {
        return z.i;
    }

    public final ColorSchemeKeyTokens getUnselectedHoverIconColor() {
        return z.j;
    }

    public final ColorSchemeKeyTokens getUnselectedIconColor() {
        return z.k;
    }

    public final ColorSchemeKeyTokens getUnselectedPressedIconColor() {
        return z.l;
    }
}

