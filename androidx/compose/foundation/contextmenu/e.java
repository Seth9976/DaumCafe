package androidx.compose.foundation.contextmenu;

import androidx.compose.ui.f;
import androidx.compose.ui.g;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import g0.F;

public final class e {
    public static final int $stable;
    public static final e INSTANCE;
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final f f;
    public static final int g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final long k;
    public static final T l;
    public static final long m;
    public static final long n;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e.a = 112.0f;
        e.b = 280.0f;
        e.c = 48.0f;
        e.d = 3.0f;
        e.e = 4.0f;
        e.f = g.Companion.getCenterVertically();
        e.g = x.Companion.getStart-e0LSkKk();
        e.h = 12.0f;
        e.i = 8.0f;
        e.j = 24.0f;
        e.k = F.getSp(14);
        e.l = T.Companion.getMedium();
        e.m = F.getSp(20);
        e.n = F.getSp(0.1f);
    }

    public final float getContainerWidthMax-D9Ej5fM() {
        return e.b;
    }

    public final float getContainerWidthMin-D9Ej5fM() {
        return e.a;
    }

    public final float getCornerRadius-D9Ej5fM() {
        return e.e;
    }

    public final long getFontSize-XSAIIZE() {
        return e.k;
    }

    public final T getFontWeight() {
        return e.l;
    }

    public final float getHorizontalPadding-D9Ej5fM() {
        return e.h;
    }

    public final float getIconSize-D9Ej5fM() {
        return e.j;
    }

    public final int getLabelHorizontalTextAlignment-e0LSkKk() {
        return e.g;
    }

    public final f getLabelVerticalTextAlignment() {
        return e.f;
    }

    public final long getLetterSpacing-XSAIIZE() {
        return e.n;
    }

    public final long getLineHeight-XSAIIZE() {
        return e.m;
    }

    public final float getListItemHeight-D9Ej5fM() {
        return e.c;
    }

    public final float getMenuContainerElevation-D9Ej5fM() {
        return e.d;
    }

    public final float getVerticalPadding-D9Ej5fM() {
        return e.i;
    }

    public final k0 textStyle-8_81llA(long v) {
        return new k0(v, e.k, e.l, null, null, null, null, e.n, null, null, null, 0L, null, null, null, e.g, 0, e.m, null, null, null, 0, 0, null, 0xFD7F78, null);
    }
}

