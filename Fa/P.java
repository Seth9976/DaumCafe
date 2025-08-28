package Fa;

import B.j;
import B.k;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;

public final class p {
    public static final int $stable;
    public static final p INSTANCE;
    public static final O0 a;
    public static final O0 b;
    public static final O0 c;
    public static final O0 d;
    public static final j e;

    static {
        p.INSTANCE = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
        p.a = PaddingKt.PaddingValues-a9UjIt4(16.0f, 0.0f, 16.0f, 10.0f);
        p.b = PaddingKt.PaddingValues-a9UjIt4(18.0f, 18.0f, 18.0f, 18.0f);
        p.c = PaddingKt.PaddingValues-a9UjIt4$default(15.0f, 0.0f, 15.0f, 0.0f, 10, null);
        p.d = PaddingKt.PaddingValues-a9UjIt4(12.0f, 18.0f, 16.0f, 18.0f);
        p.e = k.RoundedCornerShape-0680j_4(4.0f);
    }

    public final O0 getPopularCardTypeCardPadding() {
        return p.a;
    }

    public final O0 getPopularCardTypeDefaultPadding() {
        return p.b;
    }

    public final j getPopularImageShape() {
        return p.e;
    }

    public final O0 getPopularTableDefaultPadding() {
        return p.d;
    }

    public final O0 getPopularViewListDefaultPadding() {
        return p.c;
    }
}

