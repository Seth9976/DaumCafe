package androidx.compose.material.ripple;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import kotlin.f;

public abstract class p {
    public static final Z0 a;
    public static final e b;
    public static final e c;
    public static final e d;

    static {
        p.a = CompositionLocalKt.staticCompositionLocalOf(RippleThemeKt.LocalRippleTheme.1.INSTANCE);
        p.b = new e(0.16f, 0.24f, 0.08f, 0.24f);
        p.c = new e(0.08f, 0.12f, 0.04f, 0.12f);
        p.d = new e(0.08f, 0.12f, 0.04f, 0.1f);
    }

    public static final e access$getDarkThemeRippleAlpha$p() {
        return p.d;
    }

    public static final e access$getLightThemeHighContrastRippleAlpha$p() {
        return p.b;
    }

    public static final e access$getLightThemeLowContrastRippleAlpha$p() {
        return p.c;
    }

    public static final Z0 getLocalRippleTheme() {
        return p.a;
    }

    @f
    public static void getLocalRippleTheme$annotations() {
    }
}

