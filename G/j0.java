package G;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;

public final class j0 {
    public static final int $stable;
    public static final j0 INSTANCE;
    public static final ShapeKeyTokens a;
    public static final float b;
    public static final ColorSchemeKeyTokens c;
    public static final float d;
    public static final float e;
    public static final ShapeKeyTokens f;
    public static final ColorSchemeKeyTokens g;
    public static final ColorSchemeKeyTokens h;
    public static final TypographyKeyTokens i;
    public static final ColorSchemeKeyTokens j;
    public static final float k;
    public static final ColorSchemeKeyTokens l;
    public static final float m;
    public static final ColorSchemeKeyTokens n;
    public static final float o;

    static {
        j0.INSTANCE = new j0();  // 初始化器: Ljava/lang/Object;-><init>()V
        j0.a = ShapeKeyTokens.CornerFull;
        j0.b = 30.0f;
        j0.c = ColorSchemeKeyTokens.Surface;
        j0.d = l.INSTANCE.getLevel0-D9Ej5fM();
        j0.e = 64.0f;
        j0.f = ShapeKeyTokens.CornerNone;
        j0.g = ColorSchemeKeyTokens.SurfaceTint;
        j0.h = ColorSchemeKeyTokens.OnSurface;
        j0.i = TypographyKeyTokens.TitleLarge;
        j0.j = ColorSchemeKeyTokens.OnSurface;
        j0.k = 24.0f;
        j0.l = ColorSchemeKeyTokens.SurfaceContainer;
        j0.m = l.INSTANCE.getLevel2-D9Ej5fM();
        j0.n = ColorSchemeKeyTokens.OnSurfaceVariant;
        j0.o = 24.0f;
    }

    public final ShapeKeyTokens getAvatarShape() {
        return j0.a;
    }

    public final float getAvatarSize-D9Ej5fM() {
        return j0.b;
    }

    public final ColorSchemeKeyTokens getContainerColor() {
        return j0.c;
    }

    public final float getContainerElevation-D9Ej5fM() {
        return j0.d;
    }

    public final float getContainerHeight-D9Ej5fM() {
        return j0.e;
    }

    public final ShapeKeyTokens getContainerShape() {
        return j0.f;
    }

    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return j0.g;
    }

    public final ColorSchemeKeyTokens getHeadlineColor() {
        return j0.h;
    }

    public final TypographyKeyTokens getHeadlineFont() {
        return j0.i;
    }

    public final ColorSchemeKeyTokens getLeadingIconColor() {
        return j0.j;
    }

    public final float getLeadingIconSize-D9Ej5fM() {
        return j0.k;
    }

    public final ColorSchemeKeyTokens getOnScrollContainerColor() {
        return j0.l;
    }

    public final float getOnScrollContainerElevation-D9Ej5fM() {
        return j0.m;
    }

    public final ColorSchemeKeyTokens getTrailingIconColor() {
        return j0.n;
    }

    public final float getTrailingIconSize-D9Ej5fM() {
        return j0.o;
    }
}

