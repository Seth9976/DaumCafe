package androidx.compose.material3;

import B.a;
import B.j;
import G.Y;

public final class c2 {
    public static final int $stable;
    public static final c2 INSTANCE;
    public static final j a;
    public static final j b;
    public static final j c;
    public static final j d;
    public static final j e;

    static {
        c2.INSTANCE = new c2();  // 初始化器: Ljava/lang/Object;-><init>()V
        c2.a = Y.INSTANCE.getCornerExtraSmall();
        c2.b = Y.INSTANCE.getCornerSmall();
        c2.c = Y.INSTANCE.getCornerMedium();
        c2.d = Y.INSTANCE.getCornerLarge();
        c2.e = Y.INSTANCE.getCornerExtraLarge();
    }

    public final a getExtraLarge() {
        return c2.e;
    }

    public final a getExtraSmall() {
        return c2.a;
    }

    public final a getLarge() {
        return c2.d;
    }

    public final a getMedium() {
        return c2.c;
    }

    public final a getSmall() {
        return c2.b;
    }
}

