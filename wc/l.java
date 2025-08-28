package Wc;

import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.o;
import g0.j;

public final class l {
    public static final int $stable;
    public static final l INSTANCE;
    public static final float a;
    public static final float b;
    public static final float c;

    static {
        l.INSTANCE = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        l.a = 18.0f;
        l.b = 0.0f;
        l.c = 480.0f;
    }

    public final O0 contentPadding-ixp7dh8(float f, float f1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = l.a;
        }
        if((v1 & 2) != 0) {
            f1 = l.b;
        }
        return PaddingKt.PaddingValues-YgX7TsA(f, f1);
    }

    public final float getHorizontalPadding-D9Ej5fM() {
        return l.a;
    }

    public final boolean isLargeScreen-0680j_4(float f) {
        return j.compareTo-0680j_4(f, l.c) > 0;
    }
}

